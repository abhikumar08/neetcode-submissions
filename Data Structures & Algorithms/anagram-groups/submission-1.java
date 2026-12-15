class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<List<String>>();
        int[] visited = new int[strs.length];
        for (int i=0;i<strs.length;i++) {
             List<String> group = new ArrayList<>();
             if (visited[i]==1) {
                 continue;
             }
             group.add(strs[i]);
             visited[i] = 1;
             for (int j=i+1;j<strs.length;j++) {
                 if (isAnagram(strs[i], strs[j]) && visited[j]==0) {
                     group.add(strs[j]);
                     visited[j] = 1;
                 }
             }
             list.add(group);
        }
        return list;
    }

    public boolean isAnagram(String str1, String str2){
        HashMap<Character, Integer> map = new HashMap<>();
        if (str1.length()!=str2.length()){
            return false;
        }
        for(int i=0;i<str1.length();i++){
            map.put(str1.charAt(i), map.getOrDefault(str1.charAt(i), 0)+1);
        }
        for(int i=0;i<str2.length();i++){
            map.put(str2.charAt(i), map.getOrDefault(str2.charAt(i), 0)-1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() != 0) {
                return false;
            }
        }
        return true;
    }
}
