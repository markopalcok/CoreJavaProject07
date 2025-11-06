public class Manager extends Employee{
    private String department;

    Manager(String department, String name, double salary){
        super(name, salary);
        this.department = department;

    }

    @Override
    public String getDetails(){
        return super.getDetails() + ", Department: " + department;
    }



}
