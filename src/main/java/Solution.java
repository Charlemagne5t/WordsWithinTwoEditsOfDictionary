import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> res = new ArrayList<>();
        for (String q : queries) {
            for (String d : dictionary) {
                if (q.length() == d.length()) {
                    int c = 0;
                    for (int i = 0; i < q.length(); i++) {
                        if (q.charAt(i) != d.charAt(i)) {
                            c++;
                            if (c > 2) {
                                break;
                            }
                        }

                    }
                    if (c < 3) {
                        res.add(q);
                        break;
                    }
                }
            }
        }

        return res;
    }
}