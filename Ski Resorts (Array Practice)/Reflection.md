# Reflection – Ski Resorts & Dog Objects in Java

## Project Overview

This project was Assignment 8 of CS1150. It is a console program that practices working with parallel arrays and introduces creating custom classes and object arrays. The first half stores seven Colorado ski resorts and their yearly snowfall totals in two parallel arrays, displays them in a table, and computes the total, average, highest snowfall resort, and resorts above the average.

The second half defines a `Dog` class with private `name` and `bark` fields, creates five `Dog` objects inside a `Dog[]` array, and passes that array to `makeDogsBark()` so each dog prints its bark.

The main goal was to practice organizing array operations into separate methods and bridging from primitive arrays into arrays of custom objects.

---

## What I Learned

Before starting this project, I knew how to write methods that return values, use `for` loops, and format console output with `printf`. I wanted to strengthen my understanding of passing arrays to methods, finding maximum values by index, and building my first custom class with object arrays.

Throughout this project, I learned:

- **Parallel arrays:** How `resorts[i]` and `snowAmounts[i]` stay synchronized by sharing the same index across every method.
- **Reusing helper methods:** How `computeAverageSnowfall()` calls `computeTotalSnowfall(snowAmounts)` instead of duplicating the summation loop, while guarding against an empty array (`length == 0`).
- **Returning an index instead of a value:** How `findResortWithMostSnowfall()` returns the index `i` of the highest snowfall so `main()` can look up both `resorts[index]` and `snowAmounts[index]`.
- **Creating a custom class:** How to write the `Dog` class with `private` instance variables, a constructor using `this`, and getter/setter methods (`getName()`, `setName()`, `getBark()`, `setBark()`).
- **Arrays of objects:** How `new Dog[5]` allocates space for five references, and how each slot is assigned a `new Dog(...)` object before passing `dogArray` to `makeDogsBark()`.

One of my biggest takeaways was seeing how returning an array index lets one search method give `main()` access to every parallel array at that position.

---

## Code Demonstrations

This section contains screenshots demonstrating important parts of the program.

### 1. Parallel Arrays & Snowfall Calculations

**Method:** `main(String[] args)`

This section initializes the `resorts` and `snowAmounts` parallel arrays and passes them to the display, total, average, maximum, and above-average helper methods.

![Parallel Arrays and Snowfall Calculations](images/ski_arrays_methods.png)

### 2. Finding Maximum & Above-Average Snowfall

**Methods:** `findResortWithMostSnowfall()` and `displayResortsWithAboveAverageSnowfall()`

`findResortWithMostSnowfall()` tracks the index of the largest value (returning `-1` if empty), while `displayResortsWithAboveAverageSnowfall()` prints every resort whose snowfall exceeds the computed average.

![Finding Maximum and Above-Average Snowfall](images/ski_max_above_avg.png)

### 3. The `Dog` Class & `makeDogsBark()`

**Class & Method:** `Dog` and `makeDogsBark(Dog[] dogArray)`

The `Dog` class encapsulates `name` and `bark` with a constructor and getters/setters, and `makeDogsBark()` iterates through `dogArray` calling `getName()` and `getBark()`.

![Dog Class and makeDogsBark](images/ski_dog_class.png)

### 4. Sample Output

**Method:** `main(String[] args)`

Full console run showing the snowfall table, summary statistics (`1546.20` total, `220.89` average, `Wolf Creek` max, `Wolf Creek` and `Purgatory` above average), and all five dogs barking.

![Ski Resorts Console Output](images/ski_output.png)

---

## Challenges

The main challenge was keeping array indexing and method boundaries clear across multiple methods. Returning the index from `findResortWithMostSnowfall()` instead of only the maximum snowfall value required tracking `index` during the loop and checking for `-1` in `main()`.

Another new step was writing a second class (`Dog`) in the same file, ensuring its fields were `private` and accessed properly from `makeDogsBark()` using `getName()` and `getBark()`.

Working through these challenges helped me connect how methods, parallel arrays, and objects interact.

---

## What Went Well

The program cleanly separates each snowfall calculation into its own single-purpose method. `computeTotalSnowfall()` is reused by `computeAverageSnowfall()`, and the output matches all expected resort totals, averages, and above-average resorts (`Wolf Creek` and `Purgatory`).

The `Dog` class and `Dog[]` array also worked cleanly on the first run, demonstrating encapsulation through getters and setters.

---

## What I Would Improve

In `main()`, the two `printf` lines for total and average snowfall pass `" inches"` as an extra argument that is not referenced by a `%s` format specifier in the format string, so `" inches"` does not appear at the end of those two lines. Adding `%s` to the format string would display the units cleanly.

I would also consider adding a `toString()` method to `Dog` or letting the user enter custom resort data from a file or `Scanner`.

---

## Final Thoughts

This project bridged the gap between working with primitive arrays and building object-oriented programs in Java.

The biggest thing I learned was how to write a class with private fields, instantiate multiple objects into an array, and pass both primitive and object arrays cleanly into helper methods.

Overall, this assignment gave me a strong foundation for the object-oriented assignments that followed in CS1150.
