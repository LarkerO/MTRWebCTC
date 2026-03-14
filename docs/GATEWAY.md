# Gateway Protocol Draft

MTRWebCTC uses HTTP + WebSocket.

## HTTP bootstrap
- `GET /health`
- `GET /api/v1/routes`
- `GET /api/v1/stations`
- `GET /api/v1/depots`
- `GET /api/v1/trains`
- `GET /api/v1/occupancy`

## WebSocket envelope
```json
{
  "type": "handshake|handshake_ack|request|response|ping|pong|error",
  "timestamp": 1733836800000,
  "connectionId": "optional-uuid",
  "body": {}
}
```

## Handshake body
```json
{
  "protocolVersion": 1,
  "clientId": "web-dashboard",
  "token": "secret",
  "capabilities": ["snapshot", "commands"]
}
```

## Request body
```json
{
  "protocolVersion": 1,
  "requestId": "abc123",
  "action": "trains.subscribe",
  "payload": {}
}
```

## Initial actions
- `auth.login`
- `snapshot.subscribe`
- `trains.subscribe`
- `occupancy.subscribe`
- `station_stops.subscribe`
- `editor.station.save`
- `editor.route.save`
- `editor.depot.save`
- `editor.timetable.refresh`
