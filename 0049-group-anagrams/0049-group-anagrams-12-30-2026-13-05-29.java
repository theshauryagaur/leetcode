class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;

        List<List<String>> ans = new ArrayList<>();
        HashMap<String, Integer> ind = new HashMap<>();

        for(int i=0; i<n; i++){
            String s = strs[i];

            char[] temp = s.toCharArray();
            Arrays.sort(temp);

            String t = new String(temp);
            
            // System.out.println(t);
            if(ind.containsKey(t)){
                ans.get(ind.get(t)).add(s);
            }
            else{
                int sz = ans.size();
                ind.put(t, sz);
                // System.out.println(sz);

                ans.add(new ArrayList<String>());
                ans.get(sz).add(s);
            }

        }
        return ans;
    }
}