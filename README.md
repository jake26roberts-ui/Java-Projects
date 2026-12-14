# Java Practice & Coursework Portfolio

A structured collection of Java applications developed through university coursework (**CS1150**) and independent AI-guided practice exercises in the **Eclipse IDE**. Projects progress chronologically from console I/O and control flow to modular methods, arrays, file I/O, object composition, inheritance, and runtime polymorphism.

---

## Featured Projects (Start Here)

If you are reviewing this repository for the first time, these four projects best demonstrate object-oriented design, data processing, and file handling:

| Project | Highlights | Explore |
|---|---|---|
| **Animal Polymorphism** | `Animal` superclass + 4 subclasses (`Bear`, `Elephant`, `Monkey`, `Sloth`), `@Override`, `instanceof`, and `Scanner` file parsing (`Animals.txt`) | [Code](Animal%20Polymorphism/AnimalPolymorphism.java) · [Guidelines](Animal%20Polymorphism/Guidelines.md) · [Reflection & Screenshots](Animal%20Polymorphism/Reflection.md) |
| **Car Fuel Simulation** | Multi-class composition (`Car` HAS-A `FuelGauge` & `Odometer`), 25-mile step simulation, and `PrintWriter` file output (`Assignment11.txt`) | [Code](Car%20Fuel%20Simulation/CarFuelSimulation.java) · [Guidelines](Car%20Fuel%20Simulation/Guidelines.md) · [Reflection & Screenshots](Car%20Fuel%20Simulation/Reflection.md) |
| **Forest Trees** | Encapsulation & HAS-A composition (`Forest` managing a private partially filled `Tree[]` array with capacity and `null` safety) | [Code](Forest%20Trees/ForestTrees.java) · [Guidelines](Forest%20Trees/Guidelines.md) · [Reflection & Screenshots](Forest%20Trees/Reflection.md) |
| **Array Manipulation** | Duplicate removal, `Arrays.sort()`, and multi-array intersection across modular helper methods | [Code](Array%20Manipulation/ArrayManipulation.java) · [Guidelines](Array%20Manipulation/Guidelines.md) · [Reflection & Screenshots](Array%20Manipulation/Reflection.md) |

---

## Coursework Progression (Fundamentals → OOP)

Each project folder includes the Java source file, assignment specification (`Guidelines.md`), and a reflection (`Reflection.md`) with code snippet and console output screenshots.

| # | Project | Core Concepts Practiced | Source | Documentation |
|---:|---|---|---|---|
| 1 | **Fahrenheit Converter** | `for` loops, arithmetic expressions, `printf` formatting, `Scanner` | [Code](Fahrenheit%20Converter/FahrenheitConverter.java) | [Guidelines](Fahrenheit%20Converter/Guidelines.md) · [Reflection](Fahrenheit%20Converter/Reflection.md) |
| 2 | **BMI Calculator** | Multi-type `Scanner` input, unit conversion, `String.format` tables | [Code](BMI%20Calculator/BMICalculator.java) | [Guidelines](BMI%20Calculator/Guidelines.md) · [Reflection](BMI%20Calculator/Reflection.md) |
| 3 | **Beach Snack Bar** | Nested `if`/`else`, validation loops, stacked discounts, receipt formatting | [Code](Beach%20Snack%20Bar/BeachSnackBar.java) | [Guidelines](Beach%20Snack%20Bar/Guidelines.md) · [Reflection](Beach%20Snack%20Bar/Reflection.md) |
| 4 | **Powerball Lottery Game** | `char` / ASCII generation, `Math.random()`, boolean prize logic, nested validation | [Code](Powerball%20Lottery%20Game/PowerballSimulation.java) | [Guidelines](Powerball%20Lottery%20Game/Guidelines.md) · [Reflection](Powerball%20Lottery%20Game/Reflection.md) |
| 5 | **Sales Statistics** | Sentinel-controlled `while` loops, constants, min/max tracking, bar charts | [Code](Sales%20Statistics/SalesStatistics.java) | [Guidelines](Sales%20Statistics/Guidelines.md) · [Reflection](Sales%20Statistics/Reflection.md) |
| 6 | **Vending Machine** | Nested `while` & `for` loops, boolean state flag, password shutdown report | [Code](Vending%20Machine/VendingMachine.java) | [Guidelines](Vending%20Machine/Guidelines.md) · [Reflection](Vending%20Machine/Reflection.md) |
| 7 | **Volume Calculator** | Value-returning methods, `do-while` menu validation, `Math.PI` & `Math.pow` | [Code](Volume%20Calculator/VolumeCalculator.java) | [Guidelines](Volume%20Calculator/Guidelines.md) · [Reflection](Volume%20Calculator/Reflection.md) |
| 8 | **Ski Resorts & Dog Objects** | Parallel arrays, index-returning search, custom `Dog` class & `Dog[]` | [Code](Ski%20Resorts%20%28Array%20Practice%29/SkiResorts.java) | [Guidelines](Ski%20Resorts%20%28Array%20Practice%29/Guidelines.md) · [Reflection](Ski%20Resorts%20%28Array%20Practice%29/Reflection.md) |
| 9 | **Array Manipulation** | Returning dynamically sized arrays, duplicate detection, `Arrays.sort()` | [Code](Array%20Manipulation/ArrayManipulation.java) | [Guidelines](Array%20Manipulation/Guidelines.md) · [Reflection](Array%20Manipulation/Reflection.md) |
| 10 | **Forest Trees** | Object arrays, HAS-A encapsulation (`Forest` → `Tree[]`), `null` handling | [Code](Forest%20Trees/ForestTrees.java) | [Guidelines](Forest%20Trees/Guidelines.md) · [Reflection](Forest%20Trees/Reflection.md) |
| 11 | **Car Fuel Simulation** | Multi-object composition (`Car`, `FuelGauge`, `Odometer`), `PrintWriter` file I/O | [Code](Car%20Fuel%20Simulation/CarFuelSimulation.java) | [Guidelines](Car%20Fuel%20Simulation/Guidelines.md) · [Reflection](Car%20Fuel%20Simulation/Reflection.md) |
| 12 | **Animal Polymorphism** | Inheritance (`extends`, `super`), `@Override`, polymorphism, `instanceof`, file input | [Code](Animal%20Polymorphism/AnimalPolymorphism.java) | [Guidelines](Animal%20Polymorphism/Guidelines.md) · [Reflection](Animal%20Polymorphism/Reflection.md) |

---

## AI-Guided Practice Projects

Independent practice prompts stored under [`AI Given Projects/`](AI%20Given%20Projects):

| Project | Status | Core Concepts | Source | Documentation |
|---|---|---|---|---|
| **Guessing Game** | Completed | `Math.random()`, `hasNextInt()` input validation, helper methods | [Code](AI%20Given%20Projects/Guessing%20Game/GuessingGame.java) | [Guidelines](AI%20Given%20Projects/Guessing%20Game/Guidelines.md) · [Reflection](AI%20Given%20Projects/Guessing%20Game/Reflection.md) |
| **Blackjack** | Planned | Deck shuffling, hand scoring, turn loop, object-oriented design | — | [Outline](AI%20Given%20Projects/Blackjack/Outline.md) |

---

## Repository Structure & Adding New Projects

Every project follows a consistent, self-contained layout so it is easy to browse and extend:

```text
Project Name/
├── ProjectName.java      # Standalone Java source (plus any .txt data files)
├── Guidelines.md         # Problem statement, specifications, and sample output
├── Reflection.md         # Key takeaways, code demonstrations, and improvements
└── images/               # Code snippet and console output screenshots
```

### How to Add a New Project
Reusable starter templates are stored in [`_Project-Template/`](_Project-Template):

1. Create a new folder (`Project Name/`) at the repository root (or inside `AI Given Projects/`).
2. Add your `<ProjectName>.java` file (and an `images/` subfolder for screenshots).
3. Copy [`_Project-Template/Guidelines.md`](_Project-Template/Guidelines.md) and [`_Project-Template/Reflection.md`](_Project-Template/Reflection.md) into the folder and fill them out.
4. Add a row for the new project in the tables above.

---

**Tools:** Java · Eclipse IDE · Object-Oriented Design · File I/O
