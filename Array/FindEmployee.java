package Array;

import java.util.Scanner;

class Employeess {
    int id;
    String name;
    int salary;

    public Employeess(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void printEmployeeDetails() {
        System.out.println("Id : " + id + " | Name : " + name + " | Salary : " + salary);
    }
}

public class FindEmployee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employeess[] employeesses = new Employeess[5];

        employeesses[0] = new Employeess(101, "Rahul", 35000);
        employeesses[1] = new Employeess(102, "Priya", 45000);
        employeesses[2] = new Employeess(103, "Karan", 60000);
        employeesses[3] = new Employeess(104, "Sneha", 55000);
        employeesses[4] = new Employeess(105, "Aditya", 40000);

        System.out.print("Search Name : ");
        String searchName = sc.nextLine();

        boolean found = false;
        for (Employeess emp : employeesses) {
            if (emp.name.equalsIgnoreCase(searchName)) {
                emp.printEmployeeDetails();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }

        sc.close();
    }
}