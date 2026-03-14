# MTRWebCTC

MTRWebCTC is a cross-loader addon mod for **Minecraft Transit Railway (MTR) 3.x.x** that provides a Web-based CTC-style control panel, authenticated WebSocket API, and operational dashboards for stations, routes, depots, platforms, and live train occupancy.

## Targets

- MTR `3.x.x`
- Minecraft / loader targets:
  - Fabric 1.16.5
  - Forge 1.16.5
  - Fabric 1.18.2
  - Forge 1.18.2
  - Fabric 1.20.1
  - Forge 1.20.1

## Design goals

- Do **not** patch MTR itself; work as an addon mod.
- Reuse the multi-target, common-core structure inspired by `beacon-provider`.
- Package prefix: `cn.bg7qvu.mtrwebctc.*`
- Provide:
  - web control panel
  - authenticated WebSocket gateway
  - REST/HTTP info APIs for route and station-stop data
  - live occupancy board for inter-station sections, platforms, and depot tracks
  - CRUD/editing for stations, routes, depots, and depot schedules from both in-game UI and web UI

## Planned modules

- `common/` - shared API, DTOs, services, snapshot generation, gateway protocol
- `fabric-1.16.5/`, `forge-1.16.5/`
- `fabric-1.18.2/`, `forge-1.18.2/`
- `fabric-1.20.1/`, `forge-1.20.1/`
- `web/` - frontend sources bundled into loader jars
- `docs/` - protocol, architecture, and MTR integration notes

## Status

Scaffolding in progress.
