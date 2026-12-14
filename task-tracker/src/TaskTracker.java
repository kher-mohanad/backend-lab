void main() {
    String[] tasks = new String[5];
    int taskCount = 0;
    String menu = """
                  Welcome to task tracker.
                  -----------------------
                  Please select an option(Enter the option number).
                  >>>>>>>>>>>>>>>>>>>>>>
                  1. Add task.
                  2. List tasks.
                  3. Exit.
                  ----------------------
                  """;

    do {
        IO.println(menu);

        String userChoice = IO.readln("Enter the choice number: ");

        switch (userChoice) {
            case "1" -> {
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

                    tasks[taskCount++] = taskName.strip();
                    IO.println("Task added successfully");
                    break;
                }
            }
            case "2" -> {
                if (taskCount == 0) {
                    IO.println("No tasks available");
                } else {
                    IO.println("Tasks available");
                }

                for (int i = 0; i < taskCount; i++) {
                    IO.println(tasks[i]);
                } 
            }
            case "3" -> {
                IO.println("Good bye!");
                return;
            }
            default -> IO.println("Please enter correct choice number");
        }
    } while(true);
}
