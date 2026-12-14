# Assignment 11 – Car Fuel & Odometer Simulation

## Overview

This project simulates driving five cars in 25-mile increments until every car runs out of gas. It demonstrates object composition (each `Car` object contains both a `FuelGauge` object and an `Odometer` object), arrays of objects, and writing output to a text file (`Assignment11.txt`) using `PrintWriter`.

### Key Concepts
- Multi-class object composition (`Car` HAS-A `FuelGauge` and `Odometer`)
- Arrays of objects (`Car[]`) and enhanced `for-each` loops
- Simulating state changes step by step in a `while` loop
- File output with `java.io.File`, `java.io.PrintWriter`, and `throws IOException`
- Private fields, getters, and setters

---

## Objectives

1. **Task 1:** Create five `Car` objects and store them in a `Car[]` array.
2. **Task 2:** Display the starting details of all cars and write them to `Assignment11.txt`.
3. **Task 3:** Simulate driving each car 25 miles per iteration until all cars run out of gas, recording and printing the order in which each car runs empty.
4. **Task 4:** Display the final mileage and remaining gallons for all cars at the end of the simulation.

---

## Car Data

| Owner | Model | MPG | Starting Gallons | Starting Mileage |
|---|---|---:|---:|---:|
| Donkey | Toyota Tundra | 15.0 | 8.0 | 34000.0 |
| Fiona | Audi Q7 | 21.0 | 10.0 | 7110.0 |
| Shrek | Jeep CJ5 | 14.0 | 5.0 | 11800.0 |
| Farquad | Smart Car | 42.0 | 4.0 | 82700.0 |
| Dragon | Chevy Suburban | 12.0 | 30.0 | 150245.0 |

---

## Class Specifications

- **`CarFuelSimulation`:** Contains `main()`, `createCars()`, `printCars()`, `simulation()`, `areAllCarsOutOfGas()`, and `writeCarDetailsToFile()`.
- **`Car`:** Stores `owner`, `model`, `mpg`, `fuelLevel` (`"Has Gas"` / `"Empty"`), `odometer` (`Odometer`), and `fuelGauge` (`FuelGauge`).
- **`FuelGauge`:** Stores `gallons` and provides `getGallons()` and `updateGallons(double gallonsUsed)`.
- **`Odometer`:** Stores `mileage` and provides `getMileage()` and `updateMiles(double milesTraveled)`.

---

## Example Output

```text
Cars at start of simulation:
-----------------------------------------------------------------------------------------
Owner      Model              MPG        Gallons    Mileage
Donkey     Toyota Tundra      15.00      8.00       34000.00
Fiona      Audi Q7            21.00      10.00      7110.00
Shrek      Jeep CJ5           14.00      5.00       11800.00
Farquad    Smart Car          42.00      4.00       82700.00
Dragon     Chevy Suburban     12.00      30.00      150245.00

All cars are ready - start the simulation
The cars ran out of gas in this order:
--------------------------------------------------------------------------------
Ran out of gas: Shrek
Ran out of gas: Donkey
Ran out of gas: Farquad
Ran out of gas: Fiona
Ran out of gas: Dragon

Cars at end of simulation:
-----------------------------------------------------------------------------------------
Owner      Model              MPG        Gallons    Mileage
Donkey     Toyota Tundra      15.00      1.33       34100.00
Fiona      Audi Q7            21.00      0.48       7310.00
Shrek      Jeep CJ5           14.00      1.43       11850.00
Farquad    Smart Car          42.00      0.43       82850.00
Dragon     Chevy Suburban     12.00      0.83       150595.00
```

---

## Skills Demonstrated

- Coordinating four interacting classes in one simulation program.
- Delegating nested object updates through getters (`car.getFuelGauge().updateGallons(...)`).
- Writing formatted data to a text file with `PrintWriter`.
- Tracking termination state across a collection with `areAllCarsOutOfGas()`.
