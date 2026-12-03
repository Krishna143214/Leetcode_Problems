class Solution {
    public int romanToInt(String s) {
    int sum=0;

 for(int i=0;i<s.length();i++){
    int firval=0;
    if(s.charAt(i)=='I'){
        firval=1;
    }
    else if(s.charAt(i)=='V'){
        firval=5;
    }
    else if(s.charAt(i)=='X'){
        firval=10;
    }
    else if(s.charAt(i)=='L'){
        firval=50;
    }
    else if(s.charAt(i)=='C'){
        firval=100;
    }
    else if(s.charAt(i)=='D'){
        firval=500;
    }
    else if(s.charAt(i)=='M'){
        firval=1000;
    }
int sec=0;
    if(i<s.length()-1){
    

            if(s.charAt(i+1)=='I'){
        sec=1;
    }
    else if(s.charAt(i+1)=='V'){
        sec=5;
    }
    else if(s.charAt(i+1)=='X'){
        sec=10;
    }
    else if(s.charAt(i+1)=='L'){
        sec=50;
    }
    else if(s.charAt(i+1)=='C'){
        sec=100;
    }
    else if(s.charAt(i+1)=='D'){
        sec=500;
    }
    else if(s.charAt(i+1)=='M'){
        sec=1000;
    }

  

    }

      if(sec>firval){
        sum=sum-firval;
    }

    else{
        sum=sum+firval;
    }
 }
 return sum;

        
    }
}