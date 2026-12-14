# Auto Schematic Builder

Fabric client mod project for Minecraft 1.21.11.

## Current state

This is an initial project scaffold. It registers the **O** key and opens a dark in-game menu. The `.litematic` importer and block-placement engine are not implemented yet; the UI reports that honestly and does not claim a build has started.

## Planned features

- Litematica `.litematic` parsing and palette decoding
- Schematic preview and dimensions
- Rotation and mirroring
- Placement using ordinary client interactions, with reach/inventory/cooldown checks
- Pause, resume, stop and progress

No packet exploits or server-protection bypasses.

## Build

Requires Java 21 and Gradle 8.14 or compatible. Run:

    gradle build

The jar should appear under `build/libs/`.

A GitHub Actions workflow is included to build on pushes and upload the jar as an artifact.
