class Solution {
    public long[] sumOfThree(long num) {

    long fir=(num/3)-4;
    long sec=(num/3)-3;
    long tir=(num/3)-2;

    long sum=fir+sec+tir;

    while(sum<num){
        fir++;
        sec++;
        tir++;
        sum=fir+sec+tir;
    }

    if(sum==num){
        return new long[] {fir,sec,tir};
    }

    return new long[] {};
        
    }
}