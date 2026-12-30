class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> res=new HashMap<>();

        for(String s:strs){
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            String sortedString=new String(arr);
            res.putIfAbsent(sortedString,new ArrayList<>());
            res.get(sortedString).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
