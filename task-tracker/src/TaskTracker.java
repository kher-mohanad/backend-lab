void main() {
    String[] tasks = new String[5];
    int taskCount = 0;
    IO.println("Welcome to Task tracker");

    do {
        IO.println("===========================");
        IO.println("1.Add task");
        IO.println("2.List tasks");
        IO.println("3.Exit");
        IO.println("===========================");

        String userChoice = IO.readln("Enter the choice number between 1 and 3: ");
        IO.println("You chose: " + userChoice);
        if (userChoice.equals("1")) {
            if (taskCount == tasks.length) {
                IO.println("Storage is full");
                continue;
            }
            while (true) {
                String taskName = IO.readln("Enter the task name: ");
                if (taskName.isBlank()) {
                    IO.println("Did not add, task name can not be empty.");
                    continue;
                }
                tasks[taskCount++] = taskName;
                IO.println("Task added sucessfully");
                break;
            }
        } else if (userChoice.equals("2")) {
            if (taskCount == 0) {
                IO.println("No tasks available");
            } else {
                IO.println("Tasks available");
            }
            for (int i = 0; i < taskCount; i++) {
                IO.println(tasks[i]);
            }
        } else if (userChoice.equals("3")) {
            IO.println("Good bye!");
            return;
        } else {
            IO.println("Please enter correct choice number");
        }
    } while(true);
}
