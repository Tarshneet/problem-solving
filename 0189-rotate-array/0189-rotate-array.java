class Solution {
    public void rotate(int[] nums, int k) {

        int n=nums.length;
        k=k%n;
        int[] temp= new int[k];
        int j=0;

        for(int i=n-k;i<nums.length;i++)
        {
            temp[j]=nums[i];
            j++;
        } 
        

        for(int i=n-k-1;i>=0;i--)
        {
            nums[i+k]=nums[i];
        }

        for(int i=0;i<temp.length;i++)
        {
            nums[i]=temp[i];
        }
        
        
    }
}