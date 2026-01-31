class node{
    int data;
    node next;
    node(int data){
        this.data=data;
        next=null;
    }
}
public class Node{
    public static void main(String []args){
            node k1=new node(90);
            node k2=new node(80);
            node k3=new node(70);
            node k4=new node(60);
            node k5=new node(50);
            k1.next=k2;
            k2.next=k3;
            k3.next=k4;
            k4.next=k5;
        while(k1!=null){
                System.out.println(k1.data+" ");
                k1=k1.next;
        }
    }
}
