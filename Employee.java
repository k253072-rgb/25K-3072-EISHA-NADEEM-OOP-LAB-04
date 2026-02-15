package LabTasks04;

class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Employee(Employee other) {
        this.id = other.id;
        this.name = new String(other.name);
        this.salary = other.salary;
    }

    public void setDetails(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "Ali", 50000);
        Employee emp2 = new Employee(emp1);

        emp2.setDetails(202, "Sara", 70000);

        System.out.println("Original Employee:");
        emp1.display();

        System.out.println("Duplicate Employee:");
        emp2.display();
    }
}

