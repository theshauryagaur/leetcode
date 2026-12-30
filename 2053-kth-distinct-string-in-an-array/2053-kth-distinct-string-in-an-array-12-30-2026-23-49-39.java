class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;

        Map<String, Integer> map = new LinkedHashMap<>();
        for(int i=0; i<n; i++){
            int x = map.getOrDefault(arr[i], 0) + 1;

            map.put(arr[i], x);
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if(entry.getValue() == 1) k--;
            if(k == 0) {
                return entry.getKey();
            }
        }
        return "";
    }
}