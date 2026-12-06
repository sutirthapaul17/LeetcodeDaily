package Dec;


//Resulting string after adjacent removals(leetcode 3561)
public class Dec5 {

    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (!sb.isEmpty()) {
                int idx = sb.length() - 1;

                char last = sb.charAt(idx);
                int diff = Math.abs(last - ch);

                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(idx);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}
