interface QueueImp1
{
    void insert(int val);
    void delete();
    void display();
}

class QueueDemo implements QueueImp1
{
    int arr[];
    int f;
    int r;
    int currSize;
    int cup;

    QueueDemo(){
        arr = new int[10];
        f = 0;
        r = -1;
        currSize = 0;
        cup = 10;
    }

    public void insert(int val)
    {
        if(currSize == cup)
        {
            System.out.println("Queue Overflow");
            return;
        }
        
        arr[++r] = val;
        currSize++;
    }

    public void delete(){
        if(currSize == 0){
            System.out.println("Queue Underflow");
            return;
        }
        f++;
        
    }

    public void display(){
        if(currSize == 0){
            System.out.println("Queue is empty");
        }
        else{
            for(int i=f;i<=r;i++){
                System.out.print(arr[i] + " -> ");
            }
            System.out.println();
        }
    }
}

public class lab5_1 {
    public static void main(String[] args) {

        QueueDemo q1 = new QueueDemo();

        q1.display();

        q1.insert(1);
        q1.insert(2);
        q1.insert(3);
        q1.insert(4);
        q1.insert(5);

        q1.display();

        q1.delete();
        q1.delete();
        

        q1.display();

        // to show exception handling 
        for(int i=0;i<10;i++){
            q1.insert(i);
        }

        for(int i=0;i<15;i++){
            q1.delete();
        }
    }
}