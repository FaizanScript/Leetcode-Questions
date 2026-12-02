class Solution {
    public int countConsistentStrings(String allowed, String[] words) {

        Map<Character, Integer> x = new HashMap<>();
        for (int i = 0; i < allowed.length(); i++) {
            x.put(allowed.charAt(i), 1);
        }

        int cons = 0;
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                if (x.getOrDefault(words[i].charAt(j), 0) == 0) break;
                if (j == words[i].length() - 1) cons++;
            }
        }
        
        return cons;
        
    }
}