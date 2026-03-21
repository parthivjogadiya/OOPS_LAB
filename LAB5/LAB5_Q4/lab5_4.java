class Fruits{
    String name;
    int quantity;
    double price;
    Fruits(String name,int quantity,double price){
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }
    void display(){
        if(quantity<0) System.out.println("incorrect data");
        else{
            System.out.println("The details of Fruits are below:");
            System.out.println("Name:"+name);
            if(quantity==1) System.out.println("This is a single Fruits");
            else System.out.println("These are fruits in a bunch");
            System.out.println("Price"+price);
        }
    }
};
public class lab5_4 {
    public static void main(String[] args) {
        Fruits f1=new Fruits("Apples", 5, 100);
        Fruits f2=new Fruits("Banana", 1, 5);
        f1.display();
        f2.display();
    }
}
