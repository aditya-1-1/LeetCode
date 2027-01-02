class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sec = -1;
        for(int i = 0;i< s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int n = c - '0';
                if(n>max){
                    sec = max;
                    max = n;
                }
                else if(n>sec && n != max){
                    sec = n;
                }
            }
        }
        return sec;
    }
}