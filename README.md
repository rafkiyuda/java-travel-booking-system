# Safarika — Travel Booking System
### Introduction to Programming for Business — COSC6047035
**Group 3 | TWBA - LEC**

> **v1.1** — Improved: correct seat restoration on cancellation, total hotel price calculation, search result sorting, and input validation.

| Name | NIM |
|------|-----|
| Gabriella Rosefanny | 2802600754 |
| Gefy Aqiilah Aqshal | 2802605944 |
| Muhammad Rafki Yudawijaya | 2802608845 |
| Shahrul Ario Bagaskoro | 2702466044 |
| Sylvia Tri Sekarwangi | 2802604172 |

---

## Overview

**Safarika** is a Java-based console application that simulates a travel booking marketplace inspired by platforms like **Traveloka** and **Tiket.com**. Users can browse, search, book, and cancel flight and hotel services through a text-based interface.

---

## Features & Menu

| Menu | Feature | Description |
|------|---------|-------------|
| 1 | View All Flights | Display all available flights with seats and price |
| 2 | View All Hotels | Display all available hotels with rooms and price |
| 3 | Search & Book Flight | Search by origin, destination, date, passengers — then book |
| 4 | Search & Book Hotel | Search by location, check-in, check-out, guests — then book |
| 5 | Cancel Reservation | Cancel any booking using its confirmation number |
| 6 | View All My Bookings | List all active reservations with full details |
| 0 | Exit | Exit the application |

---

## Project Structure

```
travelapp/
├── src/
│   ├── Main.java                        Entry point
│   ├── TravelApp.java                   Core controller & business logic
│   ├── Bookable.java                    Interface
│   ├── Reservation.java                 Sealed abstract class
│   ├── FlightReservation.java           Final class, extends Reservation
│   ├── HotelReservation.java            Final class, extends Reservation
│   ├── Flight.java                      Entity class
│   ├── Hotel.java                       Entity class
│   ├── ConfirmationGenerator.java       Final utility class
│   └── ReservationNotFoundException.java  Custom exception
├── bin/
└── README.md
```

---

## Class Design (9 Classes)

| Class | Type | Role |
|-------|------|------|
| `Bookable` | Interface | Contract: `book()`, `cancel()`, `display()`, `getConfirmationNumber()` |
| `Reservation` | Sealed Abstract Class | Base for all reservations, implements `Bookable` |
| `FlightReservation` | Final Class | Flight booking, extends `Reservation` |
| `HotelReservation` | Final Class | Hotel booking, extends `Reservation` |
| `Flight` | Entity Class | Represents a flight service |
| `Hotel` | Entity Class | Represents a hotel service |
| `TravelApp` | Controller Class | All business logic, collections, menu loop |
| `Main` | Driver Class | Entry point, creates `TravelApp` and calls `run()` |
| `ConfirmationGenerator` | Final Utility Class | Generates 6-digit random confirmation numbers |
| `ReservationNotFoundException` | Custom Exception | Thrown when confirmation number is not found |

---

## OOP Concepts Coverage

| Concept | Implementation |
|---------|----------------|
| **Encapsulation** | All fields in `Flight` & `Hotel` are `private`, accessed via getters/setters |
| **Abstract Class** | `Reservation` is abstract with abstract method `display()` |
| **Sealed Class** | `Reservation` sealed — only permits `FlightReservation` and `HotelReservation` |
| **Final Class** | `FlightReservation`, `HotelReservation`, `ConfirmationGenerator` are `final` |
| **Interface** | `Bookable` defines the booking contract |
| **Inheritance** | `FlightReservation` and `HotelReservation` extend `Reservation` |
| **Polymorphism** | `viewAllBookings()` iterates as `Bookable`, calls `display()` on any reservation type |
| **Lambda & Stream** | `searchFlights()` and `searchHotels()` use `.stream().filter().collect()` |
| **Pattern Matching** | `cancelReservation()` uses `instanceof FlightReservation fr` (Java 17) |
| **Custom Exception** | `ReservationNotFoundException` thrown and caught in cancel flow |
| **Exception Handling** | `readInt()` catches `NumberFormatException`, cancel catches custom exception |
| **Collections** | `ArrayList<Flight>`, `ArrayList<Hotel>`, `ArrayList<Reservation>` |
| **Random** | `ConfirmationGenerator` uses `Random` to generate 6-digit confirmation number |

---

## Use Case Diagram

```mermaid
flowchart TD
    User(["👤 User"])

    subgraph TBS["Travel Booking System — Safarika"]
        UC1(["View All Flights"])
        UC2(["View All Hotels"])
        UC3(["Search & Book Flight"])
        UC4(["Search & Book Hotel"])
        UC5(["Cancel Reservation"])
        UC6(["View All My Bookings"])
        UC7(["Generate Confirmation Number"])
    end

    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    UC3 -.->|include| UC7
    UC4 -.->|include| UC7
```

---

## Class Diagram

```mermaid
classDiagram
    class Bookable {
        <<interface>>
        +book() void
        +cancel() void
        +display() void
        +getConfirmationNumber() int
    }

    class Reservation {
        <<sealed abstract>>
        #confirmationNumber int
        #guestName String
        #contactInfo String
        +getConfirmationNumber() int
        +getGuestName() String
        +getContactInfo() String
        +display() void
        +cancel() void
    }

    class FlightReservation {
        <<final>>
        -flight Flight
        -passengers int
        +FlightReservation(Flight, String, String, int, int)
        +getFlight() Flight
        +getPassengers() int
        +book() void
        +display() void
    }

    class HotelReservation {
        <<final>>
        -hotel Hotel
        -checkIn String
        -checkOut String
        -guests int
        +HotelReservation(Hotel, String, String, String, String, int, int)
        +getHotel() Hotel
        +getCheckIn() String
        +getCheckOut() String
        +getGuests() int
        +calculateNights() long
        +book() void
        +display() void
    }

    class Flight {
        -flightNumber String
        -origin String
        -destination String
        -date String
        -availableSeats int
        -price double
        +getFlightNumber() String
        +getOrigin() String
        +getDestination() String
        +getDate() String
        +getAvailableSeats() int
        +getPrice() double
        +setAvailableSeats(int) void
        +toString() String
    }

    class Hotel {
        -hotelId String
        -name String
        -location String
        -availableRooms int
        -pricePerNight double
        +getHotelId() String
        +getName() String
        +getLocation() String
        +getAvailableRooms() int
        +getPricePerNight() double
        +setAvailableRooms(int) void
        +toString() String
    }

    class TravelApp {
        -flights ArrayList~Flight~
        -hotels ArrayList~Hotel~
        -reservations ArrayList~Reservation~
        +run() void
        +viewAllFlights() void
        +viewAllHotels() void
        +searchFlights(String, String, String, int) List~Flight~
        +searchHotels(String, int) List~Hotel~
        +cancelReservation(int) void
        +viewAllBookings() void
        -readInt(String, int) int
        -readNonEmptyString(String) String
    }

    class Main {
        +main(String[]) void
    }

    class ConfirmationGenerator {
        <<final>>
        +generate()$ int
    }

    class ReservationNotFoundException {
        +ReservationNotFoundException(String)
    }

    Bookable <|.. Reservation : implements
    Reservation <|-- FlightReservation : extends
    Reservation <|-- HotelReservation : extends
    FlightReservation --> Flight : has
    HotelReservation --> Hotel : has
    TravelApp o-- Flight : stores
    TravelApp o-- Hotel : stores
    TravelApp o-- Reservation : stores
    Main --> TravelApp : creates
    TravelApp ..> ConfirmationGenerator : uses
    TravelApp ..> ReservationNotFoundException : throws
```

---

## Activity Diagrams (Swimlane)

### 1. Search & Book Flight

```mermaid
flowchart TD
    subgraph USER["👤 USER"]
        A([Start])
        B["Enter: origin, destination, date, passengers"]
        E{"Valid selection?"}
        F["Show error — re-select"]
        G["Enter passenger name & contact"]
        K([End])
    end

    subgraph SYSTEM["⚙️ SYSTEM"]
        C["Search ArrayList(Flight) via Stream + Lambda"]
        D{"Found?"}
        H["Display flight list"]
        I["Display: Tidak ada penerbangan tersedia"]
        J{"Retry?"}
        K2([End])
        L["Create FlightReservation\nGenerate 6-digit confirmNum\nReduce availableSeats\nAdd to reservations"]
        M["Print booking confirmation"]
    end

    A --> B --> C --> D
    D -->|YES| H --> E
    D -->|NO| I --> J
    J -->|YES| C
    J -->|NO| K2
    E -->|NO| F --> E
    E -->|YES| G --> L --> M --> K
```

---

### 2. Search & Book Hotel

```mermaid
flowchart TD
    subgraph USER["👤 USER"]
        A([Start])
        B["Enter: location, check-in, check-out, guests"]
        E{"Valid selection?"}
        F["Show error — re-select"]
        G["Enter guest name & contact"]
        K([End])
    end

    subgraph SYSTEM["⚙️ SYSTEM"]
        C["Search ArrayList(Hotel) via Stream + Lambda"]
        D{"Found?"}
        H["Display hotel list"]
        I["Display: Tidak ada hotel tersedia"]
        J{"Retry?"}
        K2([End])
        L["Create HotelReservation\nGenerate 6-digit confirmNum\nReduce availableRooms\nAdd to reservations"]
        M["Print booking confirmation"]
    end

    A --> B --> C --> D
    D -->|YES| H --> E
    D -->|NO| I --> J
    J -->|YES| C
    J -->|NO| K2
    E -->|NO| F --> E
    E -->|YES| G --> L --> M --> K
```

---

### 3. Cancel Reservation

```mermaid
flowchart TD
    subgraph USER["👤 USER"]
        A([Start])
        B["Enter confirmation number"]
        K["See success / error message"]
        Z([End])
    end

    subgraph SYSTEM["⚙️ SYSTEM"]
        C["Iterate reservations list"]
        D{"instanceof FlightReservation?"}
        E{"Confirm # matches?"}
        F{"instanceof HotelReservation?"}
        G{"Confirm # matches?"}
        H["Restore availableSeats\nRemove from list"]
        I["Restore availableRooms\nRemove from list"]
        J["Throw ReservationNotFoundException"]
        M["Print: Pembatalan Berhasil"]
    end

    A --> B --> C --> D
    D -->|YES| E
    D -->|NO| F
    E -->|YES| H --> M --> K --> Z
    E -->|NO| F
    F -->|YES| G
    F -->|NO| J --> K --> Z
    G -->|YES| I --> M
    G -->|NO| J
```

---

## Sample Data

### Flights
| Flight # | Route | Date | Seats | Price |
|----------|-------|------|-------|-------|
| GA-101 | Jakarta → Bali | 2025-06-01 | 50 | Rp 850.000 |
| GA-202 | Jakarta → Surabaya | 2025-06-01 | 30 | Rp 450.000 |
| QG-303 | Bali → Jakarta | 2025-06-02 | 40 | Rp 820.000 |
| JT-404 | Surabaya → Bali | 2025-06-03 | 25 | Rp 600.000 |
| GA-505 | Jakarta → Lombok | 2025-06-01 | 20 | Rp 950.000 |
| ID-606 | Bali → Surabaya | 2025-06-02 | 35 | Rp 480.000 |
| SJ-707 | Lombok → Jakarta | 2025-06-04 | 18 | Rp 910.000 |

### Hotels
| ID | Hotel | Location | Rooms | Price/night |
|----|-------|----------|-------|-------------|
| H001 | The Ritz Bali | Bali | 10 | Rp 1.500.000 |
| H002 | Garden Inn | Surabaya | 15 | Rp 750.000 |
| H003 | Aloft Jakarta | Jakarta | 20 | Rp 1.200.000 |
| H004 | Lombok Beach Resort | Lombok | 8 | Rp 2.000.000 |
| H005 | Seminyak Villa | Bali | 5 | Rp 3.000.000 |
| H006 | Grand Mercure Jakarta | Jakarta | 12 | Rp 1.800.000 |

---

## How to Run

### In Eclipse (Recommended)
1. `File` → `Open Projects from File System` → select the `travelapp` folder
2. Right-click `Main.java` → `Run As` → `Java Application`

> Eclipse bundles **Java 21** which fully supports sealed classes, pattern matching, and lambda expressions used in this project.

### Via Terminal (requires Java 17+)
```bash
# Compile
find src -name "*.java" | xargs javac -d bin --release 17

# Run
java -cp bin Main
```

---

## Grading Criteria

| Criteria | Weight |
|----------|--------|
| Functionality & Features | 40% |
| Object-Oriented Design | 20% |
| Java Language Features | 20% |
| Code Quality & Readability | 10% |
| Documentation & Testing | 10% |

---

## Test Cases

| # | Action | Input | Expected Output |
|---|--------|-------|-----------------|
| 1 | View all flights | Menu: 1 | List of 7 flights |
| 2 | View all hotels | Menu: 2 | List of 6 hotels |
| 3 | Search flight (found) | Jakarta, Bali, 2025-06-01, 2 | GA-101 listed, sorted by price |
| 4 | Search flight (not found) | Jakarta, Bali, 2025-01-01, 2 | "Tidak ada penerbangan" |
| 5 | Book flight (2 pax), cancel | GA-101, 2 passengers → then cancel | Seats restored +2 (not +1) |
| 6 | Search hotel (found) | Bali, any dates, 2 | H001 & H005 sorted by price |
| 7 | Book hotel (2 nights) | Check-in 2025-06-01, check-out 2025-06-03 | Total = 2 × price/night shown |
| 8 | View bookings | Menu: 6 | All active reservations with totals |
| 9 | Cancel (valid) | Enter valid confirmation # | "Cancelled successfully" |
| 10 | Cancel (invalid) | Enter wrong confirmation # | "No reservation found" |
| 11 | Invalid menu input | Enter "abc" | "Invalid input" re-prompt |
| 12 | Empty name input | Press Enter on name field | "Cannot be empty" re-prompt |
| 13 | Passengers = 0 | Enter 0 for passengers | "Must be at least 1" re-prompt |
| 14 | Negative passengers | Enter -1 | "Must be at least 1" re-prompt |
