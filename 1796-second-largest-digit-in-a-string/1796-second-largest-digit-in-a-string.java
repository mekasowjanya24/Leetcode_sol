class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int seclarge=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int x=ch-'0';
                if(largest<x){
                    seclarge=largest;
                    largest=x;
                }
                else if(x<largest && x>seclarge){
                    seclarge=x;
                }
            }
        }
        return seclarge;
    }
}