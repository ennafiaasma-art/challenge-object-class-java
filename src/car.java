public class car {
    String brand;
    double model;
    int year;
    public car(String brand , double model , int year){
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
    public car(){
        this.brand="dacia";
        this.model=2020;
        this.year= 2019;


    }
    void display(){
        System.out.println("brand : "+brand);
        System.out.println("model : "+model);
        System.out.println("year : "+year);


    }
}
