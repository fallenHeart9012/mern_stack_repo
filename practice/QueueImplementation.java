// class queue{
//     int arr[];
//     int size=0;
//     int front=0;
//     int rear=-1;
//     queue(){
//         arr = new int[5];
//     }
//     queue(int N){
//         arr = new int[N];
//     }
//     public int size(){
//         return size;
//     }
//     public boolean isEmpty(){
//         return size==0;
//     }
//     public boolean isfull(){
//         return size==arr.length;
//     }
//     public void enqueue(int x){
//         if(isfull()){
//             System.out.print("Queue is Full");
//             return;
//         }
//         rear = (rear+1)%arr.length;
//         arr[rear]=x;
//         size++;
//     }
//     public int front(){
//         if(isEmpty()){
//             System.out.print("Queue is full");
//             return -1;
//         }
//         return arr[front];
//     }
//     public int remove(){
//         if(isEmpty()){
//             System.out.print("Queue is Empty");
//             return -1;
//         }
//         int X = arr[front];
//         front = (front+1)%arr.length;
//         size--;
//         return X;
//     }
//     public void print(){
//         for(int i=0;i<size;i++){
//             System.out.print(arr[(front+i)%arr.length]+" ");
//         }
//         System.out.println();
//     }
// }
// public class QueueImplementation{
//     public static void main(String[] args) {
//         queue S1 = new queue(6);
//         S1.enqueue(10);
//         S1.enqueue(20);
//         S1.enqueue(30);
//         S1.enqueue(40);
//         S1.enqueue(50);
//         S1.enqueue(60);
//         S1.remove();
//         System.out.println(S1.isEmpty());
//         System.out.println(S1.front());
//         System.out.println(S1.isfull());
//         System.out.println(S1.size());
//         S1.print();
//     }
// }
//inbuild
import java.util.*;
public class QueueImplementation{
    public static void main(String[] args) {
        Queue<Integer> q1 = new LinkedList<>();
        q1.add(10);
        q1.add(20);
        q1.add(30);
        q1.offer(60);  //offer and add both are same thing
        System.out.println(q1);
        q1.poll();
        System.out.println(q1);
        q1.remove();
        System.out.println(q1);  //remove or poll bhi same cheez hai
    }
}