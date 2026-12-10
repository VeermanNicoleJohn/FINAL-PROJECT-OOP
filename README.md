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
- - Menu-driven console program that repeats until Exit
- Sample menu items stored in an array when the program starts
- View the menu with code, name, category, price and stock
- Abstract class MenuItem with subclasses Meal and Drink
- Place an order with item code and quantity
- Reduce stock after ordering
- Discountable interface and discount on the receipt
- Receipt with subtotal, discount and total
- Reject invalid item codes and quantities above stock
- Clean console UI with borders and separated sections
- Cancel Last Order feature (restores stock)


HOW TO RUN
javac *.java
java OrderingApp

CLASS PLAN
- MenuItem (abstract parent)
- Meal and Drink (subclasses)
- Discountable (interface )
- OrderingApp (main class)
- Class Diagram (see uml_class_diagram.png in repo)
  

CONTRIBUTIONS DECEMBER 7 - 10
Veerman Nicole John
- Set up the Git repository, resolved the merge and pushed the first commit
- Compiled and tested the starter code (MenuItem, Meal, Drink, basic OrderingApp menu), which was created with AI assistance (Claude)
- Added the "Viewing Menu" and "Place Order" screens in OrderingApp (AI suggested the layout)
- Fixed the crash when a letter is typed as quantity, using try/catch (AI suggested the fix)
- Tested wrong menu numbers, wrong item codes and wrong quantities
   Abalde Denise Keen:
- Implemented the complete ordering transaction workflow. Added the `placeOrder()` method including user input validation (checking if item codes exist and if stock is sufficient). Updated the `MenuItem` class with a setter for encapsulation. Created the `Discountable` interface and implemented the 10% discount logic. Computed and printed the final receipt with subtotal, discount, and total. Debugged and resolved Android terminal/file system issues to successfully push the final code to GitHub. Additionally, implemented the cancelOrder() feature to restore stock and redesigned the console interface for a cleaner user experience.

ACKNOWLEDGMENT
AI (Claude) helped create the starter code. 
used AI (DeepSeek) to assist in implementing the order processing logic, discount interface, and debugging
We reviewed and tested all the code submitted. We will explain each part of it during the defense.
