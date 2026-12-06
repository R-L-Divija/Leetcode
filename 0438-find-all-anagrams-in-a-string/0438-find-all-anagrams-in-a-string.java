
class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        HashMap<String, ArrayList<Integer>> map = new HashMap<>();

        List<Integer> ans = new ArrayList<>();

        char c[] = p.toCharArray();
        Arrays.sort(c);

        String key = new String(c);

        map.put(key, new ArrayList<>());

        int e = p.length();

        if(s.length() < e) return ans;

        for(int i = 0; i <= s.length()-e; i++) {

            String s1 = s.substring(i, i+e);

            char c1[] = s1.toCharArray();
            Arrays.sort(c1);

            String s2 = new String(c1);

            if(map.containsKey(s2)) {
                map.get(key).add(i);
            }
        }

        return map.get(key);
    }
}
