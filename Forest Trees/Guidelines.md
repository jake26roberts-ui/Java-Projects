# Assignment 10 – Tree & Forest Objects (HAS-A Relationship)

## Overview

This project practices working with an array of objects directly in `main()` and comparing that with encapsulating an array inside a container class (`Forest` HAS-A `Tree[]`).

### Key Concepts
- Arrays of custom objects (`Tree[]`)
- Encapsulation and `private` instance variables
- Object composition ("HAS-A" relationship: `Forest` contains `Tree[]`)
- Handling capacity limits and returning `null` for empty collections
- Regular indexed `for` loops with partially filled arrays (`currentNumTrees`)

---

## Objectives

The program completes two main tasks:

1. **Task 1 (Array in `main`):** Create an array of seven `Tree` objects in `main()`, display all trees and heights, and find and print the tallest tree.
2. **Task 2 (`Forest` Object):** Create a `Forest` object (`"Redwood National Forest"`, capacity `200`), add the seven `Tree` objects using `addTree()`, display the trees using `displayTrees()`, and find the tallest tree using `findTallestTree()`.

---

## Tree Data

| Tree Type | Height (feet) |
|---|---:|
| Giant Sequoia | 275 |
| Fremont Cottonwood | 68 |
| Sitka Spruce | 330 |
| Coast Douglas Fir | 297 |
| Costal Redwood | 379 |
| Southern Magnolia | 87 |
| White Oak | 144 |

---

## Class Specifications

### `Tree` Class
- **Private fields:** `type` (`String`), `height` (`int`)
- **Constructor:** `public Tree(String type, int height)`
- **Getters:** `getType()`, `getHeight()`

### `Forest` Class
- **Private fields:** `name` (`String`), `trees` (`Tree[]`), `currentNumTrees` (`int`)
- **Constructor:** `public Forest(String name, int maxNumTrees)`
- **Methods:**
  - `public String getName()`
  - `public void addTree(Tree treeToAdd)` — adds a tree if `currentNumTrees < trees.length`
  - `public Tree findTallestTree()` — returns `null` if empty, otherwise returns the tallest `Tree` object without printing
  - `public void displayTrees()` — displays `currentNumTrees` entries formatted with `printf`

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

## Skills Demonstrated

- Designing multi-class Java programs (`ForestTrees`, `Tree`, `Forest`).
- Managing partially filled object arrays with a counter (`currentNumTrees`).
- Comparing object attributes through getter methods (`getHeight()`).
- Returning object references (`Tree`) and `null` safely from class methods.
