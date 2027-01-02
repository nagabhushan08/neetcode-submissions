class Solution {
    public int[] productExceptSelf(int[] nums) {
        int leftproduct[]=new int[nums.length];
        int rightproduct[]=new int[nums.length];
        int productsum=1;
        for(int i=0;i<nums.length;i++){
            
            leftproduct[i]=productsum; 
            productsum *= nums[i];
        }
        productsum=1;
        for(int i=nums.length-1;i>=0;i--){
           rightproduct[i]=productsum; 
          
           productsum *= nums[i];
        }
        int res[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            res[i]=rightproduct[i]*leftproduct[i];
        }
        return res;
    }
}  
