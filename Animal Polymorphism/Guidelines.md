# Assignment 12 – Animal Inheritance & Polymorphism

## Overview

This project demonstrates Java inheritance, method overriding (`@Override`), runtime polymorphism, `instanceof` type checking, and reading structured records from a text file (`Animals.txt`). A single `Animal` superclass defines shared fields and default behaviors, while four subclasses (`Bear`, `Elephant`, `Monkey`, `Sloth`) inherit from `Animal` and override specific methods.

### Key Concepts
- Inheritance (`extends`) and parent constructor chaining (`super(...)`)
- Polymorphic object arrays (`Animal[]`)
- Method overriding with `@Override` (`eat()`, `sleep()`, `swim()`, `toString()`)
- Runtime subclass identification with `instanceof`
- File input with `File`, `Scanner`, and `throws IOException` (`next()`, `nextInt()`, `nextLine().trim()`)

---

## Class Hierarchy

```text
          Animal
   ┌───────┼───────┬────────┐
  Bear  Elephant Monkey   Sloth
```

---

## Objectives

1. Open `Animals.txt`, read the first integer (`numAnimals`), and allocate a regular `Animal[]` array of that size.
2. Read each animal's `type`, `name`, `food`, `weight`, `sleep`, and `location` from the file, instantiate the matching subclass (`Bear`, `Elephant`, `Monkey`, or `Sloth`—without passing `type` to the constructor), and store it in `animals[i]`.
3. After all records are loaded, iterate through `animals` in a second loop to:
   - Identify each object's runtime subclass with `instanceof` (e.g., `Animal[0] is a Sloth`).
   - Display `animals[i].toString()`.
   - Call `animals[i].eat()`, `animals[i].sleep()`, and `animals[i].swim()`.

---

## Input File (`Animals.txt`)

The first line specifies the number of records, followed by one animal per line (`Type Name Food Weight Sleep Location`):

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

## Class Specifications

### `Animal` (Superclass)
- **Private Data Fields (defined only in `Animal`):**
  - `name` (`String`), `food` (`String`), `weight` (`int`), `sleep` (`int`), `location` (`String`)
- **Constructor:** `public Animal(String name, String food, int weight, int sleep, String location)`
- **Getters:** `getName()`, `getFood()`, `getWeight()`, `getSleep()`, `getLocation()` (no setters).
- **Default Action Methods:**
  - `public void eat()` → prints `"Animal is eating"`
  - `public void sleep()` → prints `"Animal is sleeping - do not disturb"`
  - `public void swim()` → prints `"Animal is swimming"`

### `Bear`, `Elephant`, `Monkey`, `Sloth` (Subclasses)
- **Private Data Fields:** None (all state is inherited from `Animal`).
- **Constructors:** Each subclass constructor calls `super(name, food, weight, sleep, location)`.
- **Getters / Setters:** None.
- **Overridden Methods Matrix (`@Override` required on every overridden method):**

| Subclass | `eat()` | `sleep()` | `swim()` | `toString()` |
|---|---|---|---|---|
| `Bear` | Yes (`getFood()`) | Yes (`getSleep()`) | Yes | Yes |
| `Elephant` | No (inherits `Animal`) | Yes (`getSleep()`) | No (inherits `Animal`) | Yes |
| `Monkey` | Yes (`getFood()`) | No (inherits `Animal`) | Yes | Yes |
| `Sloth` | No (inherits `Animal`) | No (inherits `Animal`) | No (inherits `Animal`) | Yes |

- **Formatted `toString()` output:**
  `"<Type>: Name: <name> - Weighs: <weight> lbs - Sleeps: <sleep> hours - Location: <location>"`

---

## Implementation Guidelines

### File Parsing Rules
- Import `java.io.File`, `java.io.IOException`, and `java.util.Scanner`, and declare `throws IOException` on `main()`.
- Read values token-by-token using `Scanner` methods (`nextInt()`, `next()`, and `nextLine().trim()` for multi-word locations).
- **Do not** read the whole line and parse it with `String.split()` or `Integer.parseInt()`.
- Do not assume a fixed count of 7 animals or fixed order—size the array dynamically from the first integer in the file.

### Inheritance, Polymorphism & Loops
- Use regular indexed `for` loops only (no enhanced `for-each` loops) and standard arrays (`Animal[]`, no `ArrayList`).
- Use `instanceof` in the second `for` loop to print each element's subclass type (since `type` is not stored as a field in `Animal`).
- Include `@Override` above every overridden method in all four subclasses.

---

## Example Output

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

Animal[2] is a Monkey
Monkey: Name: Rafiki - Weighs: 27 lbs - Sleeps: 17 hours - Location: Lost Forest
Monkey is eating Fruit
Animal is sleeping - do not disturb
Monkey is swimming

Animal[3] is a Sloth
Sloth: Name: Sid - Weighs: 15 lbs - Sleeps: 12 hours - Location: Urban Jungle
Animal is eating
Animal is sleeping - do not disturb
Animal is swimming

Animal[4] is a Elephant
Elephant: Name: Titan - Weighs: 12500 lbs - Sleeps: 4 hours - Location: Elephant Odyssey
Animal is eating
Elephant is sleeping 4 hours
Animal is swimming

Animal[5] is a Monkey
Monkey: Name: Louie - Weighs: 14 lbs - Sleeps: 16 hours - Location: Lost Forest
Monkey is eating Fruit
Animal is sleeping - do not disturb
Monkey is swimming

Animal[6] is a Bear
Bear: Name: Baloo - Weighs: 1050 lbs - Sleeps: 18 hours - Location: Asian Passage
Bear is eating Honey
Bear is sleeping 18 hours
Bear is swimming
```

---

## Development Approach

1. Create `Animal` first with its private fields, constructor, getters, and default `eat()`, `sleep()`, and `swim()` methods.
2. Implement `Bear`, `Elephant`, `Monkey`, and `Sloth` with `super(...)` constructors and the required `@Override` methods.
3. Implement `main()` to read `Animals.txt` into `Animal[]`, then run the second loop using `instanceof` and polymorphic method calls.

---

## Skills Demonstrated

- Designing an inheritance hierarchy without duplicating fields or getters.
- Applying `@Override` and dynamic dispatch across a polymorphic `Animal[]` array.
- Identifying concrete subclass types at runtime with `instanceof`.
- Reading structured, mixed-token text files safely using `Scanner`.
