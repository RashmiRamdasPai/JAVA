import java.util.*;

class longestSubarray {
    public static int longestSubarray(int[] nums, int k) {
       int n=nums.length;
       int right=0,left=0;
       int maxlen=0;
       long sum=nums[0];
       while(right<n){
        while(left<=right && sum>k)
        {
            sum-=nums[left];
            left++;
        }
        if(sum==k)
         maxlen=Math.max(maxlen,right-left+1);
        right++;
        if(right<n) sum+=nums[right];
       }
       return maxlen;
    }


    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n=sc.nextInt();
        int[] nums=new int[n];
        System.out.println("\n Enter the array elements");
        for(int i=0;i<n;i++)
          nums[i]=sc.nextInt();
        System.out.println("Enter the expeceted sum");
        int k=sc.nextInt();
        int ans=longestSubarray(nums,k);
        System.out.println("The longest length of subarray with given sum is "+ans);

           
    }
}