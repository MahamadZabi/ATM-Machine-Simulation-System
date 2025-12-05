🏦 Project Title: ATM Machine Simulation System in Java
📌 Project Description

This project is a simple ATM (Automated Teller Machine) simulation system created using Core Java.
It allows a user to perform basic banking operations such as:

1.Checking account balance

2.Depositing money

3.Withdrawing money

4.Viewing mini-statement

5.Exiting the system

The system uses Object-Oriented Programming concepts such as classes, objects, interfaces, constructors, and encapsulation.

**********************************************************************************************************************************************************************

📁 Project Components
1. ATM.java

This class works as a model class (data container).
It stores important account-related information like:

    balance
    depositAmount
    withdrawAmount

It provides getter and setter methods to safely access and modify this data.

2. atmoperation.java

This file contains the business logic for the ATM operations.
It performs the actual tasks such as:

    Updating balance after deposit
    Deducting balance after withdrawal
    Showing mini-statement (recent transactions)
    Checking available balance

It interacts with the ATM class to fetch and update the values.

3. machine.java

This class controls the menu system of the project.
It displays options to the user:

    Check Balance
    Deposit
    Withdraw
    Mini Statement
    Exit

4. MainClass.java

This is the entry point of the application.

It performs:

    ATM Number and PIN validation
    Starting the ATM menu only when login is successful

If the user enters the wrong ATM number or PIN, the program exits.

**********************************************************************************************************************************************************************

⚙️ How the System Works (Flow)

    1.User enters ATM number and PIN.
    2.If correct → menu is displayed
    3.User selects an option
    4.System performs the task using atmoperation
    5.Updated balance or statement is shown
    6.Menu repeats until the user chooses Exit
    
**********************************************************************************************************************************************************************

🎯 Key Features in This Project

    ✔ Simple, user-friendly menu
    ✔ Uses Java classes and objects
    ✔ Demonstrates interface implementation
    ✔ Demonstrates encapsulation
    ✔ Realistic ATM operations
    ✔ Maintains mini-statement for transactions

**********************************************************************************************************************************************************************

📘 Suitable For:

    Beginners learning Java
    Students preparing mini-projects
    OOP concept demonstration
    College assign





    
