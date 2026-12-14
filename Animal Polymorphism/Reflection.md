# Reflection – Animal Inheritance & Polymorphism in Java

## Project Overview

This project was Assignment 12 of CS1150. It demonstrates object-oriented inheritance and polymorphism by reading seven animal records from `Animals.txt`, storing `Bear`, `Elephant`, `Monkey`, and `Sloth` instances inside a single polymorphic `Animal[]` array, and invoking their methods in a loop.

Each subclass extends `Animal` and overrides `toString()` plus a different subset of `eat()`, `sleep()`, and `swim()`. When `main()` loops through the array, Java dynamically calls either the subclass's overridden method or falls back to `Animal`'s default implementation when not overridden.

The main goal was to practice inheritance (`extends`, `super`), method overriding (`@Override`), polymorphism with `instanceof`, and parsing mixed single-token and multi-word fields from a text file.

---

## What I Learned

Before starting this project, I had practiced encapsulation and object composition (`Car` owning `FuelGauge` and `Odometer`), as well as basic file I/O. I had not yet used inheritance hierarchies, `@Override`, or runtime polymorphism in an array.

Throughout this project, I learned:

- **Inheritance with `extends` and `super`:** How `Bear`, `Elephant`, `Monkey`, and `Sloth` share all private fields (`name`, `food`, `weight`, `sleep`, `location`) and getters from `Animal` by calling `super(...)` in their constructors instead of duplicating fields.
- **Method overriding and `@Override`:** How overriding `eat()`, `sleep()`, `swim()`, and `toString()` customizes subclass behavior while `@Override` lets the compiler catch typos in method names.
- **Polymorphism in an array:** How an `Animal[]` array can hold any subclass of `Animal`, and how `animals[i].eat()` automatically dispatches to the subclass version (or `Animal`'s default, as with `Sloth`).
- **Checking runtime types with `instanceof`:** How `if (animals[i] instanceof Bear)` identifies the exact subclass stored at each array index.
- **Parsing mixed file data with `Scanner`:** Why reading `location` with `next()` breaks on multi-word locations like `"Urban Jungle"`, and why `inputFile.nextLine().trim()` captures the rest of the line cleanly after `nextInt()`.

One of my biggest takeaways was seeing polymorphism in action: calling the exact same `eat()`, `sleep()`, and `swim()` methods in one loop produces tailored behavior for each subclass without writing separate loops per animal type.

---

## Code Demonstrations

This section contains screenshots demonstrating important parts of the program.

### 1. Reading `Animals.txt` into `Animal[]`

**Method:** `main(String[] args)`

Reads the animal count, parses each animal's fields using `next()`, `nextInt()`, and `nextLine().trim()`, and instantiates the corresponding subclass into `animals[i]`.

![Reading Animals.txt](images/ap_file_read.png)

### 2. `instanceof` Checks & Polymorphic Loop

**Method:** `main(String[] args)`

Checks each element's runtime subclass with `instanceof`, then prints `toString()` and invokes `eat()`, `sleep()`, and `swim()` polymorphically.

![Polymorphic Loop and instanceof](images/ap_polymorphism_loop.png)

### 3. Animal Subclasses & `@Override`

**Classes:** `Bear`, `Elephant`, `Monkey`, `Sloth`

Each subclass extends `Animal` and overrides its specific combination of `eat()`, `sleep()`, `swim()`, and `toString()`.

![Animal Subclasses](images/ap_subclasses.png)

### 4. Sample Output

**Method:** `main(String[] args)`

Console output excerpt showing `Sloth` inheriting all three default behaviors, `Bear` overriding all three, `Monkey` overriding `eat()` and `swim()`, and `Elephant` overriding `sleep()`.

![Animal Polymorphism Output](images/ap_output.png)

---

## Challenges

The first challenge was parsing `Animals.txt` accurately. Because the habitat location at the end of each line contains spaces (such as `Urban Jungle` or `Lost Forest`), using `next()` only read the first word and threw off the next loop iteration. Switching to `inputFile.nextLine().trim()` for `location` solved that cleanly.

Understanding how inheritance shares private fields through `super(...)` and getters (such as `getFood()` and `getSleep()` inside subclasses) also took practice at first.

Working through these challenges helped solidify how superclasses, subclasses, and `Scanner` file parsing work together.

---

## What Went Well

All seven animals from `Animals.txt` load cleanly into `Animal[]`, `instanceof` identifies every subclass accurately, and the polymorphic calls clearly show the difference between overridden methods (`Bear`, `Monkey`, `Elephant`) and inherited `Animal` defaults (`Sloth`).

Using `@Override` on every overridden method also keeps the subclass definitions safe and readable.

---

## What I Would Improve

In `main()`, the `Elephant` branch prints `"Animal[" + i + "] is a Elephant"`, which could be adjusted to `"is an Elephant"` for grammar. Additionally, `Animal` itself could implement a default `toString()` method (or be marked `abstract` if generic `Animal` objects should never be instantiated directly).

I would also consider handling unrecognized animal types in the file-reading `if`/`else if` chain with an `else` warning message so an unexpected entry cannot leave a `null` element in `animals[]`.

---

## Final Thoughts

This project brought together file I/O, arrays, encapsulation, inheritance, and polymorphism in a single cohesive program.

The biggest thing I learned was how inheritance eliminates duplicate code while polymorphism lets one loop drive distinct behaviors across multiple subclasses.

Overall, this assignment was a strong capstone for CS1150 object-oriented programming in Java.
