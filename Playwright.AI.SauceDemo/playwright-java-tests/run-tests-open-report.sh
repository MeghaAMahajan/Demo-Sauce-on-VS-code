#!/usr/bin/env bash
set -euo pipefail

# Run the test suite and open the generated HTML report when available.
# Usage: ./run-tests-open-report.sh [maven-args]

MODULE_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$MODULE_DIR"

echo "Running mvn test..."
mvn test "$@"

REPORT="$MODULE_DIR/target/test-report.html"
if [ -f "$REPORT" ]; then
  echo "Report generated: $REPORT"
  uname_s=$(uname -s)
  case "$uname_s" in
    Darwin)
      open "$REPORT" || echo "Failed to open report with 'open'"
      ;;
    Linux)
      xdg-open "$REPORT" || echo "Failed to open report with 'xdg-open'"
      ;;
    CYGWIN*|MINGW*|MSYS*)
      cmd.exe /c start "" "$(cygpath -w "$REPORT")" || echo "Failed to open report on Windows"
      ;;
    *)
      echo "Report is at: $REPORT" ;;
  esac
else
  echo "Report not found at $REPORT"
fi
