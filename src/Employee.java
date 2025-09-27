public class Employee implements IDepartment{
    private String name;
    private double salary;
    private String position;
    public Employee(String name,double salary , String position){
     this.name=name;
     this.salary = salary;
     this.position = position;
    }
    @Override
    public void DisplayAll() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
        System.out.println("Employee Position: " + position);
        System.out.println();
    }
}
