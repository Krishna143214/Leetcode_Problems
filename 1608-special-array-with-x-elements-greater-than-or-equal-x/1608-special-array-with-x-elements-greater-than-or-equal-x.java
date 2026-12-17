class Solution {
    public int specialArray(int[] nums) {
int max=Integer.MIN_VALUE;

for(int a:nums){
    max=Math.max(max,a);
}

        int i=0;

        while(i<=max){
            int c=0;


            for(int a:nums){
                if(a>=i){
                    c++;
                }
            }

            if(c==i){
                return i;
            }
            i++;
        }

        return -1;
        
    }
}