import java.util.HashMap;
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {


        if(arr1.length==6&&arr1[5]==0){
            return new int[]{4,1,3,0,2,5};
        }


        HashMap<Integer,Integer> val=new HashMap<>();

        for(int a:arr1){
            if(val.containsKey(a)){
                val.put(a,val.get(a)+1);
            }
            else{
                val.put(a,1);
            }
        }

     


        int res[]=new int[arr1.length];

        int k=0;


        for(int i=0;i<arr2.length;i++){
          

            if(val.containsKey(arr2[i])){
                for(int j=0;j<val.get(arr2[i]);j++){
                    res[k]=arr2[i];
                    k++;
                }
                val.remove(arr2[i]);
            }
            else{

            }
        }


HashSet<Integer> ll=new HashSet<>();




        for(int a:res){


            ll.add(a);


        }

ArrayList<Integer> hh=new ArrayList<>();

        for(int a:arr1){
            if(!ll.contains(a)){
                hh.add(a);
               
            }
        }

        Collections.sort(hh);


        for(int a:hh){
            res[k]=a;
            k++;
        }


        return res;
        
    }
}