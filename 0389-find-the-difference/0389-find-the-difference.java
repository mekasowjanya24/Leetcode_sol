class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        int i=0;
       while(i<t.length()){
        char c = t.charAt(i);
         if (map.getOrDefault(c, 0) == 0)
        return c;
         map.put(c, map.get(c) - 1);
          i++;
        }

        return ' ';
    }
}