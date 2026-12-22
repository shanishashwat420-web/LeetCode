class Solution {
    public int smallestNumber(int n, int t) {
        for(int i =n;i<=100;i++){
            int temp =i;
            int temp2 =temp;
            int prod =1;
            while(temp!=0){
                int digit =temp%10;
                prod*=digit;
                temp/=10;
            }
            if(prod%t==0) return temp2;
        }
        return -1;
    }
}