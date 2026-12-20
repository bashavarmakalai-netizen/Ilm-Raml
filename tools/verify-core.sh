#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="${TMPDIR:-/tmp}/ilmraml-core-check"
mkdir -p "$OUT"
CORE_JAR="$OUT/core.jar"
TEST_JAR="$OUT/core-smoke-tests.jar"

# Compile production core separately from the smoke-test harness. This avoids
# the long compiler stall seen when all source files are passed in one invocation.
kotlinc \
  "$ROOT/src/main/java/com/example/Engine.kt" \
  "$ROOT/src/main/java/com/example/raml/Cast.kt" \
  "$ROOT/src/main/java/com/example/raml/Interpretation.kt" \
  "$ROOT/src/main/java/com/example/raml/CombinationLibrary.kt" \
  "$ROOT/src/main/java/com/example/raml/HistoricalSources.kt" \
  "$ROOT/src/main/java/com/example/raml/HistoricalHouseTopics.kt" \
  -d "$CORE_JAR"

kotlinc -classpath "$CORE_JAR" \
  "$ROOT/tools/CoreSmokeTest.kt" \
  -d "$TEST_JAR"

kotlin -classpath "$CORE_JAR:$TEST_JAR" CoreSmokeTestKt
python3 -B -c "import ast, pathlib; ast.parse(pathlib.Path('$ROOT/backend/main.py').read_text()); print('PASS: backend Python syntax')"
