public class temperature {
    int celsius;
    temperature(int celcuis){
        this.celsius=celcuis;
    }
   public double toFahrenheit(){
        return(celsius * 9/5) + 32;
    }
 void display(){
        System.out.println(toFahrenheit());
 }
}
