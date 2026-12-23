
class Employee {
    private String name;
    private String employeeId;
    private double basicSalary;

    public Employee(String name, String id, double salary) {
        this.name = name;
        this.employeeId = id;
        this.basicSalary = salary;
    }

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + (int)basicSalary);
    }
}

class Developer extends Employee {
    protected double technicalAllowance;

    public Developer(String name, String id,
                     double salary, double allowance) {
        super(name, id, salary);
        technicalAllowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + technicalAllowance;
    }
}

class JavaDeveloper extends Developer {
    private String skillLevel;
    private double javaBonus;

    public JavaDeveloper(String name, String id,
                         double salary, double allowance,
                         String skill, double bonus) {
        super(name, id, salary, allowance);
        skillLevel = skill;
        javaBonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + javaBonus;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role: Java Developer");
        System.out.println("Technical Allowance: " +
                           (int)technicalAllowance);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Java Bonus: " + (int)javaBonus);
        System.out.println("Total Salary: " +
                           (int)calculateSalary());
    }
}

class PythonDeveloper extends Developer {
    private double pythonBonus;

    public PythonDeveloper(String name, String id,
                           double salary, double allowance,
                           double bonus) {
        super(name, id, salary, allowance);
        pythonBonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + pythonBonus;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role: Python Developer");
        System.out.println("Technical Allowance: " +
                           (int)technicalAllowance);
        System.out.println("Python Bonus: " + (int)pythonBonus);
        System.out.println("Total Salary: " +
                           (int)calculateSalary());
    }
}

class Manager extends Employee {
    private double managementAllowance;

    public Manager(String name, String id,
                   double salary, double allowance) {
        super(name, id, salary);
        managementAllowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + managementAllowance;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role: Manager");
        System.out.println("Management Allowance: " +
                           (int)managementAllowance);
        System.out.println("Total Salary: " +
                           (int)calculateSalary());
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        String role = sc.nextLine();

        String name = sc.nextLine();
        String id = sc.nextLine();
        double salary = sc.nextDouble();

        Employee emp = null;

        if (role.equalsIgnoreCase("JavaDeveloper")) {

            double allowance = sc.nextDouble();
            String skill = sc.next();
            double bonus = sc.nextDouble();

            emp = new JavaDeveloper(
                name, id, salary, allowance, skill, bonus
            );

        } else if (role.equalsIgnoreCase("PythonDeveloper")) {

            double allowance = sc.nextDouble();
            double bonus = sc.nextDouble();

            emp = new PythonDeveloper(
                name, id, salary, allowance, bonus
            );

        } else if (role.equalsIgnoreCase("Developer")) {

            double allowance = sc.nextDouble();

            emp = new Developer(
                name, id, salary, allowance
            );

        } else if (role.equalsIgnoreCase("Manager")) {

            double allowance = sc.nextDouble();

            emp = new Manager(
                name, id, salary, allowance
            );
        }

        if (emp != null) {
            emp.display();
        }

        sc.close();
    }
}
