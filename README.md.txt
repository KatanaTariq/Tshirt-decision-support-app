# T-Shirt Decision Support App

A Java-based decision support tool that helps a Students' Union (or any small merch business) explore
**profit**, **break-even point**, and **sensitivity to key assumptions** when selling T-shirts.

This project was built as part of an academic portfolio to practise Java, object-oriented programming, and
basic economic modelling in a real-world scenario.

---

##  Project Overview

The app allows the user to:

- Input assumptions about:
  - Selling price per T-shirt
  - Fixed costs (e.g. stall hire, marketing, equipment)
  - Variable cost per T-shirt (production cost)
  - Expected demand / units sold
- Calculate:
  - Total revenue
  - Total cost
  - Profit / loss
  - Break-even point (how many T-shirts need to be sold)
- Run **sensitivity analysis** by changing key inputs and seeing how profit responds.

The idea is to give a student committee or small business a simple tool to support decision-making
before ordering stock.

---

##  Main Components (Java Files)

All source files live in the `app/` folder:

- `TshirtCalculatorApp.java`  
  The main entry point of the application. Sets up the program and connects the GUI with the underlying model.

- `GUI.java`  
  Handles the user interface: input fields, buttons, and displaying results such as revenue, costs, profit,
  and break-even point.

- `EconomyModel.java`  
  Contains the core economic logic, including:
  - Calculating total revenue, total costs, and profit
  - Computing break-even point based on fixed and variable costs
  - Encapsulating key parameters (price, demand, unit cost, etc.)

- `SensitivityAnalysis.java`  
  Provides functions to test how changes in assumptions (e.g. price, demand, costs) affect profit and other outputs.
  This allows the user to see best-case, worst-case, and more realistic scenarios.

---

##  Tech Stack

- **Language:** Java  
- **Paradigm:** Object-Oriented Programming (OOP)  
- **Key Concepts Practised:**
  - Classes and objects
  - Encapsulation
  - Separation of concerns (GUI vs model)
  - Simple numerical modelling and business logic

---

##  How to Run the App

## 1 — Using an IDE (IntelliJ IDEA / Eclipse / VS Code)

. Clone the repository:

   ```bash
   git clone https://github.com/<your-username>/Tshirt-decision-support-app.git
