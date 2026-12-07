# Shared desktop UI boundaries

- Keep this module independent of APRS core and application AppModel classes.
- Accept state, callbacks, theme and content from consumers. No packet decoding,
  service endpoints, user data, network/filesystem access, hardware or updater logic.
- Keep platform map hosts and native runtime dependencies in their applications.
- Bound sidebars to their parent and keep essential close/navigation controls visible.
  Put overflowing content in a scrollbar-backed form. Keep routine errors and update
  questions in the application's information area.
- Check UI changes in both APRSERJ64 and APRSERJX, including small windows and both
  themes. Advance consumer submodule pins to the same tested revision.
- Do not add Android/iOS dependencies on desktop presentation components.
