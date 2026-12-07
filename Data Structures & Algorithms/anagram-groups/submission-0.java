class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        for(String s : strs){
            int[] count = new int[26];
            for(int i=0;i<s.length();i++){
                count[s.charAt(i)-'a']++;
            }
            String key = Arrays.toString(count);
            List<String> l = new ArrayList<>();
            if(map.get(key)==null){
                map.put(key, l);
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
