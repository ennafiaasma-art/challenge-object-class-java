public class book {
    String titre ;
    String author;
    double price;
    book(String titre,String author,double price){
        this.titre="harry poter";
        this.author="jonh kilbi";
        this.price=150;


    }
    void display(){
        System.out.println("titre  :  "+ titre );
        System.out.println("author  :  "+ author );
        System.out.println("price  :  "+ price );

    }
}
