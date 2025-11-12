public class Rectangle {
    double length;
    double width;
     Rectangle(double length,double width){
        this.length=length;
        this.width=width;

    }
public double calcultArea(){
         return length*width ;


}

void display(){
         System.out.println(calcultArea());
}
}
