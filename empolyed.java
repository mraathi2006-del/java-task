import java.util.Scanner;

class Employee {
    private String name;
    private String id;
    private double basicSalary;

    public Employee(String name, String id, double basicSalary) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {
    protected double allowance;

    public Developer(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.allowance = allowance;
    }

    public double calculateSalary() {
        return getBasicSalary() + allowance;
    }
}

class JavaDeveloper extends Developer {
    private String skillLevel;
    private double bonus;

    public JavaDeveloper(String name, String id, double salary,
                         double allowance, String skillLevel, double bonus) {
        super(name, id, salary, allowance);
        this.skillLevel = skillLevel;
        this.bonus = bonus;
    }

    public void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)allowance);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Java Bonus: " + (int)bonus);
        System.out.println("Total Salary: " +
                           (int)(calculateSalary() + bonus));
    }
}

class PythonDeveloper extends Developer {
    private double bonus;

    public PythonDeveloper(String name, String id, double salary,
                           double allowance, double bonus) {
        super(name, id, salary, allowance);
        this.bonus = bonus;
    }

    public void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)allowance);
        System.out.println("Python Bonus: " + (int)bonus);
        System.out.println("Total Salary: " +
                           (int)(calculateSalary() + bonus));
    }
}

class Manager extends Employee {
    private double managementAllowance;

    public Manager(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.managementAllowance = allowance;
    }

    public void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Management Allowance: " +
                           (int)managementAllowance);
        System.out.println("Total Salary: " +
                           (int)(getBasicSalary() + managementAllowance));
    }
}

public class Task2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();

        if (role.equalsIgnoreCase("JavaDeveloper")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();
            sc.nextLine();
            String skill = sc.nextLine();
            double bonus = sc.nextDouble();

            JavaDeveloper jd = new JavaDeveloper(
                name, id, salary, allowance, skill, bonus
            );

            jd.display();
        }
        else if (role.equalsIgnoreCase("PythonDeveloper")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();
            double bonus = sc.nextDouble();

            PythonDeveloper pd = new PythonDeveloper(
                name, id, salary, allowance, bonus
            );

            pd.display();
        }
        else if (role.equalsIgnoreCase("Manager")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();

            Manager m = new Manager(name, id, salary, allowance);

            m.display();
        }

        sc.close();
    }
}



