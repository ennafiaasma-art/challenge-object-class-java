public class movie {
    String title;
    int  rating;
    movie(String title,int rating){
        this.title=title;
        this.rating=rating;

    }
    void display(){
        if (rating>8){
            System.out.println("excelent");
        } else if (rating>5 && rating<8) {
            System.out.println("good");
            
        }else {System.out.println("poor");}


    }

}
