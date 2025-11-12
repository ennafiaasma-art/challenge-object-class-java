public class bankAccount {
    int acountnumber;
    double blance;
    bankAccount(int acountnumber,double blance){
        this.acountnumber=acountnumber;
        this.blance=blance;

    }
    void  deposit(double mount){
        mount +=blance;
    }
    void withdraw(double amount){
        amount-=blance;
    }
    void displayBalance(){
        System.out.println(blance);

    }
}
