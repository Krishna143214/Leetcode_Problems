import java.util.ArrayList;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        ArrayList<Boolean> res=new ArrayList<>();


        int max=Integer.MIN_VALUE;


        for(int val:candies){
            max=Math.max(val,max);
        }

        for(int val:candies){
            if((val+extraCandies)>=max){
                res.add(true);
            }

            else{
                res.add(false);
            }
        }

        return res;
        
    }
}