// public class leetcode{
//     public static void main(String[] args) {
//         int []nums1={1,2,3,0,0,0};
//         int []nums2={2,5,6};
//         int m=3;
//         int n=nums2.length;
//         mergeArrays(nums1,m,nums2,n);
//         for(int i=0;i<m+n;i++){
//             System.out.print(nums1[i]+" ");
//         }
//     }
//     public static  void mergeArrays(int[] nums1, int m, int[] nums2, int n) {
//             int i=m-1;
//             int j=n-1;
//             int k=m+n-1;
//             while(j>=0){
//                 if(i>=0&&nums1[i]>nums2[j]){
//                     nums1[k]=nums1[i];
//                     k--;i--;
//                 }else{
//                     nums1[k]=nums2[j];
//                     k--;j--;
//                 }
//             }
//     }
// }

// import java.util.*;
// public class leetcode {
//     public static void main(String[] args) {
//         int[] nums1 = {1, 2, 3, 0, 0, 0};
//         int[] nums2 = {2, 5, 6};
//         int m = 3; // Actual number of elements in nums1 (before merging)
//         int n = nums2.length; // Length of nums2
//         mergeArrays(nums1, m, nums2, n);
//         System.out.println(Arrays.toString(nums1));
//     }
//     public static void mergeArrays(int[] nums1, int m, int[] nums2, int n) {
//         int i = m - 1; // Last element in nums1 before merging
//         int j = n - 1; // Last element in nums2
//         int k = m + n - 1; // Last position in nums1
        
//         // Merge in reverse order
//         while (j >= 0) {
//             if (i >= 0 && nums1[i] > nums2[j]) {
//                 nums1[k] = nums1[i];
//                 i--;
//             } else {
//                 nums1[k] = nums2[j];
//                 j--;
//             }
//             k--;
//         }
//     }
// }
public class leetcode {
    public static void main(String[] args) {
        System.out.println("hello");
    }
}