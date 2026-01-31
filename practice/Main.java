
/*public class Main {
    public static void main(String[] args) {
        int []nums={4, 2, 5, 1, 6, 3};
        int max=nums[0];
        int min=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
            if(nums[i]<min){
                min=nums[i];
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
}*/
//rotate array
// import java.util.Arrays;
// public class Main{
//     public static void rotate(int[] nums, int k) {
//         int n = nums.length;
//         k = k % n; // Handle cases where k >= n
//         // Step 1: Reverse the entire array
//         reverse(nums, 0, n - 1);
//         // Step 2: Reverse the first k elements
//         reverse(nums, 0, k - 1);
//         // Step 3: Reverse the remaining elements
//         reverse(nums, k, n - 1);
//     }
//     private static void reverse(int[] nums, int start, int end) {
//         while (start < end) {
//             int temp = nums[start];
//             nums[start] = nums[end];
//             nums[end] = temp;
//             start++;
//             end--;
//         }
//     }
//     public static void main(String[] args) {
//         int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
//         int k1 = 3;
//         rotate(nums1, k1);
//         System.out.println("Output: " + Arrays.toString(nums1)); // [5,6,7,1,2,3,4]
//         int[] nums2 = {-1, -100, 3, 99};
//         int k2 = 2;
//         rotate(nums2, k2);
//         System.out.println("Output: " + Arrays.toString(nums2)); // [3,99,-1,-100]
//     }
// }
// 3 array reverse
//4 reverse integer
// public class Main{
//     public static int reverse(int x) {
//         long rev = 0; 
//         while (x != 0) {
//             rev = rev * 10 + x % 10;
//             x /= 10;
//         }
//         return (rev < Integer.MIN_VALUE || rev > Integer.MAX_VALUE) ? 0 : (int) rev;
//     }
//     public static void main(String[] args) {
//         System.out.println(reverse(123));   // Output: 321
//         System.out.println(reverse(-123));  // Output: -321
//         System.out.println(reverse(120));   // Output: 21
//     }
// }
//5 majorityn element
// class Main{
//     public static  void main(String []args){
//         int []nums = {3,2,3};
//         int candidate = nums[0];
//         int count = 1;
//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] == candidate) {
//                 count++;
//             } else {
//                 count--;
//                 if (count == 0) {
//                     candidate = nums[i];
//                     count = 1;
//                 }
//             }
//         }
//         System.out.println(candidate);
//     }
// }
// 6 check sorted
// public class Main{
//     public static  void main(String []args){
//         int []arr = {3,2,3};
//         for (int i = 1; i < arr.length; i++) {
//             if (arr[i] < arr[i - 1]) {
//                 System.out.println("false");
//             }
//         }
//         System.out.println("true");
//     }
// }
//7
// public class Main{
//     public static void main(String[] args) {
//         int []arr={12, 35, 1, 10, 34, 1};
//         int largest = Integer.MIN_VALUE;
//         int secondLargest = Integer.MIN_VALUE;
//         for (int num : arr) {
//             if (num > largest) {
//                 secondLargest = largest;
//                 largest = num;
//             } else if (num > secondLargest && num != largest) {
//                 secondLargest = num;
//             }
//         }
//         System.out.println(secondLargest);
//     }
// }
// 9 first last pos of target
// public class Main{
//     public static  void main(String []args){
//         int []nums= {5,7,7,8,8,10};
//         int target = 8;
//         int []ans={-1,-1};
//         for(int i=0;i<nums.length;i++){
//             if(target==nums[i]){
//                 ans[0]=nums[i];
//                 break;
//             }
//         }
//         for(int i=nums.length-1;i>=0;i--){
//             if(target==nums[i]){
//                 ans[1]=nums[i];
//                 break;
//             }
//         }
//         for(int i=0;i<ans.length;i++){
//             System.out.print(ans[i]+" ");
//         }
//     }
// }
//13 vowel count
// public class Main{
//     public static  void main(String []a
//     }
// }

// 16HARD Count Number of Homogenous Substrings
// public class Main{
//     public static  void main(String []args){
//         String s="abbcccaa";
//         int mod = 1000000007;
//         int ans=0;
//         for(int i=0;i<s.length();i++){
//             int count=0;
//             for(int j=i;j<s.length();j++){
//                 if(s.charAt(i)==s.charAt(j)){
//                     count++;
//                 }else{
//                     break;
//                 }
//             }
//         ans=(ans+count)%mod;
//         }
//         System.out.println(ans);
//     }
// }
// 19
/*public class Main{
    public static void main(String[] args) {
int minPrice = Integer.MAX_VALUE;
int maxProfit = 0;
int []prices = {7,1,5,3,6,4};
for (int price : prices) {
    if (price < minPrice) {
        minPrice = price;
    } else if (price - minPrice > maxProfit) {
        maxProfit = price - minPrice;
    }
}
System.out.println(maxProfit);
    }
}*/
//39 generate parenthesis
// class Main{
//     public void solve(List<String> ans, int open, int close, int n, String s){
//         if(open == n && close == n){
//             ans.add(s);
//             return;
//         }
//         if(open < n) solve(ans,open+1,close,n,s+"(");
//         if(close < open) solve(ans,open,close+1,n,s+")");
//     }
//     public List<String> generateParenthesis(int n) {
//         List<String> ans = new ArrayList<>();
//         int open = 0;
//         int close = 0;
//         String s = "";
//         solve(ans,open,close,n,s);
//         return ans;
//     }
// }
//44 add string
// class Main{
//     public String addStrings(String num1, String num2) {
//         String ans="";
//         int carry=0;
//         int i = num1.length()-1;
//         int j = num2.length()-1;
//         while(i >= 0 || j >= 0 || carry != 0){
//             int s = carry;
//             if(i >=0){
//                 s += num1.charAt(i)-'0';
//                 i--;
//             }
//             if(j >= 0 ){
//                 s += num2.charAt(j)-'0';
//                 j--;
//             }
//             ans = Integer.toString(s%10)+ans;
//             carry = s/10;
//         }
//         return ans;
//     }
// }
// public class Main{
//     public static void main(String[] args) {
//         int arr[] = {0,1,0,3,12};
//         int cr[] = new int[arr.length];
//         int idx=0;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]!=0){
//                 cr[idx]=arr[i];
//                 idx++;
//             }
//         }
//         for(int i=0;i<cr.length;i++){
//             System.out.print(cr[i]);
//         }
//     }
// }
// class queue{
//     int []arr;
//     int size;
//     int front=0;
//     int rear=-1;
//     public queue(){
//         arr=new int[5];
//     }
//     public queue(int n){
//         arr=new int[n];
//     }
//     public int size(){
//         return size;

//     }
//     public boolean isEmpty(){
//         return size==0;
//     }
//     public boolean isFull(){
//         return size==arr.length;
//     }
//     public void Enqueue(int x){ //Enqueue/add/offer
//         if(isFull()){
//             System.out.println("queue is full");
//             return;
//         }
//         rear=(rear+1)%arr.length;
//         arr[rear]=x;
//         size++;
//     }
//     public int front(){
//         if(isEmpty()){
//             System.out.println("queue is Empty");
//             return -1;
//         }
//         return arr[front];
//     }
//     public int poll(){//remove/poll
//         if (isEmpty()) {
//             System.out.println("queue is empty");
//             return -1;
//         }
//         int x=arr[front];
//         front=(front+1)%arr.length;
//         size--;
//         return x;
//     }
//     public void print(){
//         for(int i=0;i<size;i++){
//             System.out.println(arr[(front+i)%arr.length]);
//         }
//         System.out.println();
//     }
// }
// public class Main{
//     public static void main(String[] args) {
//         queue q = new queue();
//         q.Enqueue(10);
//         q.Enqueue(20);
//         q.Enqueue(30);
//         q.Enqueue(40);
//         q.poll();
//         q.front();
//         //q.rear();
//         q.print();
//     }
// }
