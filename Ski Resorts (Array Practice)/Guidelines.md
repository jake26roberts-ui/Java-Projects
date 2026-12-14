# Assignment 8 – Ski Resorts Snowfall & Dog Objects

## Overview

This project introduces Java parallel arrays and basic object-oriented programming by creating and manipulating arrays of ski resort snowfall data alongside an array of `Dog` objects.

### Key Concepts
- Parallel Java arrays (`String[]` and `double[]`)
- Designing reusable methods and passing arrays as arguments
- Computing totals, averages, maximums, and filtering above-average values
- Defining a custom `Dog` class with private fields, constructor, getters, and setters
- Storing and iterating through an array of objects (`Dog[]`)

---

## Objectives

The program performs two main parts:

1. Store ski resort names and yearly snowfall amounts in parallel arrays, display the table, and compute total snowfall, average snowfall, the resort with the most snow, and all resorts above the average.
2. Create a `Dog` class, populate a `Dog[]` array with five `Dog` objects, and call a method to make each dog bark.

---

## Ski Resort Data

The program uses the following seven ski resorts and yearly snowfall amounts (in inches):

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

## Required Methods & Class Structure

### Resort Snowfall Methods (`SkiResorts`)

```java
public static void displaySnowfallAmounts(String[] resorts, double[] snowAmounts)
public static double computeTotalSnowfall(double[] snowAmounts)
public static double computeAverageSnowfall(double[] snowAmounts)
public static int findResortWithMostSnowfall(double[] snowAmounts)
public static void displayResortsWithAboveAverageSnowfall(String[] resorts, double[] snowAmounts, double average)
public static void makeDogsBark(Dog[] dogArray)
```

### `Dog` Class

- **Private fields:** `name` (`String`), `bark` (`String`)
- **Constructor:** `public Dog(String name, String bark)`
- **Getters & Setters:** `getName()`, `setName(String name)`, `getBark()`, `setBark(String bark)`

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

## Skills Demonstrated

- Working with parallel arrays using matching indices.
- Returning computed values and array indices from helper methods.
- Reusing `computeTotalSnowfall()` inside `computeAverageSnowfall()`.
- Creating a custom class with encapsulated fields and getter/setter methods.
- Storing object references in an array and calling instance methods in a loop.
