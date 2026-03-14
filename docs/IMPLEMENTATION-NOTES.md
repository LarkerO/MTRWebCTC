# Implementation Notes

## Reference conclusions

### WebCTC
- Web-side CTC-style dashboard and editor
- Kotlin/JS + embedded server pattern in the legacy project
- station/route/signal/control-panel centric model

### beacon-provider
- shared `common` core
- per-loader modules split by MC version and loader
- protocol docs first, then implementation
- transport protocol decoupled from the game message bus

### MTR 3.x.x addon strategy
- addon only; no direct patching to MTR
- consume exposed MTR data model for routes/stations/platforms/depots/trains
- expose a better read API than MTR's existing map API
- add authenticated mutation layer focused on metadata and schedules

## Constraints
- MTR is automated; no RTM-style switch control requirement
- write operations must be safe, auditable, and permission-gated
- public APIs should support map/dashboard consumers even without full editor UI
