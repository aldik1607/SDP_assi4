# Bridge Pattern

This project demonstrates the Bridge (Мост) pattern by separating notifications (abstractions) from delivery channels (implementations). It shows how both dimensions can evolve independently without causing a class explosion.

## What the pattern does
- Abstractions: user-facing API/behavior (e.g., Alert, Report)
- Implementations: low-level mechanics (e.g., Email, SMS, Push)
- The abstraction holds a reference to an implementation via composition, allowing independent extension and runtime switching.

## Project structure
- `src/channel/` — implementations (Bridge Implementor)
  - `Channel` (interface)
  - `EmailChannel`, `SmsChannel`, `PushChannel`
- `src/notification/` — abstractions (Bridge Abstraction)
  - `Notification` (abstract)
  - `AlertNotification`, `ReportNotification`
- `src/Main.java` — small demo wiring abstractions to implementations


