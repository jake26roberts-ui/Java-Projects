# Assignment 12 – Animal Inheritance & Polymorphism

## Overview

This project demonstrates Java inheritance, method overriding (`@Override`), runtime polymorphism, `instanceof` type checking, and reading structured records from a text file (`Animals.txt`).

### Key Concepts
- Inheritance (`extends` and `super(...)` constructor chaining)
- Superclass (`Animal`) and subclasses (`Bear`, `Elephant`, `Monkey`, `Sloth`)
- Polymorphic object arrays (`Animal[]`)
- Overriding `eat()`, `sleep()`, `swim()`, and `toString()` with `@Override`
- Runtime type checking with `instanceof`
- File parsing with `Scanner` (`next()`, `nextInt()`, and `nextLine().trim()`)

---

## Objectives

1. Open `Animals.txt`, read the first integer (`numAnimals`), and create a polymorphic `Animal[]` array of that size.
2. Read each animal's type, name, favorite food, weight, sleep hours, and multi-word habitat location, instantiate the matching subclass (`Bear`, `Elephant`, `Monkey`, or `Sloth`), and store it in `animals[i]`.
3. Loop through `animals`, identify each object's runtime subclass with `instanceof`, print `toString()`, and call `eat()`, `sleep()`, and `swim()` polymorphically.

---

## Input File (`Animals.txt`)

```text
7
Sloth Ace Leaves 12 15 Urban Jungle
Bear Po Bamboo 550 20 Asian Passage
Monkey Rafiki Fruit 27 17 Lost Forest
Sloth Sid Leaves 15 12 Urban Jungle
Elephant Titan Grass 12500 4 Elephant Odyssey
Monkey Louie Fruit 14 16 Lost Forest
Bear Baloo Honey 1050 18 Asian Passage
```

---

## Class Hierarchy & Overridden Methods

- **`Animal` (Superclass):** Private fields `name`, `food`, `weight`, `sleep`, `location`; constructor, getters, and default `eat()`, `sleep()`, `swim()` methods.
- **`Bear`:** Overrides `eat()`, `sleep()`, `swim()`, and `toString()`.
- **`Elephant`:** Overrides `sleep()` and `toString()` (inherits `eat()` and `swim()`).
- **`Monkey`:** Overrides `eat()`, `swim()`, and `toString()` (inherits `sleep()`).
- **`Sloth`:** Overrides `toString()` (inherits `eat()`, `sleep()`, and `swim()`).

---

## Example Output (Excerpt)

```text
Animal[0] is a Sloth
Sloth: Name: Ace - Weighs: 12 lbs - Sleeps: 15 hours - Location: Urban Jungle
Animal is eating
Animal is sleeping - do not disturb
Animal is swimming

Animal[1] is a Bear
Bear: Name: Po - Weighs: 550 lbs - Sleeps: 20 hours - Location: Asian Passage
Bear is eating Bamboo
Bear is sleeping 20 hours
Bear is swimming
```

---

## Skills Demonstrated

- Eliminating duplicated fields and getters by placing shared state in a superclass.
- Using `@Override` to ensure subclass method signatures match the superclass.
- Combining `Scanner` token reads (`next()`, `nextInt()`) with `nextLine().trim()` for multi-word fields.
- Leveraging dynamic dispatch in an `Animal[]` array alongside `instanceof`.
