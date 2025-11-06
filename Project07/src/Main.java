public class Main {
    public static void main(String[] args){
        Employee employee = new Employee("Alice", 50000.0);
        Employee manager = new Manager("IT", "Bob", 80000.0);

        System.out.println(employee.getDetails());
        System.out.println(manager.getDetails());



    }
}
