# Question 3 – Part B: Proposed Design (CRC Cards)

---
**Class:** Reservation

**Responsibilities:**
- Know the requester, the facility and the number of hours reserved
- Calculate its own total cost (facility rate × hours, then the requester's discount)
- Provide its data (names, email, hours, total) to other classes in a read-only way

**Collaborators:**
- Requester
- Facility

---
**Class:** Facility (abstract; subclasses Classroom, ConferenceRoom, Auditorium)

**Responsibilities:**
- Know the facility name
- Know and provide its own hourly rate (Classroom 50.0, ConferenceRoom 100.0, Auditorium 250.0, each in its own subclass)

**Collaborators:**
- Reservation

---
**Class:** Requester (abstract; subclasses Student, Faculty, StandardRequester)

**Responsibilities:**
- Know the requester's name and email
- Apply its own discount to a cost (Student 50%, Faculty 25% off, StandardRequester none)

**Collaborators:**
- Reservation

---
**Class:** ReservationFactory

**Responsibilities:**
- Create a Reservation from raw input (names, email, facility type, requester type, hours)
- Map the facility type to the correct Facility subclass
- Map the requester type to the correct Requester subclass
- Throw IllegalArgumentException("Unsupported facility type") for an unknown facility type

**Collaborators:**
- Reservation
- Facility (and its subclasses)
- Requester (and its subclasses)

---
**Class:** ReservationService

**Responsibilities:**
- Coordinate the processing of a reservation from start to finish
- Ask the repository to save the reservation
- Ask the printer to display the confirmation
- Ask the notifier to send the confirmation and report when it was processed

**Collaborators:**
- Reservation
- ReservationRepository
- ConfirmationPrinter
- NotificationService

---
**Class:** ReservationRepository (interface; implementation FileReservationRepository)

**Responsibilities:**
- Define how a reservation is saved
- FileReservationRepository appends the reservation record to reservations.txt

**Collaborators:**
- Reservation

---
**Class:** ConfirmationPrinter

**Responsibilities:**
- Format and display the reservation confirmation (requester, facility, hours, total)

**Collaborators:**
- Reservation

---
**Class:** NotificationService (interface; implementation EmailNotificationService)

**Responsibilities:**
- Define how a requester is notified that a reservation is confirmed
- EmailNotificationService sends the confirmation to the requester's email and reports the processing time

**Collaborators:**
- Reservation
- Requester