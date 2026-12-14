# Assignment 8 – Ski Resorts Snowfall & Dog Objects

## Overview

This project introduces Java methods, parallel arrays, and basic object-oriented programming. The first part stores ski resort names and yearly snowfall amounts in parallel arrays and performs several array operations across modular methods. The second part introduces defining a custom `Dog` class, instantiating objects, and storing them in an array.

### Key Concepts
- Parallel Java arrays (`String[]` and `double[]`)
- Designing methods with parameters and return values
- Calling helper methods from other methods (`computeAverageSnowfall()` calling `computeTotalSnowfall()`)
- Returning array indices and looking up parallel array values in `main()`
- Creating a custom class (`Dog`) with `private` fields, a constructor, getters, and setters
- Storing and accessing object references in an array (`Dog[]`)

---

## Objectives

The program completes two main parts:

1. Create parallel arrays for seven ski resorts and their yearly snowfall amounts, display them in a formatted table, and compute the total snowfall, average snowfall, resort with the most snowfall, and resorts with above-average snowfall.
2. Define a `Dog` class, instantiate five `Dog` objects into a `Dog[]` array, and call a method that makes each dog bark.

---

## Ski Resort Data

The program uses the following seven ski resorts and yearly snowfall amounts (using initialization lists without user input):

| Ski Resort | Yearly Snowfall (inches) |
|---|---:|
| Vail | 189.2 |
| Steamboat | 154.4 |
| Wolf Creek | 430.2 |
| Keystone | 159.9 |
| Breckenridge | 184.6 |
| Telluride | 167.7 |
| Purgatory | 260.2 |

---

## Program Tasks

### Part 1 – Parallel Arrays & Snowfall Analysis

1. Initialize two parallel arrays using initialization lists:
   - `String[] resorts = {"Vail", "Steamboat", "Wolf Creek", "Keystone", "Breckenridge", "Telluride", "Purgatory"};`
   - `double[] snowAmounts` with each matching snowfall amount at the same index.
2. Display each resort and its yearly snowfall in a formatted table using `displaySnowfallAmounts()`.
3. Compute the total snowfall by calling `computeTotalSnowfall()`, storing the returned value in a variable, and displaying it from `main()`.
4. Compute the average snowfall by calling `computeAverageSnowfall()`, storing the returned value in a variable, and displaying it from `main()`.
5. Find the resort with the most snowfall by calling `findResortWithMostSnowfall()`, storing the returned index in a variable, and displaying the resort name and snowfall amount from `main()`.
6. Display all resorts with snowfall above the average by calling `displayResortsWithAboveAverageSnowfall()`.

### Part 2 – `Dog` Objects & `Dog[]` Array

1. Define a non-public `Dog` class after the closing brace of the main class in the same `.java` file.
2. Create a `Dog[]` array of size `5`.
3. Instantiate five `Dog` objects with their names and barking sounds and store them in `dogArray[0]` through `dogArray[4]`.
4. Call `makeDogsBark(dogArray)` to iterate through the array and display each dog's name and bark using `getName()` and `getBark()`.

---

## Required Methods

```java
// Displays the name and yearly snowfall amount for each ski resort in a table
public static void displaySnowfallAmounts(String[] resorts, double[] snowAmounts)

// Calculates and returns the total snowfall across all ski resorts
public static double computeTotalSnowfall(double[] snowAmounts)

// Calculates and returns the average snowfall across all ski resorts
// Must call computeTotalSnowfall() to compute the total
public static double computeAverageSnowfall(double[] snowAmounts)

// Finds the ski resort with the most snowfall and returns its array index
public static int findResortWithMostSnowfall(double[] snowAmounts)

// Identifies and displays each resort whose snowfall is above the average
public static void displayResortsWithAboveAverageSnowfall(String[] resorts, double[] snowAmounts, double average)

// Makes each dog in the array bark by calling its getter methods
public static void makeDogsBark(Dog[] dogArray)
```

---

## `Dog` Class Specification

- **Private Fields:** `name` (`String`), `bark` (`String`)
- **Constructor:** `public Dog(String name, String bark)`
- **Getters & Setters:**
  - `public String getName()` / `public void setName(String name)`
  - `public String getBark()` / `public void setBark(String bark)`

---

## Implementation Guidelines

### Arrays & Iteration
- Use standard fixed-size Java arrays (`String[]`, `double[]`, `Dog[]`), not `ArrayList`.
- Do not hardcode the array size inside helper methods—use `.length` so the methods work for arrays of any length.
- Do not prompt the user for input; initialize the resort and snowfall arrays directly with the provided data.

### Method Design Rules
- Keep computation methods (`computeTotalSnowfall()`, `computeAverageSnowfall()`, `findResortWithMostSnowfall()`) focused on returning a value without printing results directly.
- Store returned values from methods in variables inside `main()` rather than nesting a method call directly inside `System.out.println(...)` or `printf(...)`.
- `computeAverageSnowfall()` must call `computeTotalSnowfall()` instead of repeating the summation loop.
- Place `makeDogsBark()` inside the main class alongside the other static methods, and place `class Dog` after the closing brace of the main class.

---

## Example Output

```text
-----------------------------------------------
Resort               Yearly Snowfall
-----------------------------------------------
Vail                 189.20
Steamboat            154.40
Wolf Creek           430.20
Keystone             159.90
Breckenridge         184.60
Telluride            167.70
Purgatory            260.20

Total snowfall for all resorts is 1546.20
Average snowfall for all resorts is 220.89

Ski resort with most snow is Wolf Creek with 430.2 inches per year

Resorts with above-average snowfall:
Wolf Creek gets 430.2 inches, which is above average.
Purgatory gets 260.2 inches, which is above average.

Making the dogs bark!
-----------------------------------------------
Rover barks like this: woof woof
Max barks like this: arf arf arf
Tiny barks like this: yap yap yap
Trooper barks like this: ruff ruff ruff
Magoo barks like this: bow wow bow wow
```

---

## Development Approach

1. Implement and test each static array method individually.
2. Build `main()` around the resort arrays and verify the snowfall calculations.
3. Add the `Dog` class, instantiate the five `Dog` objects into `dogArray`, and implement `makeDogsBark()`.

---

## Skills Demonstrated

- Coordinating parallel arrays using shared indices.
- Returning values and indices from modular helper methods.
- Reusing one method (`computeTotalSnowfall()`) inside another (`computeAverageSnowfall()`).
- Encapsulating fields with constructors, getters, and setters in a custom class.
- Accessing object methods through array element references (`dogArray[i].getBark()`).
