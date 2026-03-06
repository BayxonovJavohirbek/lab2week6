public class Employee {

    String name;
    int employeeID;
    double salary;

    Employee(String name, int employeeID, double salary) {
        this.name = name;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    void displayInfo() {
        System.out.println("Name: " + name + " ID: " + employeeID + " Salary: " + salary);
    }
}

class Manager extends Employee {

    Manager(String name, int id, double salary) {
        super(name, id, salary);
    }

    void assignTask(String task) {
        System.out.println("Task assigned: " + task);
    }

    void approveLeave() {
        System.out.println("Leave approved");
    }
}

class Developer extends Employee {

    Developer(String name, int id, double salary) {
        super(name, id, salary);
    }

    void writeCode() {
        System.out.println("Writing code...");
    }

    void fixBug() {
        System.out.println("Fixing bug...");
    }
}

class Intern extends Employee {

    Intern(String name, int id, double salary) {
        super(name, id, salary);
    }

    void attendTraining() {
        System.out.println("Attending training...");
    }

    void submitReport() {
        System.out.println("Report submitted");
    }
}
