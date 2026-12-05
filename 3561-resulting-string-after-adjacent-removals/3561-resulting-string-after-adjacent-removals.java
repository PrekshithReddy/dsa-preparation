
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);

                if (Math.abs(ch - top) == 1 ||
                    Math.abs(ch - top) == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}
