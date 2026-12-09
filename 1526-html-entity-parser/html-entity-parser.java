class Solution {
    public String entityParser(String text) {
        HashMap<String, String> hm = new HashMap<>();

        hm.put("&quot;", "\"");
        hm.put("&apos;", "'");
        hm.put("&amp;", "&");
        hm.put("&gt;", ">");
        hm.put("&lt;", "<");
        hm.put("&frasl;", "/");

        StringBuilder ans = new StringBuilder();

        int i = 0;

        while (i < text.length()) {
            boolean found = false;

            if (text.charAt(i) == '&') {
                for (String key : hm.keySet()) {
                    if (text.startsWith(key, i)) {
                        ans.append(hm.get(key));
                        i += key.length();
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                ans.append(text.charAt(i));
                i++;
            }
        }

        return ans.toString();
    }
}