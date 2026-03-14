# API Draft

## Auth
- POST `/auth/login`
- POST `/auth/logout`
- GET `/auth/session`

## Routes
- GET `/api/v1/routes`
- GET `/api/v1/routes/{id}`
- GET `/api/v1/routes/{id}/stations`

## Stations
- GET `/api/v1/stations`
- GET `/api/v1/stations/{id}`
- GET `/api/v1/stations/{id}/stopping-trains`

## Depots
- GET `/api/v1/depots`
- GET `/api/v1/depots/{id}`
- GET `/api/v1/depots/{id}/timetable`
- POST `/api/v1/depots/{id}/timetable/refresh`

## Trains / Occupancy
- GET `/api/v1/trains`
- GET `/api/v1/occupancy`
- GET `/api/v1/snapshot`

## WebSocket events
- `auth.login`
- `dashboard.snapshot`
- `dashboard.trains`
- `dashboard.occupancy`
- `editor.station.save`
- `editor.route.save`
- `editor.depot.save`
- `editor.timetable.refresh`
