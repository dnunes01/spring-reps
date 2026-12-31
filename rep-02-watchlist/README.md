# Rep 02: Watchlist API

A REST API for named watchlists, such as "Tech Stocks". Everything is stored in memory: no
database and no security. Time box: 90 minutes.

## Data

| Field | Rules |
|---|---|
| `id` | Identifies one watchlist |
| `name` | Required, 3–30 characters |
| `description` | Optional, at most 100 characters |

## Endpoints

| Request | Success | Failure |
|---|---|---|
| `POST /api/v1/watchlists` | 201, Location header, created body | 400 invalid, 409 duplicate name |
| `GET /api/v1/watchlists` | 200, list (may be empty) | none |
| `GET /api/v1/watchlists/{id}` | 200, body | 404 |
| `PUT /api/v1/watchlists/{id}` | 200, updated body | 400 invalid, 404, 409 duplicate name |
| `DELETE /api/v1/watchlists/{id}` | 204, no body | 404 |

## Rules

- Surrounding whitespace is never stored, and never counts toward the length limits.
- Duplicate names ignore case and surrounding whitespace: `Tech Stocks` and `  tech stocks `
  are duplicates.
- Saving a watchlist under its own existing name is not a conflict.
- A 409 returns a JSON body with a message naming the conflict.

## Progress

- [x] `POST`
- [x] `GET` all
- [x] `GET` by id
- [ ] `PUT`
- [x] `DELETE`

## Working rules

- Syntax or API question: ask any time.
- Design question or bug: try for about 10 minutes, then ask for one nudge.
- No looking at `HoldingsController` or the course code until it's finished.
