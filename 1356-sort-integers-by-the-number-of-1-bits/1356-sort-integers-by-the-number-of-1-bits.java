import java.util.PriorityQueue;
class Solution {

    static int countb(String val){

        int c=0;

        for(int i=0;i<val.length();i++){
            if(val.charAt(i)=='1'){
                c++;
            }
            
        }
        return c;
    }
    public int[] sortByBits(int[] arr) {
        
        PriorityQueue<pair> order=new PriorityQueue<>(

(a,b)->{
    if(a.cbit!=b.cbit){
        return a.cbit-b.cbit;
    }
    return a.val-b.val;
}


        );


        for(int ite:arr){
int count=countb(Integer.toBinaryString(ite));

order.add(new pair(ite,count));

        }



        int res[]=new int[arr.length];
        int j=0;

        while(!order.isEmpty()){
            res[j]=order.poll().val;
            j++;
        }


        return res;


    }
}


class pair{
    int val;
    int cbit;

    pair(int a,int b){
        val=a;
        cbit=b;
    }
}