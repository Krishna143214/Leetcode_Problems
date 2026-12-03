class Solution {

    static int comple(int a){

        String ori=Integer.toBinaryString(a);

        StringBuilder res=new StringBuilder();

        for(int i=0;i<ori.length();i++){
            if(ori.charAt(i)=='0'){
                res.append('1');
            }
            else{
                   res.append('0');  
            }
        }

        return Integer.parseInt(res.toString(),2);
    }
    public int bitwiseComplement(int n) {


        return comple(n);
        
    }
}