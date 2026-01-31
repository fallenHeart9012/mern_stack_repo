/*public class Main {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();int n=sc.nextInt();
        int [][]arr=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int largest=Integer.MIN_VALUE;
        int second_largest=Integer.MIN_VALUE;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]>largest){
                    second_largest=largest;
                    largest=arr[j][i];
                }else if(arr[i][j]>second_largest&&arr[i][j]!=largest){
                    second_largest  =arr[i][j];
                }
            }
        }System.out.println(second_largest);sc.close();
    }
}*/
//linear search(for sorted or unsorted)
/*public class Main {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                System.out.println("kuch to mil gaya");
            }
        }sc.close();
    }
}*/
//  binary search ONLY FOR sorted array
/*public class Main {
    public static int binarysearch(int []arr,int target){
        int left=0,right=arr.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                right=mid-1;
            }else if(arr[mid]<target){
                left=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int result=binarysearch(arr, target);
        if(result==-1){
            System.out.println("mammi kasam kuch bhi nhi mila");
        }else{
            System.out.println("kuch to mila hai");
        }
    }
}*/
/*time complexicity =log n(base 2) */
// sort
/*1 selection sort
2 bubble sort
3 insertion sort
* quiet
* merge
* heap
 */
//selection sort
/*
public class Main {
    public static void selection_sort(int []arr) {
        int n=arr.length;   
        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index=j;
                }
            }
            int temp=arr[min_index];
            arr[min_index]=arr[i];
            arr[i]=temp;
        }
    }
        public static void main(String []args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int []arr=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
        selection_sort(arr);
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}*/
//coin toss problem reursion + back tracking
/* 
public class Main{
    public static void coinchnage(int []coin,int total,int current,List<Integer>l){
        if(current==total){
            System.out.println(l);
            return;
        }
        if(current>total){
            return;
        }
        for(int i=0;i<coin.length;i++){
            l.add(coin[i]);
            coinchnage(coin, total, current+coin[i], l);
            l.remove(l.size()-1);//<---back track
        }
    }
    public static void main(String[] args) {
        int []coin={2,3,5};
        int total=8;
        int current=0;
        List<Integer>l= new ArrayList<>();
        coinchnage(coin, total, current,l);
    }
} */
// coin toss problem reursion + back tracking (remove duplicate or permutation)
/* 
public class Main{
    public static void coinchnage(int []coin,int total,int current,int start,List<Integer>l){
        if(current==total){
            System.out.println(l);
            return;
        }
        if(current>total){
            return;
        }
        for(int i=start;i<coin.length;i++){
            l.add(coin[i]);
            coinchnage(coin, total, current+coin[i],i, l);
            l.remove(l.size()-1);//<---back track
        }
    }
    public static void main(String[] args) {
        int []coin={2,3,5};
        int total=8;
        int current=0;
        int start=0;
        List<Integer>l= new ArrayList<>();
        coinchnage(coin, total, current,start,l);
    }
}*/
//linked list constructor
// class node{
//     int data;
//     node next;
//     node(int data){
//         this.data=data;
//         next=null;
//     }
// }
// public class Main{
//     public static void main(String []args){
//             node k1=new node(90);
//             node k2=new node(80);
//             node k3=new node(70);
//             node k4=new node(60);
//             node k5=new node(50);
//             k1.next=k2;
//             k2.next=k3;
//             k3.next=k4;
//             k4.next=k5;
//         while(k1!=null){
//                 System.out.println(k1.data+" ");
//                 k1=k1.next;
//         }
//     }
//}
//link list add at head and tail
// class linkedlist{
//     Node head;
//     Node tail;
//     int size;
//     class Node{
//     int data;
//     Node next;
//     public Node(int data){
//         this.data=data;
//         next=null;
//     }
//     }
//     public void addfrist(int element) {
// 		Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 			tail = newnode;
// 			size++;
// 		} else {
// 			newnode.next = head;
// 			head = newnode;
// 		    size++;
// 		}
// 	}
// 	public void addlast(int element) {
//         Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 		    tail = newnode;
// 			size++;
// 		} else {
// 		    tail.next = newnode;
// 	        tail = newnode;
// 			size++;
// 		}
// 	}
//     public void add_at_any_pos(int element,int pos){
//         if(pos==0){
//             addfrist(element);    
//         }else if(pos==size){
//             addlast(element);
//         }else{
//             Node newnode=new Node(element);
//             Node temp=head;
//             for(int i=0;i<pos-1;i++){
//                 temp = temp.next;
//             }
//             Node x=temp.next;
//             temp.next=newnode;
//             newnode.next=x;
//             size++;
//         }
//     }
// 	public void print(){
// 	    Node temp=head;
// 	    while(temp!=null){
// 	        System.out.print(temp.data+"->");
// 	        temp=temp.next;
// 	    }
// 	}
// }
// public class Main {
//     public static void main(String[] args) {
//        linkedlist j=new linkedlist();
//         j.addlast(10);
//         j.addlast(20);
//         j.addlast(30);
//         j.addfrist(1000);
//         j.add_at_any_pos(100,2);
//         j.print();
//     }
// }
// class linkedlist{
//     Node head;
//     Node tail;
//     int size;
//     class Node{
//     int data;
//     Node next;
//     public Node(int data){
//         this.data=data;
//         next=null;
//     }
//     }
//     public void addfrist(int element) {
// 		Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 			tail = newnode;
// 			size++;
// 		} else {
// 			newnode.next = head;
// 			head = newnode;
// 		    size++;
// 		}
// 	}
// 	public void addlast(int element) {
//         Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 		    tail = newnode;
// 			size++;
// 		} else {
// 		    tail.next = newnode;
// 	        tail = newnode;
// 			size++;
// 		}
// 	}
//     public void add_at_any_pos(int element,int pos){
//         if(pos==0){
//             addfrist(element);    
//         }else if(pos==size){
//             addlast(element);
//         }else{
//             Node newnode=new Node(element);
//             Node temp=head;
//             for(int i=0;i<pos-1;i++){
//                 temp = temp.next;
//             }
//             Node x=temp.next;
//             temp.next=newnode;
//             newnode.next=x;
//             size++;
//         }
//     }
// 	public void print(){
// 	    Node temp=head;
// 	    while(temp!=null){
// 	        System.out.print(temp.data+"->");
// 	        temp=temp.next;
// 	    }
// 	}
// }
// public class Main {
//     public static void main(String[] args) {
//        linkedlist j=new linkedlist();
//         j.addlast(10);
//         j.addlast(20);
//         j.addlast(30);
//         j.addfrist(1000);
//         j.add_at_any_pos(100,2);
//         j.print();
//     }
// }
// class linkedlist{
//     Node head;
//     Node tail;
//     int size;
//     class Node{
//     int data;
//     Node next;
//     Node prev;
//     public Node(int data){
//         this.data=data;
//         next=null;
//         prev=null;
//     }
//     }
//     public void addfrist(int element) {
// 		Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 			tail = newnode;
// 			size++;
// 		} else {
// 			newnode.next = head;
//             head.prev=newnode;
// 			head = newnode;
// 		    size++;
// 		}
// 	}
// 	public void addlast(int element) {
//         Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 		    tail = newnode;
// 			size++;
// 		} else {
// 		    tail.next = newnode;
//             newnode.prev=tail;
// 	        tail = newnode;
// 			size++;
// 		}
// 	}
//     public void add_at_any_pos(int element,int pos){
//         if(pos==0){
//             addfrist(element);    
//         }else if(pos==size){
//             addlast(element);
//         }else{
//             Node newnode=new Node(element);
//             Node temp=head;
//             for(int i=0;i<pos-1;i++){
//                 temp = temp.next;
//             }
//             Node x=temp.next;
//             temp.next=newnode;
//             newnode.prev=temp;
//             newnode.next=x;
//             x.prev=newnode;
//             size++;
//         }
//     }

// 	public void print(){
// 	    Node temp=head;
// 	    while(temp!=null){
// 	        System.out.print(temp.data+"->");
// 	        temp=temp.next;
// 	    }
// 	}
// }
// public class Main {
//     public static void main(String[] args) {
//        linkedlist j=new linkedlist();
//         j.addlast(10);
//         j.addlast(20);
// 		j.addlast(40);
//         j.addlast(50);
//         j.addfrist(1000);
//         j.add_at_any_pos(100,2);
// 		j.removefirst();
// 		j.removelast();
// 		j.remove_at_any_pos(2);
// 		j.print();
//     }
// }
// class linkedlist{
//     Node head;
//     Node tail;
//     int size;
//     class Node{
//     int data;
//     Node next;
// 	Node prev;
//     public Node(int data){
//         this.data=data;
//         next=null;
// 		prev=null;
//     }
//     }
//     public void addfrist(int element) {
// 		Node newnode = new Node(element);
// 		if (size == 0) {
// 			head = newnode;
// 			tail = newnode;
// 			size++;
// 		} else {
// 			newnode.next = head;
// 			head.prev=newnode;
// 			head = newnode;
// 		    size++;
// 		}
// 	}
// 	public void addlast(int element) {
// 		if (size == 0) {
// 			Node newnode = new Node(element);
// 			head = newnode;
// 		    tail = newnode;
// 			size++;
// 		} else {
// 			Node newnode = new Node(element);
// 		    tail.next = newnode;
// 			newnode.prev=tail;
// 	        tail = newnode;
// 			size++;
// 		}
// 	}
// 	public void add_at_any_pos(int element, int pos)  {
// 		if (pos == 0) {
// 			addfrist(element);
// 		} else if (pos == size) {
// 			addlast(element);
// 		} else {
// 			Node newnode = new Node(element);
// 		    Node temp = head;
// 		    for (int i = 0; i<pos-1; i++) {
// 			 temp = temp.next;
// 		     }
// 			Node x=temp.next;
// 			temp.next=newnode;
// 			newnode.prev=temp;
// 			newnode.next = x;
// 			x.prev=newnode;
// 		    size++;
// 		}
// 	}
// 	public void removefirst()  {
// 		if (head == null) {
// 			System.out.println("no element");
// 		}
// 		if (size == 1) {
// 			head = tail = null;
// 			size--;
// 			return;
// 		}
// 		Node temp = head;
// 		head = head.next;
// 		head.prev = null;
// 		size--;
// 	}
// 	public void removelast(){
// 		if (head == null) {
// 			System.out.println("no element");
// 		}
// 		if (size == 1) {
// 			removefirst();
// 		}
// 		Node temp = tail;
// 		tail = temp.prev;
// 		tail.next = null;
// 		size--;
// 	}
// 	public void remove_at_any_pos(int pos) {
// 		if (pos == 0) {
// 			   removefirst();
// 		} else if (pos== size - 1) {
// 			    removelast();
// 		} else {
// 			Node temp = head;
// 			for(int i=0;i<pos-1;i++){
// 				temp=temp.next;
// 			}
// 			Node x=temp.next.next;
// 			temp.next = x;
// 			x.prev=temp;
// 			size--;
// 		}
// 	}
// 	public void print(){
// 	    Node temp=head;
// 	    while(temp!=null){
// 	        System.out.print(temp.data+"->");
// 	        temp=temp.next;
// 	    }
// 	}
// 	public void printrev(){
// 	    Node temp=tail;
// 	    while(temp!=null){
// 	        System.out.print(temp.data+"<-");
// 	        temp=temp.prev;
// 	    }
// 	}
// }
// public class implement_linked_list {
//     public static void main(String[] args) {
//        linkedlist j=new linkedlist();
//         j.addlast(10);
//         j.addlast(20);
// 		j.addlast(40);
//         j.addlast(50);
//         j.addfrist(1000);
//         j.add_at_any_pos(100,2);
//         j.print();
// 		System.out.println();
// 		// j.printrev();
// 		// System.out.println();
// 		j.removefirst();
// 		j.removelast();
// 		j.remove_at_any_pos(2);
// 		j.print();
//     }
// }
/*
class stack{
    int []arr;
    int idx;

    stack(){
        arr=new int[5];
        idx=-1;
    }
    stack(int n){
        arr=new int[n];
        idx=-1;
    }
    public void push(int x){
        if(idx==arr.length-1){
            System.out.println("stack is full");
        }
        arr[idx+1]=x;
        idx++;
    }
    public int size(){
        return idx+1;
    }
    public boolean isEmpty(){
        return idx==-1;
    }
    public int peek(){
        if(isEmpty()){
            System.out.println("stack khali hai");
            return -1;
        }
        return arr[idx];
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("stack khali hai");
            return -1;
        }
        int x=arr[idx];
        idx--;
        return x;
    }
    public void print(){
        for(int i=0;i<=idx;i++){
            System.out.println(arr[i]);
        }
    }
    public class Main{
        public static void main(String[] args) {
            stack st=new stack();
            st.push(5);
            st.push(4);
            st.push(11);
            st.push(12);
            st.print();
            System.out.println(st.peek());
            System.out.println(st.pop());
            st.print();
        }
    }
}
*/