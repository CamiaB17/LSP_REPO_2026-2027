# Question 3 – Part A: Object-Oriented Design Evaluation

`ReservationProcessor` works, but it is a poorly designed class from an object-oriented standpoint. The deficiencies below are tied to specific parts of the implementation.

## 1. God class with low cohesion (violates the Single Responsibility Principle)
`processReservation()` does at least five unrelated jobs in one method:
1. determines the hourly rate for a facility,
2. applies the requester discount,
3. prints the confirmation to the console,
4. persists the reservation to `reservations.txt` with `FileWriter`,
5. "sends" the notification and prints the processing timestamp.

Each job is a separate responsibility with its own reason to change (pricing rules, file format, notification channel, output format). Because all of them live in one class, a change to any one forces edits to `ReservationProcessor` and risks breaking the others. Riel's heuristic that a class should capture one key abstraction is not met. This class mixes pricing, persistence, presentation and notification.

## 2. Broken encapsulation through public data
`requesterName`, `requesterEmail`, `facilityName`, `facilityType`, `requesterType` and `hours` are all `public` fields. Any class can read or change them at any time, so the object cannot protect its own state or enforce consistency. Data is exposed instead of being hidden behind behavior, which violates the information-hiding heuristic that a class's internals should be private.

## 3. Missing abstractions and "type codes" as strings
`facilityType` and `requesterType` are strings that stand in for real concepts. Classroom, conference room and auditorium are facilities with a rate, and student and faculty are requesters with a discount, but none of them exists as a class. The design models no facility, requester or reservation object. It is one procedure operating on loose data, so the domain concepts are lost.

## 4. Conditional logic instead of polymorphism (violates the Open/Closed Principle)
The `if / else if` chains on `facilityType` and `requesterType` decide behavior by checking type names. Adding a new facility (for example a lab) or a new requester type (for example staff) means editing `processReservation()`. The class is open to modification instead of closed to it, and the variation that polymorphism should handle is handled by branching.

## 5. Pricing rules hard-coded inside the class
The rates (50.0, 100.0, 250.0) and discounts (0.50, 0.75) are buried in the method. Knowledge that belongs to facilities and requesters is held by the processor, which breaks the heuristic of distributing system intelligence across the objects that own the knowledge. This also violates "Tell, Don't Ask": the processor interrogates type strings and computes everything itself instead of asking a facility for its rate or a requester for its discount.

## 6. Tight coupling to concrete implementations (violates Dependency Inversion)
The class depends directly on `System.out`, `FileWriter`, the hard-coded file name `"reservations.txt"` and `LocalDateTime.now()`. Switching to a database, a real email service or a GUI would require rewriting the class. The business logic cannot be reused or tested independently of console and file output, because high-level policy depends on low-level details instead of abstractions.

## 7. Weak modularity and poor extensibility
Since everything sits in one method, none of the parts can be reused or replaced independently. The university plans to expand the application, and each expansion (new facility, new discount, new storage or notification method) would increase the size and complexity of this one class.