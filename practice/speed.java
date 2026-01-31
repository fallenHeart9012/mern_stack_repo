//    public static void main(String[] args) {
//         // first method(with extra space)
//         int nums[]={0,1,0,3,12};
//         int arr[]=nums;
//         int j=0;
//         for(int i=0;i<arr.length;i++){
//           if(arr[i]!=0){
//               nums[j]=arr[i];
//               j++;
//           }
//         }
//         for(;j<arr.length;j++){
//             nums[j]=0;
//         }
//         System.out.println(Arrays.toString(nums));
//         ///second method(without extra space)
//         // int j=0;
//         // for(int i=0;i<nums.length;i++){
//         //   if(nums[i]!=0){
//         //       int temp=nums[j];
//         //       nums[j]=nums[i];
//         //       nums[i]=temp;
//         //       j++;
//         //   }
//         // } 
//         //  System.out.println(Arrays.toString(nums));

//    } 
// }
class linklist{
  Node head;
  Node tail;
  int size;
  class Node{
    int data;
    Node next;
        public Node(int data) {
          this.data=data;
          next=null;
        }
  }
  public void addfrist(int item){
    Node newnode = new Node(item);
    if(size==0){
      head=newnode;
      tail=newnode;
      size++;
    }else{
      newnode.next=head;
      head =newnode;
      size++;
    }
  }
  public void addlast(int item){
    Node newnode = new Node(item);
    if(size==0){
      head=newnode;
      tail=newnode;
      size++;
    }else{
      tail.next=newnode;
      tail=newnode;
      size++;
    }
  }
  public void add_at_any_pos(int item,int pos){
    if(pos==0){
      addfrist(item);
    }else if(pos==size){
      addlast(item);
    }else{
      Node newnode = new Node(item);
      Node temp=head;
      for(int i=0;i<pos-1;i++){
        temp=temp.next;
      }
      Node x=temp.next;
      temp.next=newnode;
      newnode.next=x;
      size++;
    }
  }
  public void print(){
    Node temp =head;
    while(temp!=null){
      System.out.print(temp.data+"->");
      temp=temp.next;
    }
  }
}
public class speed{
  public static void main(String[] args) {
    linklist h=new linklist();
    h.addlast(10);
    h.addlast(20);
    h.addlast(30);
    h.addfrist(1000);
    h.add_at_any_pos(100,2);
    h.print();
}
}
