# 3D Printer Lab Management System

A Java project developed for the **Laboratórios de Programação** course, focused on simulating a lab that manages multiple 3D printers and distributes print jobs according to priority and completion time.

## Overview

This project implements a system for handling 3D printing requests in a shared laboratory environment.

The system includes:

- multiple printers
- high and normal priority print queues
- job scheduling based on estimated completion time
- synchronized processing across all printers
- generation of execution logs based on input files

Each printer manages its own print queue, while the lab coordinates the assignment of incoming jobs and ensures that print completion events are processed in the correct order.

## Main Components

- `Job` — represents a print request
- `Printer` — manages two print queues and processes jobs
- `Lab` — coordinates printers and assigns incoming jobs
- `Priority` — defines job priority (`NORMAL` or `HIGH`)
- `Status` — defines job state (`WAITING`, `PRINTING`, `FINISHED`)
- `Queue`, `ArrayQueue`, `LinkedQueue` — queue abstractions and implementations used by the system
- `Main` — runs the simulation using test input files

## Features

- initialization of multiple printers
- scheduling of new print jobs
- support for two priority levels
- FIFO queue handling inside each priority level
- synchronization of printer time progression
- ordered processing of completed print jobs
- text-based output generation from input scenarios

## Technologies Used

- **Java**
- Object-Oriented Programming
- Abstract Data Types
- Queues
- Algorithmic simulation
- File-based input and output

## Repository Structure

```text
src/
  main/
    java/
      Job.java
      Lab.java
      Main.java
      Printer.java
      Priority.java
      Status.java
    resources/
      Queue.java
      ArrayQueue.java
      LinkedQueue.java

  test/
    resources/
      input/
        orders/
        printers/
      expected/
```

## How to Run

1. Open the project in your Java IDE.
2. Make sure the input files are located in the expected `src/test/resources` folders.
3. Compile the project.
4. Run the `Main` class.
5. The program will process the test scenarios and generate output files.

## Notes

This project was developed as an academic assignment as part of my undergraduate studies in **Computer Engineering**.

The repository includes the core source code as well as the input and expected output files used to validate the system behaviour.

## Author

**Nuno Montenegro**
