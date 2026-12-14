# Assignment 11 – Car Fuel & Odometer Simulation

## Overview

This project simulates driving five cars in 25-mile increments until every car runs out of gas. It builds on object composition—each `Car` object contains both an `Odometer` object and a `FuelGauge` object—and introduces writing program data to a text file (`Assignment11.txt`) using `PrintWriter`.

### Key Concepts
- Multi-class composition (`Car` HAS-A `Odometer` and `FuelGauge`)
- Arrays of objects (`Car[]`) and tracking simulation order in a second array (`carsOutOfGas`)
- File output with `java.io.File`, `java.io.PrintWriter`, and `throws IOException`
- Preventing negative state values inside mutator methods (`updateGallons()`)
- Coordinating four interacting classes in one Java file

---

## Objectives

1. **Task 1:** Create five `Car` objects using the specified values and store them in a `Car[]` array.
2. **Task 2:** Write the initial car details to `Assignment11.txt` and display the starting table on the console.
3. **Task 3:** Simulate driving the cars in 25-mile steps until all cars run out of gas, then display the cars in the exact order they ran out of gas.
4. **Task 4:** Display all cars at the end of the simulation with their updated mileage and remaining gallons.

---

## Car Data

| Index | Owner | Model | Fuel Economy | Starting Gallons | Starting Mileage |
|---:|---|---|---:|---:|---:|
| 0 | Donkey | Toyota Tundra | 15 mpg | 8 | 34000 |
| 1 | Fiona | Audi Q7 | 21 mpg | 10 | 7110 |
| 2 | Shrek | Jeep CJ5 | 14 mpg | 5 | 11800 |
| 3 | Farquad | Smart Car | 42 mpg | 4 | 82700 |
| 4 | Dragon | Chevy Suburban | 12 mpg | 30 | 150245 |

---

## Required Methods (`CarFuelSimulation`)

```java
// Creates the 5 Car objects from the table and fills the array
public static void createCars(Car[] cars)

// Displays owner, model, MPG, gallons, and mileage for each car
public static void printCars(Car[] cars)

// Drives cars in 25-mile increments until all run out of gas and prints the out-of-gas order
public static void simulation(Car[] cars)

// Returns true if every car's fuelLevel is "Empty"; otherwise false
public static boolean areAllCarsOutOfGas(Car[] cars)

// Writes starting car details to Assignment11.txt
public static void writeCarDetailsToFile(Car[] cars) throws IOException
```

---

## File Output Setup (`Assignment11.txt`)

- Import `java.io.File`, `java.io.IOException`, and `java.io.PrintWriter`.
- Declare `throws IOException` on `main()` and `writeCarDetailsToFile()`.
- Open `new File("Assignment11.txt")` with `PrintWriter`, write each car's owner, model, MPG, and gallons, close the `PrintWriter`, and print the file's absolute path.

---

## Class Specifications

### `Car` Class
- **Private Data Fields:**
  - `owner` (`String`), `model` (`String`), `mpg` (`double`)
  - `fuelLevel` (`String` — initialized to `"Has Gas"`, updated to `"Empty"`)
  - `odometer` (`Odometer` — HAS-A relationship)
  - `fuelGauge` (`FuelGauge` — HAS-A relationship)
- **Constructor:** `public Car(String owner, String model, double mpg, double gallons, double mileage)`
  - Initializes `owner`, `model`, `mpg`, sets `fuelLevel = "Has Gas"`, and instantiates `new Odometer(mileage)` and `new FuelGauge(gallons)`.
- **Getters:** `getOwner()`, `getModel()`, `getMpg()`, `getFuelLevel()`, `getOdometer()`, `getFuelGauge()`.
- **Setter:** `setFuelLevel(String fuelLevel)` only.

### `FuelGauge` Class
- **Private Data Fields:** `gallons` (`double`)
- **Constructor:** `public FuelGauge(double gallons)`
- **Getter:** `getGallons()` (no setter)
- **Method:** `public void updateGallons(double gallonsUsed)`
  - Decreases `gallons` by `gallonsUsed` only if `gallons >= gallonsUsed`; otherwise sets `gallons` to `0` so fuel never goes negative.

### `Odometer` Class
- **Private Data Fields:** `mileage` (`double`)
- **Constructor:** `public Odometer(double mileage)`
- **Getter:** `getMileage()` (no setter)
- **Method:** `public void updateMiles(double milesTraveled)` — adds `milesTraveled` to `mileage`.

---

## Implementation Guidelines

### Simulation Logic
- Repeat a `while` loop until `areAllCarsOutOfGas(cars)` returns `true`.
- On each pass (representing 25 miles of driving), check each car whose `fuelLevel` is `"Has Gas"`:
  - Compute `gallonsNeededForIteration = 25.0 / car.getMpg()`.
  - If `fuelGauge.getGallons() >= gallonsNeededForIteration`, call `updateGallons(gallonsNeededForIteration)` and `odometer.updateMiles(25.0)`.
  - Otherwise, store the car in `carsOutOfGas[outOfGasIndex]`, increment `outOfGasIndex`, and call `car.setFuelLevel("Empty")`.
- Cars remain in the original `cars` array after running out of gas so both `cars` and `carsOutOfGas` reference the same `Car` objects.

### Class & File Organization
- All instance variables in `Car`, `FuelGauge`, and `Odometer` must be `private`.
- Place `CarFuelSimulation` first, followed by non-public `class Car`, `class FuelGauge`, and `class Odometer` in the same `.java` file.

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

## Development Approach

1. Build `Car`, `FuelGauge`, and `Odometer` classes with private fields, constructors, getters, and update methods first.
2. Implement `createCars()`, `printCars()`, and `writeCarDetailsToFile()`, and verify `Assignment11.txt` is written correctly.
3. Implement `areAllCarsOutOfGas()` and `simulation()`, then verify the out-of-gas order and final mileage/fuel values.

---

## Skills Demonstrated

- Coordinating four classes with multi-level object composition.
- Delegating state updates through nested object getters.
- Writing structured output to a text file with `PrintWriter` and `throws IOException`.
- Guarding against invalid state (`gallons < 0`) in helper classes.
