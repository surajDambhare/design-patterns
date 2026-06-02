# 🧩 Design Patterns

A comprehensive reference and implementation guide for classic software design patterns — covering **Creational**, **Structural**, and **Behavioral** categories from the Gang of Four (GoF) and beyond.

---

## 📖 Table of Contents

- [About](#about)
- [Pattern Categories](#pattern-categories)
    - [Creational Patterns](#creational-patterns)
    - [Structural Patterns](#structural-patterns)
    - [Behavioral Patterns](#behavioral-patterns)
- [Repository Structure](#repository-structure)
- [Getting Started](#getting-started)
- [How to Use This Repo](#how-to-use-this-repo)
- [Contributing](#contributing)
- [Resources](#resources)
- [License](#license)

---

## About

Design patterns are reusable solutions to commonly occurring problems in software design. This repository serves as a practical reference with clear explanations, UML diagrams, and real-world code examples.

> **Goal:** Help developers recognize problems faster and apply proven solutions confidently.

---

## Pattern Categories

### Creational Patterns

> Deal with object creation mechanisms, aiming to create objects in a manner suitable to the situation.

| Pattern | Description | Status |
|---|---|---|
| [Singleton](./creational/singleton/) | Ensures a class has only one instance | ✅ |
| [Factory Method](./creational/factory-method/) | Defines an interface for creating objects, letting subclasses decide which class to instantiate | ✅ |
| [Abstract Factory](./creational/abstract-factory/) | Creates families of related objects without specifying their concrete classes | ✅ |
| [Builder](./creational/builder/) | Separates construction of a complex object from its representation | ✅ |
| [Prototype](./creational/prototype/) | Creates new objects by copying an existing object | ✅ |

---

### Structural Patterns

> Deal with object composition, creating relationships between objects to form larger structures.

| Pattern | Description | Status |
|---|---|---|
| [Adapter](./structural/adapter/) | Converts the interface of a class into another interface clients expect | ✅ |
| [Bridge](./structural/bridge/) | Decouples an abstraction from its implementation | ✅ |
| [Composite](./structural/composite/) | Composes objects into tree structures to represent part-whole hierarchies | ✅ |
| [Decorator](./structural/decorator/) | Attaches additional responsibilities to an object dynamically | ✅ |
| [Facade](./structural/facade/) | Provides a simplified interface to a complex subsystem | ✅ |
| [Flyweight](./structural/flyweight/) | Uses sharing to support a large number of fine-grained objects efficiently | ✅ |
| [Proxy](./structural/proxy/) | Provides a surrogate or placeholder for another object | ✅ |

---

### Behavioral Patterns

> Deal with communication between objects, how they interact and distribute responsibility.

| Pattern | Description | Status |
|---|---|---|
| [Chain of Responsibility](./behavioral/chain-of-responsibility/) | Passes a request along a chain of handlers | ✅ |
| [Command](./behavioral/command/) | Encapsulates a request as an object | ✅ |
| [Iterator](./behavioral/iterator/) | Provides a way to access elements of a collection sequentially | ✅ |
| [Mediator](./behavioral/mediator/) | Defines an object that encapsulates how a set of objects interact | ✅ |
| [Memento](./behavioral/memento/) | Captures and externalizes an object's internal state | ✅ |
| [Observer](./behavioral/observer/) | Defines a one-to-many dependency between objects | ✅ |
| [State](./behavioral/state/) | Allows an object to alter its behavior when its internal state changes | ✅ |
| [Strategy](./behavioral/strategy/) | Defines a family of algorithms, encapsulates each one, and makes them interchangeable | ✅ |
| [Template Method](./behavioral/template-method/) | Defines the skeleton of an algorithm, deferring some steps to subclasses | ✅ |
| [Visitor](./behavioral/visitor/) | Lets you define a new operation without changing the classes of elements it operates on | ✅ |

---

## Repository Structure

```
design-patterns/
│
├── creational/
│   ├── singleton/
│   ├── factory-method/
│   ├── abstract-factory/
│   ├── builder/
│   └── prototype/
│
├── structural/
│   ├── adapter/
│   ├── bridge/
│   ├── composite/
│   ├── decorator/
│   ├── facade/
│   ├── flyweight/
│   └── proxy/
│
├── behavioral/
│   ├── chain-of-responsibility/
│   ├── command/
│   ├── iterator/
│   ├── mediator/
│   ├── memento/
│   ├── observer/
│   ├── state/
│   ├── strategy/
│   ├── template-method/
│   └── visitor/
│
└── README.md
```

Each pattern folder contains:

- `README.md` — explanation, intent, use cases, pros & cons, and UML diagram
- `example.[ext]` — clean, annotated implementation
- `test_example.[ext]` — unit tests

---

## Getting Started

Clone the repository:

```bash
git clone https://github.com/surajDambhare/design-patterns.git
cd design-patterns
```

Navigate to any pattern folder and follow the instructions in its `README.md`.

---

## How to Use This Repo

**Learning a new pattern?** Start with the pattern's `README.md` for the concept, then read the code example.

**Looking for the right pattern?** Use this decision guide:

- Need to **control object creation**? → Creational
- Need to **organize classes/objects into structures**? → Structural
- Need to **manage communication between objects**? → Behavioral

**Comparing patterns?** Check the tables above — similar-sounding patterns (e.g. Factory Method vs Abstract Factory) each have dedicated READMEs explaining the difference.

---

## Contributing

Contributions are welcome! To add a new pattern or improve an existing one:

1. Fork the repository
2. Create a branch: `git checkout -b feature/pattern-name`
3. Add your implementation following the existing folder structure
4. Write tests and update the pattern's `README.md`
5. Open a pull request with a clear description

Please follow the existing code style and keep examples simple and self-contained.


---

> *"Each pattern describes a problem which occurs over and over again in our environment, and then describes the core of the solution to that problem."*
> — Christopher Alexander
