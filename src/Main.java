public class Main {
    public static void main(String[] args) {
        Department dep = new Department("IT");
        Employee Ahmed = new Employee("Ahmed" , 5000 , "Manager");
        Employee Sara = new Employee("Sara" , 3000 , "Worker");
        dep.add(Ahmed);
        dep.add(Sara);
        dep.DisplayAll();
        Department dep2 = new Department("CS");
        Employee Alaa = new Employee("Alaa" , 15000 , "Worker");
        Employee Menna = new Employee("Menna" , 30000 , "Manager");
        dep2.add(Alaa);
        dep2.add(Menna);
        dep2.DisplayAll();


    }
}