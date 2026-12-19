#!/usr/bin/env bash
# One-command launcher (Linux/macOS/WSL): starts the Spring Boot backend and the React frontend.
set -euo pipefail
cd "$(dirname "$0")"

for t in java mvn npm; do
  command -v "$t" >/dev/null || { echo "[ERROR] '$t' not found. Install JDK 11+, Maven and Node 18+." >&2; exit 1; }
done

[ -d frontend/node_modules ] || (cd frontend && npm install)

trap 'echo; echo "Stopping..."; kill 0' EXIT INT TERM

echo "Backend:  http://localhost:8080  (Swagger: /swagger-ui.html)"
echo "Frontend: http://localhost:5173"
(cd backend && mvn -q spring-boot:run) &
(cd frontend && npm run dev) &
wait
