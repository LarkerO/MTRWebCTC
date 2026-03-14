# MTRWebCTC Architecture

## 1. Scope

MTRWebCTC is an addon mod for MTR 3.x.x. It exposes MTR operational and editable railway state through:

- authenticated WebSocket gateway
- HTTP/JSON APIs
- browser UI
- optional in-game screens for the same editing operations

## 2. Loader/layout strategy

Inspired by Hydroline beacon-provider:

- `common/` contains DTOs, protocol definitions, snapshot generators, and abstract service interfaces.
- loader projects only provide bootstrap, loader-specific event wiring, config path resolution, and MTR runtime bindings.
- common code is compiled once and shaded into each loader jar.

## 3. MTR-facing features

### Read-side
- stations
- platforms
- routes
- depots
- route -> ordered platforms/stations
- station -> stopping routes / trains
- live trains with speed, route, next station
- occupancy state for section/platform/depot track

### Write-side
- create / edit / delete station metadata
- create / edit / delete route metadata
- create / edit / delete depot metadata
- update depot dispatch frequency and departures
- refresh/rebuild route scheduling structures

## 4. Gateway design

Transport:
- HTTP for bootstrap and simple reads
- WebSocket for live subscriptions, commands, and dashboard streaming

Security:
- local config file with bind address/port/auth secret
- session-based login over WebSocket/HTTP
- optional WebAuthn-compatible flow for browser authentication
- role model: admin / operator / viewer

## 5. API surfaces

### Public read APIs
- `GET /api/v1/routes`
- `GET /api/v1/routes/{id}`
- `GET /api/v1/stations`
- `GET /api/v1/stations/{id}/stops`
- `GET /api/v1/depots`
- `GET /api/v1/trains`
- `GET /api/v1/occupancy`
- `GET /api/v1/snapshot`

### Mutating APIs
- `POST /api/v1/stations`
- `PATCH /api/v1/stations/{id}`
- `DELETE /api/v1/stations/{id}`
- `POST /api/v1/routes`
- `PATCH /api/v1/routes/{id}`
- `DELETE /api/v1/routes/{id}`
- `POST /api/v1/depots`
- `PATCH /api/v1/depots/{id}`
- `DELETE /api/v1/depots/{id}`
- `POST /api/v1/depots/{id}/timetable/refresh`

### WebSocket channels
- `auth.login`
- `snapshot.subscribe`
- `trains.subscribe`
- `occupancy.subscribe`
- `station_stops.subscribe`
- `command.execute`

## 6. Occupancy model

Since MTR is largely automated and switch control is not central here:

- section occupancy = active train mapped onto route/platform adjacency segment
- platform occupancy = train currently dwelling at platform or entering/leaving threshold
- depot occupancy = train assigned to depot/siding/launch track where identifiable from MTR runtime state

## 7. Frontend pages

- login
- system map/dashboard
- trains board
- station management
- route management
- depot management
- timetable editor
- API explorer/debug panel

## 8. Phasing

### Phase 1
- project scaffold
- build matrix
- config loading
- gateway shell
- health endpoint
- snapshot DTOs

### Phase 2
- read-only APIs for stations/routes/depots/trains
- web dashboard MVP

### Phase 3
- mutation APIs and in-game UI screens
- timetable refresh operations
- authenticated command execution

### Phase 4
- advanced subscriptions, audit logging, hardened auth, docs
