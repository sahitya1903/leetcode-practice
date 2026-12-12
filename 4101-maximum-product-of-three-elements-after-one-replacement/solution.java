class Solution {
    public long maxProduct(int[] nums) {
        long max=Long.MIN_VALUE;
        long max2=Long.MIN_VALUE;
        for(int i:nums){
            if(Math.abs(i)>max){
                max2=max;
                max=Math.abs(i);
            }else if(Math.abs(i)>max2){
                max2=Math.abs(i);
            }
        }
        return (100000*max*max2);
    }
}
