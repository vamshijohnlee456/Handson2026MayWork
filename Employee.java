import java.util.ArrayList;
import java.util.List;

public class Employee {

    public void methodA(){
        System.out.println("printing the method A");
    }
    public static void main(String[] args) {
        
        System.out.println("hy welcome to back again to learning");

        List<EmployeeManagement> list = new ArrayList<>();

        EmployeeManagement emp = new EmployeeManagement(22, "vamshi", "Hyderabad", 20500, 28);
        EmployeeManagement emp2 = new EmployeeManagement(27, "krishna", "pune", 23400, 22);
                EmployeeManagement emp3 = new EmployeeManagement(24, "Jogn", "KOlkatta", 26500, 25);

                list.add(emp) ;    list.add(emp2) ;  list.add(emp3) ;
                list.stream().forEach(x->System.out.println(x.toString()));
                    list.stream().filter(x->x.getAge()>26).forEach(x->System.out.println(x.name));
            }
}
