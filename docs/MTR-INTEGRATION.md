# MTR Integration Notes

## Constraints
- Target MTR line: `3.x.x`
- Addon-only approach: do not patch or fork MTR runtime behavior
- MTR train dispatch is largely automated; no RTM-style switch control is required

## Read-side data we need
- stations
- platforms
- routes and ordered stopping sequence
- depots and dispatch/timetable metadata
- active trains
- train speed
- next station
- occupancy mapped to section/platform/depot track

## Write-side data we want
- station metadata CRUD
- route metadata CRUD
- depot metadata CRUD
- timetable refresh/rebuild commands
- station/route/depot edits from both web and in-game UI

## Adapter strategy
Each loader/version module will eventually provide an adapter implementing `MtrDataFacade`.
The common module must only depend on stable DTOs and interfaces.

## Public APIs we will expose beyond MTR map API
- route information
- station stopping train table
- depot/timetable view
- occupancy board data
- summarized network snapshot
