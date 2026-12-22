class Solution {
    public String addBinary(String a, String b) {
        char[] a1=a.toCharArray();
        char[] b1=b.toCharArray();
        StringBuilder res=new StringBuilder();
        int n1=a1.length-1,n2=b1.length-1,carry=0;
        while(n1>=0||n2>=0||carry>0){
            int sum=carry;
            if(n1>=0){
                sum+=a.charAt(n1)-'0';
                n1--;
            }
            if(n2>=0){
                sum+=b.charAt(n2)-'0';
                n2--;
            }
            res.append(sum%2);
            carry=sum/2;
        }
        return res.reverse().toString();
    }
}