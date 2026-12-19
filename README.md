# Cookie Surprise 🍪

A small full-stack demo app: click **Surprise me** and it generates a random cookie name and recipe.

> ⚠️ **This project is intentionally vulnerable.** Its dependencies are pinned to old versions with known CVEs so it can be used as a **test target for a CVE-scanning / auto-fixing tool**. Do not deploy it or expose it to a network.

## What's inside

| Part | Stack |
|---|---|
| `backend/` | Spring Boot 2.6.2 (Java 11), springdoc Swagger UI, Spring Data JPA + H2, Actuator, Log4j2 logging, XStream |
| `frontend/` | React 18 + Vite 4, axios |

### API (Swagger UI: http://localhost:8080/swagger-ui.html)

| Endpoint | Description |
|---|---|
| `GET /api/cookies/surprise` | Random cookie name + recipe (JSON); also saved to the DB |
| `GET /api/cookies/surprise/xml` | Same, serialised as XML via XStream |
| `GET /api/cookies/flavours` | Flavours the generator picks from |
| `GET /api/cookies/history` | The 10 most recent cookies |
| `GET /actuator/health` | Health check (also `info`, `loggers`, `metrics`) |

Logs go to the console and to `backend/logs/cookie-surprise.log` (Log4j2, rolling file). Every `/api` request and every generated cookie is logged.

## Run (one command)

Requires JDK 11+, Maven and Node 18+.

```
run.cmd        # Windows
./run.sh       # Linux / macOS / WSL
```

- Frontend: http://localhost:5173
- Backend: http://localhost:8080

On Windows the backend opens in its own "cookie-backend" window (the first start takes a while, Maven downloads dependencies). Ctrl+C stops the frontend; close the backend window to stop it. `run.sh` stops both with Ctrl+C.

Manual alternative:
```bash
cd backend  && mvn spring-boot:run
cd frontend && npm install && npm run dev
```

## Outdated / vulnerable dependencies

Versions below are what Maven / npm actually resolve (checked with `mvn dependency:list` and `package-lock.json`). Where a version is set in `backend/pom.xml` or `frontend/package.json` on purpose, the file is noted. CVE IDs are listed from general knowledge as examples of what a scanner should find. **Treat your scanner's output as the source of truth**, since it may report more, fewer or different CVEs.

### Backend (Maven)

| Library | Version | How | Example CVEs |
|---|---|---|---|
| spring-boot-starter-parent | 2.6.2 | pinned (parent) | outdated Boot line (EOL) |
| spring-core / web / webmvc | 5.3.14 | via Boot 2.6.2 | CVE-2022-22965 (Spring4Shell; needs WAR on Tomcat, so not exploitable as a jar), CVE-2022-22950, CVE-2022-22968 |
| tomcat-embed-core | 9.0.56 | via Boot 2.6.2 | CVE-2022-42252, CVE-2023-46589 |
| log4j-core / log4j-api | 2.14.1 | pinned (`log4j2.version`) | CVE-2021-44228 (Log4Shell), CVE-2021-45046, CVE-2021-45105, CVE-2021-44832 |
| snakeyaml | 1.29 | pinned (`snakeyaml.version`) | CVE-2022-25857, CVE-2022-38749, CVE-2022-1471 |
| jackson-databind | 2.12.3 | pinned (`jackson-bom.version`) | CVE-2020-36518, CVE-2022-42003, CVE-2022-42004 |
| h2 | 1.4.199 | pinned (`h2.version`) | CVE-2021-23463, CVE-2021-42392, CVE-2022-23221 |
| commons-text | 1.9 | pinned | CVE-2022-42889 (Text4Shell) |
| commons-collections | 3.2.1 | pinned | CVE-2015-7501 (deserialization) |
| commons-io | 2.6 | pinned | CVE-2021-29425 |
| commons-fileupload | 1.3.3 | pinned | CVE-2023-24998 |
| guava | 30.0-jre | pinned | CVE-2020-8908, CVE-2023-2976 |
| gson | 2.8.6 | pinned | CVE-2022-25647 |
| httpclient | 4.5.12 | pinned | CVE-2020-13956 |
| okhttp | 4.9.0 | pinned | outdated (no major CVE known to me) |
| xstream | 1.4.17 | pinned | CVE-2021-39139 to CVE-2021-39154, CVE-2021-43859, CVE-2022-41966 |
| dom4j | 2.1.1 | pinned | CVE-2020-10683 |
| okio (via okhttp) | 2.8.0 | transitive | CVE-2023-3635 |
| springdoc-openapi-ui | 1.6.4 | pinned | outdated; brings swagger-core 2.1.12 and swagger-ui webjar 4.1.3 |
| hibernate-core / hibernate-validator | 5.6.3 / 6.2.0 | via Boot / pinned | outdated |

Transitive dependencies worth watching: `okio`, `httpcore` 4.4.15, `mxparser` / `xmlpull` (via XStream), `byte-buddy`, `jboss-logging`. Note that `kotlin-stdlib` resolved to 1.6.10 (the Boot BOM upgraded it) and `commons-codec` to 1.15, so neither is expected to be flagged.

### Frontend (npm)

| Library | Version | How | Example CVEs |
|---|---|---|---|
| axios | 0.21.1 | pinned | CVE-2020-28168, CVE-2021-3749, CVE-2023-45857 |
| lodash | 4.17.20 | pinned | CVE-2020-28500, CVE-2021-23337 |
| moment | 2.29.1 | pinned | CVE-2022-24785, CVE-2022-31129 |
| vite / esbuild | 4.5.14 / 0.18.20 | dev tooling | old dev server; may have dev-server advisories |

## Testing a CVE fixer

1. Scan: run your tool against `backend/pom.xml` and `frontend/package.json`.
2. Apply its fixes (version bumps, removing the pinned overrides).
3. Verify the app still works: `run.cmd`, click **Surprise me**, check Swagger and `/actuator/health`.

Things the fixer may hit: Spring Boot 2.6 to 2.7/3.x migration (`javax.*` to `jakarta.*`), H2 1.4 to 2.x (the schema dialect changes), Log4j override properties, and Java 11 vs 17.

## Project layout

```
cookie-surprise/
├── run.cmd / run.sh      one-command launchers
├── backend/              Spring Boot app (controller, service, model, config)
└── frontend/             React + Vite app
```
