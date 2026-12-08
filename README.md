# APRSERJui

Shared Compose Desktop presentation components for APRSERJ64 and APRSERJX.
Android and iOS do not depend on this module. The APRS decoder/core has no UI dependency.

Version 0.2.0 owns ribbon tabs, the command strip, command groups/buttons,
right-side panel frames and exclusive panel state, scrollable forms, information
and update ribbons, help/settings controls, choice menus and the desktop color palette.
Applications supply values, actions, content, theme preferences and OS theme state. Settings, packet processing, map engines, OS theme
queries, serial/Bluetooth access, filesystem locations and updater execution remain
in the applications or APRS core as appropriate. No service endpoints or user data
belong here.

Both desktop applications pin this repository at `shared/APRSERJui` and include it
as `:aprserjui`. They must use the same tested revision for a coordinated UI change.
The current toolchain is Kotlin 2.4.20, Compose 1.12.1 and JDK 25. The module depends
on the common desktop UI artifact; each application supplies its own native runtime.

Build with `./gradlew build`. Consumer builds also compile this module. Validate
changes in both desktop applications, including dark/light themes, small windows,
scrolled sidebars and Linux Basic/Full map rendering before changing both pins.

Further extraction should move application-neutral components behind explicit data
and callback contracts. Keep AppModel and platform branches out of the shared UI.
Extract one feature at a time with behavior checks; do not copy whole app entry points.

AGPL-3.0-only. Extracted from APRSERJ64/APRSERJX, retaining their license.
