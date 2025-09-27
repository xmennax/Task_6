import java.util.ArrayList;

public class Department implements IDepartment{
    private String depName;
    private ArrayList<IDepartment> dep = new ArrayList<>();
    public Department(String depName){
        this.depName= depName;
    }
    public void add(IDepartment department){
        dep.add(department);
    }
    public void remove(IDepartment department){
        dep.remove(department);
    }
    @Override
    public void DisplayAll() {
        System.out.println("Department Name: " + depName);
        System.out.println();
        for(IDepartment d : dep){
            d.DisplayAll();
        }
        System.out.println("================================");
    }
}
