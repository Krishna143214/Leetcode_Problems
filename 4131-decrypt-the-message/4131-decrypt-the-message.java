
class Solution {
    public String decryptMessage(String s) {


        StringBuilder res=new StringBuilder();


        StringBuilder temp=new StringBuilder();


        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#'){
                i++;
                StringBuilder num=new StringBuilder();
                while(i<s.length()&&s.charAt(i)>='0'&&s.charAt(i)<='9'){
                    num.append(s.charAt(i));
                    i++;
                }
                i--;

                int val=Integer.parseInt(num.toString());

                val=val%26;


                for(int j=0;j<temp.length();j++){

                    if(temp.charAt(j)==' '){
                        res.append(' ');
                        continue;
                    }
                    int valpus=temp.charAt(j)-97;
                    valpus=((valpus-val+26)%26)+97;

                    char r=(char)(valpus);
                    res.append(r);
                }
                temp.setLength(0);

            }

            else{
                temp.append(s.charAt(i));
            }
        }


        return res.toString();

        
        
    }
}