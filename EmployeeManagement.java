public class EmployeeManagement {
    int id;
    String name;
    String address;
    double salary;
    Long age;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public Long getAge() {
        return age;
    }
    public void setAge(Long age) {
        this.age = age;
    }
    public EmployeeManagement(int id, String name, String address, double salary, int age) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.age = (long) age;
    }
    @Override
    public String toString() {
        return "EmployeeManagement [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary
                + ", age=" + age + "]";
    }

    


}
