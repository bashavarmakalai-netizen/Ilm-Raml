# Ilm-Raml Pro AI backend (starter)

This is a server-side integration scaffold, not a deployed service and not yet
connected to the Android UI.

## Local setup

1. Use Python 3.10+.
2. Create a virtual environment and install `requirements.txt`.
3. Set `OPENAI_API_KEY` and `AI_MODEL` in the server environment. `AI_MODEL`
   must name a model enabled for the API project; the repository intentionally
   does not hard-code a model name.
4. Set `ALLOWED_ORIGINS` to the exact production origin(s), not `*`.
5. Run `uvicorn main:app --host 127.0.0.1 --port 8000` from this directory.
6. Test `GET /health`, then `POST /v1/interpret` with exactly 16 figure IDs.

Example request:

```json
{
  "question": "What does this chart suggest about my journey?",
  "language": "en",
  "figures": [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15],
  "evidence_notes": ["Only the first two house topics have catalogue-transcribed evidence."]
}
```

## Before production

- Deploy behind HTTPS and an authenticated gateway; add per-user authentication,
  rate limits, abuse controls, request-size limits, monitoring and cost limits.
- Store the API key in the hosting provider's secret manager. Never embed it in
  the APK, source repository, or client-side configuration.
- Add privacy notice, retention policy, deletion workflow and consent before
  sending users' questions to an external AI provider.
- Add Android networking, loading/error UI and response display; this starter
  does not yet wire the app to this endpoint.
- Configure the actual model name and test output quality before release.


## Android client connection

The Android app posts to `POST /v1/interpret`. Configure the Android build with:

```bash
gradle assembleDebug -PRAML_API_BASE_URL=https://your-deployed-api.example
```

Do not use a public production deployment without an authentication and abuse
control layer (for example, Firebase App Check plus authenticated user tokens,
API gateway rate limits, and request quotas). The provider API key must remain
only in the server environment. The current sample endpoint validates payloads
but does not implement end-user authentication; it is a development starter,
not a production-hardened public service.
