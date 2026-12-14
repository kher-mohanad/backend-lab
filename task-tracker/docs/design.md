# Task Tracker v0 - Design

## 1. Problem
Allow the user to list the tasks availabe, add a new task if possible, and exit the program.
## 2. Inputs and Outputs
The user select an option by entering the option number available in the menu.
The application display the information that correspond to the selected option.
Uer can enter one task at a time. Task name is normalized to remove leading and trailing whitespaces.
## 3. Data
The information to be stored is of type string (the task name).
The data will be stored in a string array of fixed size.
The array will be tracked with a counter to know when the array is full and where to store the new task if it's possible.
Tasks will live in the memory and will be lost we the application is terminated.
## 4. Program Flow
The application start by listing the options available.
The user can choose an option by entering it's number.
The application perform the task and display the menu again in a loop until the user choses to terminate by chosing exit.
## 5. Edge Cases
Uer select unavilable menu option -> display an error and return to menu.
User enters an empty task name, or white-spaces -> Reject it.
Task storage is full -> prevent another task from being added.
User lists tasks when empty -> display appropriate message.
User select exit -> termiate cleanly.
## 6. Design Decisions
I will chose a simple validation for the user input, compare the string input with the string options (1, 2, 3).I chose to use arrow style switch statement to make the code more readable and to avoid bugs since the regular switch is a fall through, where switch expression only executes the code to the right of the label if the label matched. This is enough for this simple application before introducing complecated validations and error handling.
