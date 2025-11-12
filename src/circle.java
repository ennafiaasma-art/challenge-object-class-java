public class circle {
    double radius;
    circle(double radius){
        this.radius=radius;
    }
    public double getArea(){
        return Math.PI*radius*radius ;
    }
  public double   getCircumference(){
        return 2*Math.PI*radius;
  }
  void desplay(){
        System.out.println(getArea());
        System.out.println(getCircumference());
  }

}
