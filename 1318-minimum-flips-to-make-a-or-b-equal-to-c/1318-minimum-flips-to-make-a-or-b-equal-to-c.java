class Solution {
    public int minFlips(int a, int b, int c) {
        int count=0;
        while(a!=0||b!=0||c!=0){
            int bitA=a%2;
            int bitB=b%2;
            int bitC=c%2;
            if(bitC==1){
                if(bitA==0&&bitB==0) count++;
            }
            else{
                if(bitA==1) count++;
                if(bitB==1) count++;
            }
            a>>=1;
            b>>=1;
            c>>=1;
        }
        return count;
    }
}