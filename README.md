
This is a simple Core Java project for managing restaurant orders. It uses basic Object-Oriented Programming properties like classes and objects. I made a CLI (Command Line Interface) menu so the user can easily interact with the program. It uses ArrayList to store the order data temporarily. The project supports adding new orders, viewing all of them, updating, and deleting an order using its ID.

## How It Works
The program starts by showing a menu. When the user picks an option, the `Main` class reads the input using the `Scanner` class. The data is passed to `RestaurantManagement` where it performs the selected operation on an `ArrayList` containing `Order` objects. The `Order` object holds the data and logic for calculating the total amount.

## Sample Console Output

```text
--- Restaurant Menu ---
1. Add Order
2. View Orders
3. Update Order
4. Delete Order
5. Exit
Enter your choice: 1
Enter Customer Name: Ali
Enter Item Name: Burger
Enter Quantity: 2
Enter Price: 50.0
Order added. ID is: 1

--- Restaurant Menu ---
1. Add Order
...
Enter your choice: 2

--- All Orders ---
Order ID: 1
Customer Name: Ali
Item Name: Burger
Quantity: 2
Price: 50.0
Total Amount: 100.0
---------------------------
```

## How to Run
1. Open the project folder in VS Code.
2. Open terminal in VS Code.
3. Type `javac Main.java` to compile.
4. Type `java Main` to run.
