# Parking Lot UML Diagram

```mermaid
classDiagram
direction TB

class App

namespace models {
  class ParkingLot {
    -String parkingLotId
    -String name
    -List<ParkingFloor> floors
    -Map<String, Ticket> activeTickets
    -stratergy.PricingStratergy pricingStrategy
    -stratergy.SlotAllocationStratergy allocationStrategy
    -int totalSlots
    -int availableSlots
    +addFloor(floor)
    +parkVehicle(vehicle) Ticket
    +exitVehicle(ticketId) double
    +calculateCost(ticketId, hours) double
    +getAllAvailableSlotsByType(type) List<ParkingSlot>
  }

  class ParkingFloor {
    -int floorNumber
    -TreeSet<ParkingSlot> slotTree
    -List<ParkingSlot> slots
    +addSlot(slot)
    +getAvailableSlots() List<ParkingSlot>
    +getAvailableSlotsByType(type) List<ParkingSlot>
    +getSlotById(id) ParkingSlot
    +getTotalSlots() int
    +getAvailableSlotCount() int
  }

  class ParkingSlot {
    -int slot_id
    -SlotType slotType
    -boolean isAvailable
    -Vehicle currentVehicle
    +park(v)
    +vacate()
  }

  class "ParkingSlot.ParkingSlotBuilder" as ParkingSlotBuilder {
    -int slot_id
    -SlotType slotType
    -boolean isAvailable
    -Vehicle currentVehicle
    +withAvailability(boolean)
    +currenVehicle(Vehicle)
    +build() ParkingSlot
  }

  class Ticket {
    -String ticketId
    -Vehicle vehicle
    -ParkingSlot slot
    -LocalDateTime entryTime
    -LocalDateTime exitTime
    -double price
    -boolean isPaid
  }

  class Vehicle {
    -String vehicleNumber
    -VehicleType vehicleType
  }

  enum VehicleType {
    CAR
    BIKE
    BUS
    CYCLE
  }

  enum SlotType {
    SMALL
    MEDIUM
    BIG
  }
}

namespace decorators {
  class VehicleDecorator {
    -models.Vehicle vehicle
  }
  class ElectricVehicleDecorator {
    -boolean needsCharging
    -double batteryLevel
  }
  class ParkingSlotDecorator {
    -models.ParkingSlot parkingSlot
  }
  class ChargingDecorator {
    -boolean hasChargingStation
    -double chargingRate
  }
  class CleaningDecorator {
    -boolean hasCleaningService
    -double cleaningFee
  }
}

namespace stratergy {
  interface PricingStratergy {
    +calculatePrice(slot, vehicle, entryTime, exitTime) double
  }
  class HourlyPricingStrategy {
    -double baseHourlyRate
    -double smallSlotMultiplier
    -double mediumSlotMultiplier
    -double bigSlotMultiplier
  }
  class FlatRatePricingStrategy {
    -double flatRate
  }
  class ElectricVehiclePricingStrategy {
    -PricingStratergy baseStrategy
    -double chargingRatePerHour
  }

  interface SlotAllocationStratergy {
    +allocateSlot(availableSlots, vehicle, requiredSlotType) models.ParkingSlot
  }
  class ClosestSlotAllocationStrategy {
    -int entranceGate
  }
  class FirstAvailableSlotStrategy
}

namespace exceptions {
  class ParkingSlotNotAvailableException
  class InvalidTicketException
  class InvalidVehicleTypeException
}

App --> models.ParkingLot : uses
models.ParkingLot "1" *-- "many" models.ParkingFloor : contains
models.ParkingFloor "1" *-- "many" models.ParkingSlot : contains
models.Ticket "1" o-- "1" models.Vehicle : vehicle
models.Ticket "1" o-- "1" models.ParkingSlot : slot
models.ParkingLot "1" o-- "many" models.Ticket : activeTickets
models.Vehicle o-- models.VehicleType
models.ParkingSlot o-- models.SlotType

decorators.VehicleDecorator <|-- decorators.ElectricVehicleDecorator
models.Vehicle <|-- decorators.VehicleDecorator
decorators.ParkingSlotDecorator <|-- decorators.ChargingDecorator
decorators.ParkingSlotDecorator <|-- decorators.CleaningDecorator
decorators.ParkingSlotDecorator *-- models.ParkingSlot

stratergy.PricingStratergy <|.. stratergy.HourlyPricingStrategy
stratergy.PricingStratergy <|.. stratergy.FlatRatePricingStrategy
stratergy.PricingStratergy <|.. stratergy.ElectricVehiclePricingStrategy
models.ParkingLot o-- stratergy.PricingStratergy : pricingStrategy
models.ParkingLot o-- stratergy.SlotAllocationStratergy : allocationStrategy
stratergy.SlotAllocationStratergy <|.. stratergy.ClosestSlotAllocationStrategy
stratergy.SlotAllocationStratergy <|.. stratergy.FirstAvailableSlotStrategy
stratergy.ElectricVehiclePricingStrategy o-- stratergy.PricingStratergy : baseStrategy
stratergy.ElectricVehiclePricingStrategy ..> decorators.ElectricVehicleDecorator : checks type

models.ParkingSlot ..> exceptions.ParkingSlotNotAvailableException : throws
decorators.ChargingDecorator ..> exceptions.ParkingSlotNotAvailableException : throws
decorators.CleaningDecorator ..> exceptions.ParkingSlotNotAvailableException : throws
```

Notes:
- The package name `stratergy` intentionally follows the source directory naming.
- `App` demonstrates interactive usage: initialization, parking, exit, and status.

