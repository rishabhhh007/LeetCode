class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> count = new LinkedHashMap<>();
        for (String s : arr) {
            count.put(s, count.getOrDefault(s, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : count.entrySet()) {
            if (entry.getValue() == 1) {
                k--;
                if (k == 0) {
                    return entry.getKey();
                }
            }
        }

        return "";
    }
}