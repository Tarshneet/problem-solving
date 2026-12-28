class Solution {
    public int thirdMax(int[] nums) {
        long largest=nums[0];
        long slargest=Long.MIN_VALUE;
        long tlargest=Long.MIN_VALUE;
        boolean found=false;

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>largest)
            {
                tlargest=slargest;
                slargest=largest;
                largest=nums[i];
                found=true;
            }

            else if(nums[i]<largest && nums[i]>slargest)
            {
                tlargest=slargest;
                slargest=nums[i];
                found=true;
            }

            else if(nums[i]<slargest && nums[i]>tlargest)
            {
                tlargest=nums[i];
            }
   
        }
        

        if(tlargest == Long.MIN_VALUE)
        {
            return (int) largest;
        }
        else
        {
            return  (int) tlargest;
        }

        
    }
}