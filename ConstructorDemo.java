class Employee {
    int id;
    String name;

    Employee(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println(id + " " + name);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Ravi");
        Employee e2 = new Employee(102, "Sneha");
        e1.display();
        e2.display();
    }
}

