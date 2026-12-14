# Assignment 10 – Tree & Forest Objects (HAS-A Relationship)

## Overview

This project provides practice working with an array of objects in `main()` and comparing that with encapsulating an array inside a class as a `private` instance variable (a **HAS-A** relationship). The program creates seven `Tree` objects, analyzes them directly in an array, and then stores them inside a `Forest` object to perform the same operations through public methods.

### Key Concepts
- Arrays of custom objects (`Tree[]`)
- Object composition (**HAS-A** relationship: `Forest` contains `Tree[]`)
- Encapsulation with `private` instance variables and public getters
- Managing partially filled object arrays with a counter (`currentNumTrees`)
- Allocating array memory in a constructor (`trees = new Tree[maxNumTrees]`)
- Returning object references (`Tree`) and handling empty collections (`null`)

---

## Objectives

1. **Part 1 – Array in `main()`:** Create a `Tree[]` array of seven `Tree` objects, display every tree's type and height, and find and display the tallest tree.
2. **Part 2 – `Forest` Object:** Create a `Forest` object with capacity for 200 trees, add all seven `Tree` objects using `addTree()`, display them using `displayTrees()`, and find the tallest tree using `findTallestTree()`.

---

## Tree Data

| Tree # | Type | Height (feet) |
|---:|---|---:|
| 1 | Giant Sequoia | 275 |
| 2 | Fremont Cottonwood | 68 |
| 3 | Sitka Spruce | 330 |
| 4 | Coast Douglas Fir | 297 |
| 5 | Costal Redwood | 379 |
| 6 | Southern Magnolia | 87 |
| 7 | White Oak | 144 |

---

## Program Tasks

### Part 1 – Accessing Trees from an Array in `main()`
- Create a `Tree[]` array of length `7` and populate it with the seven `Tree` objects.
- After all `Tree` objects are added, use a regular indexed `for` loop to retrieve and display each tree's `type` and `height`.
- Use a regular indexed `for` loop to determine the tallest tree in the array and display its `type` and `height`.

### Part 2 – Accessing Trees Inside a `Forest` Object
- Instantiate one `Forest` object (`"Redwood National Forest"`, max capacity `200`).
- Because `trees` is `private` inside `Forest`, `main()` cannot access the array directly and must interact exclusively through `Forest`'s public methods:
  - Loop through the Part 1 array and pass each `Tree` to `forest.addTree(...)`.
  - Call `forest.displayTrees()` to print all trees currently in the forest.
  - Call `forest.findTallestTree()`, store the returned `Tree` object in a variable in `main()`, and display the forest name along with the tallest tree's type and height.

---

## Class Specifications

### `Tree` Class
Represents a single tree.

- **Private Data Fields:**
  - `type` (`String`)
  - `height` (`int`)
- **Constructor:** `public Tree(String type, int height)` — initializes `type` and `height`.
- **Getters:** `public String getType()`, `public int getHeight()`.
- **Setters:** None.

### `Forest` Class
Represents a forest that holds up to `maxNumTrees` `Tree` objects.

- **Private Data Fields:**
  - `name` (`String`) — name of the forest
  - `trees` (`Tree[]`) — declared as an instance variable; memory is allocated in the constructor
  - `currentNumTrees` (`int`) — tracks how many `Tree` objects are currently stored (starts at `0`)
- **Constructor:** `public Forest(String name, int maxNumTrees)`
  - Sets `this.name = name`, allocates `trees = new Tree[maxNumTrees]` (initially `null` elements), and sets `currentNumTrees = 0`.
- **Public Methods:**
  - `public String getName()` — returns the forest's name.
  - `public void addTree(Tree treeToAdd)` — if `currentNumTrees < trees.length`, stores `treeToAdd` at `trees[currentNumTrees]` and increments `currentNumTrees`.
  - `public Tree findTallestTree()` — returns `null` if `currentNumTrees == 0`; otherwise finds and returns the tallest `Tree` object without printing inside the method.
  - `public void displayTrees()` — iterates up to `currentNumTrees` and displays each tree's type and height.

---

## Implementation Guidelines

- **Loops & Arrays:** Use regular indexed `for` loops only (no enhanced `for-each` loops) and standard Java arrays (no `ArrayList`).
- **Encapsulation:** All instance variables in `Tree` and `Forest` must be `private`.
- **Partially Filled Array Safety:** Iterate only through `currentNumTrees` (not `trees.length`) inside `Forest` so unused `null` slots are never dereferenced.
- **Single-File Class Layout:** Place `ForestTrees` (containing `main()`), followed by non-public `class Tree` and `class Forest` in the same `.java` file.
- **No User Input:** Hardcode the seven `Tree` objects directly as specified in the table.

---

## Example Output

```text
********************************************
Trees In Array
********************************************
--------------------------------------------
Tree                           Height
--------------------------------------------
Giant Sequoia                  275
Fremont Cottonwood             68
Sitka Spruce                   330
Coast Douglas Fir              297
Costal Redwood                 379
Southern Magnolia              87
White Oak                      144
--------------------------------------------
Tallest tree in the array of trees
--------------------------------------------
Tree: Costal Redwood
Height: 379 feet

********************************************
Trees In Forest Object
********************************************
--------------------------------------------
Tree                           Height
--------------------------------------------
Giant Sequoia                  275
Fremont Cottonwood             68
Sitka Spruce                   330
Coast Douglas Fir              297
Costal Redwood                 379
Southern Magnolia              87
White Oak                      144
--------------------------------------------
Tallest tree in forest
--------------------------------------------
Forest: Redwood National Forest
Tree: Costal Redwood
Height: 379 feet
```

---

## Development Approach

1. Create skeleton definitions for `Tree` and `Forest` (fields, constructors, and method stubs) before writing `main()`.
2. Implement `Tree` getters and `Forest` methods (`addTree()`, `displayTrees()`, `findTallestTree()`).
3. Implement Part 1 and Part 2 in `main()` and verify both outputs match.

---

## Skills Demonstrated

- Designing multi-class Java programs (`ForestTrees`, `Tree`, `Forest`).
- Implementing HAS-A object composition with encapsulated arrays.
- Managing partially filled arrays using an element counter (`currentNumTrees`).
- Returning object references (`Tree`) and guarding against `null` safely.
