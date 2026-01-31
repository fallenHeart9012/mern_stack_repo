// import java.util.*;
// public class binarytree {
//     class treenode{
//         int val;
//         Node left;
//         Node right;
//         treenode(int val){
//             this.val=val;
//         }
//     }
//     treenode root;
//     Scanner sc=new Scanner(System.in);
//     binarytree(){
//         root=createtree();
//     }
//     public treenode createtree(){
//         int x=sc.nextInt();
//         treenode newnode=new treenode(x);
//         boolean left=sc.nextBoolean();
//         if(left==true){
//             newnode.left=createtree();
//         }
//         boolean right=sc.nextBoolean();
//         if(right==true){
//             newnode.right=createtree();
//         }
//         return newnode;
//     }
//     public void inorder(){
//         inorderprint(root);
//     }
//     public int inorderprint(){
//         if(root==null){
//             return ;
//         }
//         l1.add(root.val);
//         Traversal(root.left,l1);
//         Traversal(root.right,l1);
//     }
//     public class BinaryTree{
//         public static void main(String[] args) {
            
//         }
//     }
// }
