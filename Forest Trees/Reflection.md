# Reflection – Forest & Tree Objects in Java

## Project Overview

This project was Assignment 10 of CS1150. It explores the difference between working with an array of objects directly inside `main()` and encapsulating that same array inside a class as a `private` field (a **HAS-A** relationship).

In Part 1, `main()` builds a `Tree[]` array of seven trees, prints their names and heights, and finds the tallest tree (`Costal Redwood` at 379 feet). In Part 2, those same `Tree` objects are added into a `Forest` object (`Redwood National Forest`, capacity 200) whose public methods (`addTree()`, `displayTrees()`, and `findTallestTree()`) manage the internal `Tree[]` array.

The main goal was to practice object-oriented encapsulation, partially filled arrays, and returning object references (or `null`) from methods.

---

## What I Learned

Before starting this project, I had created a simple `Dog` class and stored objects in an array in Assignment 8. I had not yet built a container class that holds its own private array and tracks how many slots are filled.

Throughout this project, I learned:

- **HAS-A relationships:** How a `Forest` object can own a `private Tree[] trees` array and keep all array operations inside its own methods.
- **Partially filled arrays:** How `currentNumTrees` tracks the actual number of trees added so `displayTrees()` and `findTallestTree()` do not iterate into `null` slots in a 200-element array.
- **Capacity checking:** How `addTree()` checks `currentNumTrees < trees.length` before inserting, preventing an `ArrayIndexOutOfBoundsException` when the forest is full.
- **Returning `null` safely:** How `findTallestTree()` returns `null` when `currentNumTrees == 0` instead of returning a dummy `0` value, and how `main()` checks `tallestForestTree != null` before calling getters.
- **Getters and encapsulation:** How `Tree` protects its `type` and `height` fields as `private`, exposing them only through `getType()` and `getHeight()`.

One of my biggest takeaways was understanding why `currentNumTrees` is necessary: `trees.length` is 200, but only 7 slots hold `Tree` objects, so looping up to `trees.length` would cause a `NullPointerException`.

---

## Code Demonstrations

This section contains screenshots demonstrating important parts of the program.

### 1. Working with `Tree[]` in `main()`

**Method:** `main(String[] args)`

Part 1 creates the `Tree[]` array of seven trees, prints the formatted table, and loops to find `tallestTree`.

![Tree Array in main](images/ft_array_main.png)

### 2. The `Tree` Class

**Class:** `Tree`

The `Tree` class stores `type` and `height` as `private` fields, initializes them in the constructor, and provides `getType()` and `getHeight()`.

![Tree Class](images/ft_tree_class.png)

### 3. The `Forest` Class

**Class:** `Forest`

`Forest` encapsulates a `Tree[]` array of size `maxNumTrees` along with `currentNumTrees`, providing `addTree()`, `findTallestTree()`, and `displayTrees()`.

![Forest Class](images/ft_forest_class.png)

### 4. Sample Output

**Method:** `main(String[] args)`

Full console output comparing Part 1 (`Trees In Array`) and Part 2 (`Trees In Forest Object`), both identifying `Costal Redwood` at `379 feet`.

![Forest Trees Console Output](images/ft_output.png)

---

## Challenges

The hardest part was keeping the `Forest` array private while still letting `main()` add trees, display them, and find the tallest one. Moving from direct `trees[i]` access in `main()` to calling `forest.addTree()`, `forest.displayTrees()`, and `forest.findTallestTree()` required thinking through what each method should accept and return.

Using `null` as a return value when a forest is empty also took care, since calling `.getType()` on a `null` reference in `main()` would crash without an explicit `!= null` check.

Working through these challenges helped me see how encapsulation keeps internal data safe while giving `main()` a clean interface.

---

## What Went Well

Both Part 1 and Part 2 produce identical, neatly aligned output tables and identify `Costal Redwood` (379 feet) as the tallest tree.

`Forest.addTree()` guards against exceeding `maxNumTrees`, and `Forest.findTallestTree()` cleanly handles an empty forest by returning `null`, which `main()` checks before printing.

---

## What I Would Improve

In `Forest.findTallestTree()`, the method checks `currentNumTrees == 0` properly, and in `trees[4]` there is a minor spelling typo (`"Costal Redwood"` instead of `"Coastal Redwood"`). I would also consider adding a `removeTree()` or `getCurrentNumTrees()` method to make the `Forest` class even more flexible.

---

## Final Thoughts

This project showed me why encapsulating an array inside a class is cleaner and safer than managing raw arrays in `main()`.

The biggest thing I learned was how to manage partially filled object arrays with a counter and handle empty cases cleanly using `null`.

Overall, this project prepared me well for multi-object composition in Assignment 11.
