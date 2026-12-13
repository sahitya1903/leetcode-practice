class Solution {
    public int maximumSum(int[] nums) {
        List <Integer> l0=new ArrayList<>();
        List <Integer> l1=new ArrayList<>();
        List <Integer> l2=new ArrayList<>();
        for(int i : nums){
            if(i%3==0) l0.add(i);
            else if(i%3==1) l1.add(i);
            else l2.add(i);
        }

        Collections.sort(l0,Collections.reverseOrder());
        Collections.sort(l1,Collections.reverseOrder());
        Collections.sort(l2,Collections.reverseOrder());

        int res=0;
        if(l0.size()>=3){
            int temp=l0.get(0)+l0.get(1)+l0.get(2);
            res=Math.max(res,temp);
        }
        if(l1.size()>=3){
            int temp=l1.get(0)+l1.get(1)+l1.get(2);
            res=Math.max(res,temp);
        }
        if(l2.size()>=3){
            int temp=l2.get(0)+l2.get(1)+l2.get(2);
            res=Math.max(res,temp);
        }
        if(l0.size()>=1 && l1.size()>=1 && l2.size()>=1){
            int temp=l0.get(0)+l1.get(0)+l2.get(0);
            res=Math.max(res,temp);
        }
        return res;
    }
}
