class Solution {
    public String frequencySort(String s) {
        Map<Character , Integer> map = new  HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        String res = "";
        while(!map.isEmpty()){
            char maxChar = 0;
            int maxFreq = 0;

            for(Map.Entry<Character , Integer> entry : map.entrySet()){
                if(entry.getValue() > maxFreq){
                    maxFreq = entry.getValue();
                    maxChar = entry.getKey();
                }
            }
            for(int i = 0 ; i < maxFreq ; i++){
                res += maxChar;
            }
            map.remove(maxChar);
        }
        return res;
    }
}