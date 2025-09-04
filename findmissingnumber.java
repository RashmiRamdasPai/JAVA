class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int XOR1=0;
        int XOR2=0;
        for(int i=0;i<n;i++)
             XOR2=XOR2^nums[i];
        for(int i=0;i<=n;i++)
             XOR1=XOR1^(i);
        
        
      
        int answer=XOR1^XOR2;
        return answer;
    }
}
