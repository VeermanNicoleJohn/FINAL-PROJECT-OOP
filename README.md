#FOOD ORDERING SYSTEM (JAVA CONSOLE)

Course: IT-OOPROG21
Section: BSIT 2E
Members: Veerman Nicole John, Abalde Denise Keen

BUSINESS
A school canteen that sells meals and drinks.

FEATURES (DONE)
- Menu-driven console program that repeats until Exit
- Sample menu items stored in an array when the program starts
- View the menu with code, name, category, price and stock
- Abstract class MenuItem with subclasses Meal and Drink

FEATURES (IN PROGRESS)
- Place an order with item code and quantity
- Reduce stock after ordering
- Discountable interface and discount on the receipt
- Receipt with subtotal, discount and total
- Reject invalid item codes and quantities above stock

HOW TO RUN
javac *.java
java OrderingApp

CLASS PLAN
- MenuItem (abstract parent)
- Meal and Drink (subclasses)
- Discountable (interface, to be added)
- OrderingApp (main class)

CONTRIBUTIONS DECEMBER 7
- Veerman Nicole John: (- Starter code (MenuItem, Meal, Drink, basic OrderingApp menu) was created with AI assistance (Claude).
  compiled and tested the starter code, set up the Git repository, resolved the merge and pushed the first commit)
- Abalde Denise Keen: (write what you coded)

ACKNOWLEDGMENT
AI (Claude) helped create the starter code. We review and explain all of it ourselves.
