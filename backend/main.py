"""Secure server-side AI interpretation endpoint for Ilm-Raml Pro.

Run locally with: uvicorn main:app --host 127.0.0.1 --port 8000
Set OPENAI_API_KEY and AI_MODEL in the server environment. Never ship the key
inside the Android APK. This endpoint offers cultural/historical interpretation,
not factual prediction or professional advice.
"""
from __future__ import annotations

import os
from typing import Literal

from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from openai import AsyncOpenAI, OpenAIError
from pydantic import BaseModel, Field, field_validator


Language = Literal["en", "ta", "ar"]


class ChartRequest(BaseModel):
    question: str = Field(min_length=3, max_length=2000)
    language: Language = "en"
    # 16 figure IDs, each 0..15. Keep the canonical chart on the client;
    # server validates the payload before passing it to the model.
    figures: list[int] = Field(min_length=16, max_length=16)
    evidence_notes: list[str] = Field(default_factory=list, max_length=30)

    @field_validator("figures")
    @classmethod
    def validate_figures(cls, values: list[int]) -> list[int]:
        if any(value < 0 or value > 15 for value in values):
            raise ValueError("Each figure ID must be between 0 and 15")
        return values


class InterpretationResponse(BaseModel):
    interpretation: str
    disclaimer: str


app = FastAPI(title="Ilm-Raml Pro AI Backend", version="0.1.0")
origins = [x.strip() for x in os.getenv("ALLOWED_ORIGINS", "").split(",") if x.strip()]
if origins:
    app.add_middleware(
        CORSMiddleware,
        allow_origins=origins,
        allow_credentials=False,
        allow_methods=["POST", "GET"],
        allow_headers=["Content-Type", "Authorization"],
    )


def get_client() -> AsyncOpenAI:
    key = os.getenv("OPENAI_API_KEY")
    if not key:
        raise HTTPException(status_code=503, detail="AI service is not configured")
    return AsyncOpenAI(api_key=key)


@app.get("/health")
async def health() -> dict[str, str]:
    return {"status": "ok", "service": "ilm-raml-ai"}


@app.post("/v1/interpret", response_model=InterpretationResponse)
async def interpret(payload: ChartRequest) -> InterpretationResponse:
    model = os.getenv("AI_MODEL")
    if not model:
        raise HTTPException(status_code=503, detail="AI model is not configured")

    language_names = {"en": "English", "ta": "Tamil", "ar": "Arabic"}
    system = (
        "You are a careful assistant for historical and cultural study of Arabic and Persian "
        "ʿilm al-raml (geomancy). Interpret only the supplied chart and explicitly supplied "
        "evidence notes. Do not invent manuscript quotations, source attributions, planetary, "
        "zodiacal, mineral, colour, taste, temperament or directional correspondences. "
        "Separate documented historical evidence from cautious symbolic interpretation and "
        "from your own inference. If evidence is absent, say so. Explain how the question, "
        "houses, witnesses and Judge relate; do not treat the result as scientifically validated "
        "prediction. Do not give medical, legal or financial advice. Reply in the requested language."
    )
    user = (
        f"Requested language: {language_names[payload.language]}\n"
        f"Question: {payload.question}\n"
        f"Sixteen chart figure IDs in chart order: {payload.figures}\n"
        f"Source/evidence notes supplied by the app: {payload.evidence_notes}\n"
        "Provide: (1) chart structure, (2) relevant house and witness/Judge relationships, "
        "(3) cautious symbolic reading, (4) what cannot be concluded from the supplied evidence."
    )
    try:
        response = await get_client().responses.create(
            model=model,
            instructions=system,
            input=user,
        )
        text = response.output_text.strip()
        if not text:
            raise HTTPException(status_code=502, detail="AI provider returned an empty response")
        return InterpretationResponse(
            interpretation=text,
            disclaimer="Traditional symbolic study only; not scientifically validated advice.",
        )
    except OpenAIError as exc:
        # Do not expose provider internals, credentials, or raw request data.
        raise HTTPException(status_code=502, detail="AI interpretation service failed") from exc
