# AI Usage Declaration

| Date | Tool and version | Purpose | Prompt (summary) | What was generated | What you changed and why | Commit hash |
|---|---|---|---|---|---|---|
| 2026-12-28 | Claude Code (Claude Sonnet 5.6) | Debugging | Diagnose EndPosTable compiler error | Diagnosis (old Lombok on a new JDK); removed a duplicate courier assignment in DeliveryService | | |
| 2026-12-28 | Claude Code (Claude Sonnet 5.6) | Debugging | Fix courier assignment bug | Moved courier assignment out of the Delivery constructor | | |
| 2026-12-29 | Claude Code (Claude Sonnet 5.6) | Code generation | Give me all controllers and exception handling | 7 controllers, 8 request DTOs, 2 custom exceptions, 1 global exception handler, and find-and-replace edits for the services | | |
| 2026-12-29 | Claude Code (Claude Sonnet 5.6) | Code review and fixes | Correct my entity, service and repository code | Fixes in Delivery and its subclasses, Order, DeliveryService, PaymentService, OrderService; renamed package entity to model | | |
| 2026-12-30 | Claude Code (Claude Sonnet 5.6) | Project organisation | Remove the duplicate folder and fix the folder structure | Moved the project to the repository root, removed the empty starter project, kept its Maven wrapper | | |
| 2026-12-30 | Claude Code (Claude Sonnet 5.6) | Fix compile errors | Fix the errors in my project | Added the generated dto and exception packages, services throw the custom exceptions, removed a leftover duplicate folder and nested folder | | |
