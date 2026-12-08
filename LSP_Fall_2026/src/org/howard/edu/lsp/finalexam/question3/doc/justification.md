# Question 3 – Part C: Justification of Proposed Design

The proposed design replaces one class that does everything with small classes that each have one responsibility, which addresses each deficiency identified in Part A.

**God class / low cohesion (Part A #1).** The single `processReservation()` method is split across `Reservation` (cost), `ReservationRepository` (saving), `ConfirmationPrinter` (display) and `NotificationService` (notifying). Each CRC card has a single, focused set of responsibilities, so each class has one reason to change. `ReservationService` only coordinates; it does not do the work itself.

**Broken encapsulation (#2).** The public fields are replaced by `Reservation`, `Facility` and `Requester` objects that own their data and expose behavior and read-only access instead. State is no longer open to modification by any class.

**Missing abstractions (#3).** Facilities, requesters and reservations are now real classes. The string type codes are turned into `Facility` and `Requester` hierarchies, so the domain model matches the problem.

**Conditionals instead of polymorphism (#4).** The `if / else if` chains are replaced by polymorphism. Each `Facility` subclass supplies its own rate and each `Requester` subclass applies its own discount. Adding a new facility or requester type means adding a subclass (plus one mapping in `ReservationFactory`) without changing `Reservation` or `ReservationService`, which follows the Open/Closed Principle.

**Hard-coded rules and Tell, Don't Ask (#5).** Rates now live in the Facility subclasses and discounts in the Requester subclasses, the objects that own that knowledge. `Reservation` tells a facility and requester to supply their values instead of examining type strings, so intelligence is distributed rather than centralized.

**Tight coupling (#6).** `ReservationService` depends on the `ReservationRepository` and `NotificationService` interfaces, not on `FileWriter` or `System.out` directly. Saving to a database or sending a real email means writing a new implementation class without touching the service, which follows Dependency Inversion.

**Weak modularity and extensibility (#7).** Because each part is isolated behind its own class or interface, each can be reused, replaced and tested independently. The planned expansions (new facilities, discounts, storage or notification methods) can be added as new classes instead of enlarging a single method.

**Preserved functionality.** The same reservation is still priced with the same rates and discounts, confirmed on screen, saved to `reservations.txt`, and notified, and an unsupported facility type still throws `IllegalArgumentException`. The behavior is the same, but the structure is better.