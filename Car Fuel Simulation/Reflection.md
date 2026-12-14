# Reflection – Car Fuel Simulation in Java

## Project Overview

This project was Assignment 11 of CS1150. It is a console and file-output simulation that models five cars (`Donkey`, `Fiona`, `Shrek`, `Farquad`, and `Dragon`) driving in 25-mile steps until every car no longer has enough fuel for another 25-mile trip.

The program uses four classes: `CarFuelSimulation` (driver and helper methods), `Car`, `FuelGauge`, and `Odometer`. Before starting the simulation, it prints the initial table of cars and writes their starting details to `Assignment11.txt` using `PrintWriter`. During the simulation, it records the order in which each car runs out of gas (`Shrek`, `Donkey`, `Farquad`, `Fiona`, `Dragon`) and prints the final odometer and remaining fuel values.

The main goal was to practice multi-object composition (a `Car` containing both a `FuelGauge` and an `Odometer`), file I/O with `PrintWriter`, and managing state across a multi-class program.

---

## What I Learned

Before starting this project, I knew how to create an array of objects and encapsulate one array inside a class. I had not yet built an object that owns two different helper objects or written program output to a text file in Java.

Throughout this project, I learned:

- **Multi-object composition:** How a `Car` constructor creates its own `new Odometer(mileage)` and `new FuelGauge(gallons)` instances and exposes them via `getOdometer()` and `getFuelGauge()`.
- **Chaining method calls across objects:** How `simulation()` updates fuel and mileage using `car.getFuelGauge().updateGallons(...)` and `car.getOdometer().updateMiles(25.0)`.
- **File creation with `PrintWriter`:** How to create a `File` reference (`Assignment11.txt`), open a `PrintWriter`, write lines with `println()`, and close the stream with `resultsFile.close()`.
- **Checked exceptions (`throws IOException`):** What `throws IOException` means on `main()` and `writeCarDetailsToFile()` when working with file I/O.
- **Tracking simulation order:** How a second array (`carsOutOfGas`) and index (`outOfGasIndex`) preserve the exact order in which each car empties.

One of my biggest takeaways was how clean complex simulations become when each piece of state (`FuelGauge`, `Odometer`, `Car`) has its own focused class and methods.

---

## Code Demonstrations

This section contains screenshots demonstrating important parts of the program.

### 1. Driving Simulation Loop

**Methods:** `simulation(Car[] cars)` and `areAllCarsOutOfGas(Car[] cars)`

The `while (!allCarsAreEmpty)` loop checks each car with `"Has Gas"`, calculates `25.0 / car.getMpg()`, updates its fuel and odometer if enough gas remains, or marks it `"Empty"` and records it in `carsOutOfGas`.

![Driving Simulation Loop](images/car_simulation.png)

### 2. Writing Starting Car Details to a File

**Method:** `writeCarDetailsToFile(Car[] cars)`

Creates `Assignment11.txt` using `File` and `PrintWriter`, writes each car's owner, model, MPG, and starting gallons, and closes the file.

![Writing Assignment11.txt](images/car_file_io.png)

### 3. The `Car`, `FuelGauge`, and `Odometer` Classes

**Classes:** `Car`, `FuelGauge`, `Odometer`

`Car` holds private fields for owner, model, MPG, fuel level, `Odometer`, and `FuelGauge`, while `FuelGauge` and `Odometer` manage fuel consumption and mileage increments.

![Car FuelGauge and Odometer Classes](images/car_classes.png)

### 4. Sample Output

**Method:** `main(String[] args)`

Console output showing the initial car table, the exact out-of-gas order (`Shrek`, `Donkey`, `Farquad`, `Fiona`, `Dragon`), and the final mileage and remaining gallons.

![Car Simulation Console Output](images/car_output.png)

---

## Challenges

The biggest challenge was coordinating updates across four classes without losing track of which object owned which piece of data. Updating `FuelGauge` and `Odometer` inside `Car` required retrieving those objects first with `getFuelGauge()` and `getOdometer()` and calling their update methods.

Working with `PrintWriter` and `throws IOException` for the first time also took care, especially remembering to close `resultsFile` so all buffered data is flushed to `Assignment11.txt`.

Working through these challenges helped me get comfortable designing multi-class programs and debugging state across loops.

---

## What Went Well

All four classes work together cleanly, and the simulation accurately computes fuel usage (`25.0 / mpg`) for every 25-mile leg, stops each car once remaining gallons fall below the fuel needed for a full 25-mile increment, and prints the out-of-gas order (`Shrek`, `Donkey`, `Farquad`, `Fiona`, `Dragon`).

The file writer successfully generates `Assignment11.txt` with all five cars' initial records.

---

## What I Would Improve

In `printCars()`, the header `printf` includes `\n` inside `"Owner"` and `"Mileage\n"`, which shifts the header line slightly compared to the data rows. Removing those extra `\n` characters would align the column titles directly above the columns.

I would also consider letting a car drive its partial remaining distance when `fg.getGallons() < gallonsNeededForIteration` (instead of stopping with ~0.4–1.4 gallons left in the tank) if the simulation required draining the tank completely to `0.00`.

---

## Final Thoughts

This project showed me how object composition and file I/O fit together in a realistic multi-class Java program.

The biggest thing I learned was how to structure nested objects (`Car` -> `FuelGauge` & `Odometer`), persist data to a text file with `PrintWriter`, and keep larger codebases organized.

Overall, this assignment prepared me well for inheritance and polymorphism in Assignment 12.
