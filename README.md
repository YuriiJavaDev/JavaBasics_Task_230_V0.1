# Game Mechanics: Digital Counter (JavaBasics_Task_230_V0.1)

## 📖 Description
In gaming and interactive systems, tracking state changes (like score, clicks, or coins) is a fundamental task. This project implements a `Counter` object that maintains an internal state which changes over time. By calling the `increment()` method, the application modifies the object's data, demonstrating how objects encapsulate both their current status and the logic to transform that status.

## 📋 Requirements Compliance
- **State Management**: Created a `Counter` class with a `currentValue` field.
- **Behavior Implementation**: Added an `increment()` method to modify the state (+1).
- **Service Separation**: Used a `CounterReporter` to handle the display logic, keeping the code clean.
- **Orchestration**: The main application simulates three consecutive "button presses" (increments).
- **Naming Conventions**: Followed PascalCase for classes and camelCase for methods.

## 🚀 Architectural Stack
- Java 8+ (Mutable State, Encapsulated Behavior)

## 🏗️ Implementation Details
- **Counter**: The Model. Holds the `currentValue`.
- **CounterService**: The Logic. Contains the `increment` operation.
- **CounterReporter**: The View. Responsible for printing the value.
- **GameCounterApp**: The Orchestrator. Triggers the 3-fold increment process.

## 📋 Expected result
```text
[SYSTEM]: Initializing counter...
Current Counter Value: 3
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_230/
            ├── src/
            │   └── com/
            │       └── yurii/
            │           └── pavlenko/
            │               ├── Counter.java           (Model: Counter data)
            │               ├── CounterService.java    (Logic: increment ++ )
            │               ├── CounterReporter.java   (Console output)
            │               └── GameCounterApp.java    (Orchestrator: Launch and 3 clicks)
            ├── README.md                              (Task documentation)
            └── .gitignore                             (Ignoring system files)

Code
```java
package com.yurii.pavlenko;

public class GameCounterApp {

    public static void main(String[] args) {

        Counter myCounter = new Counter();
        CounterService service = new CounterService();
        CounterReporter reporter = new CounterReporter();

        System.out.println("[SYSTEM]: Initializing counter...");

        service.increment(myCounter);
        service.increment(myCounter);
        service.increment(myCounter);

        reporter.printValue(myCounter);
    }
}
```
```java
package com.yurii.pavlenko;

public class CounterService {

    public void increment(Counter counter) {
        counter.currentValue++;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
