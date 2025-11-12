public class employee {
    double salary;
    String name ;
    employee(double salary, String name  ){
        this.salary=salary;
        this.name=name;

    }
    public double annualSalary(){
        return salary*12 ;
    }
    void display(){
        System.out.println(annualSalary());
    }
}
