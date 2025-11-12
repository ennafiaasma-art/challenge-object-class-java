public class produit {
    int id ;
    String name ;
    double price ;
    produit(int id , String name , double price){
        this.id = id;
        this.name=name;
        this.price=price;

    }
    void displayProduit(){
        System.out.println("id  :  "+id);
        System.out.println("name :  "+name);
        System.out.println("price :  "+price);
    }
}
