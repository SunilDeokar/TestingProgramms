import java.util.ArrayList;
import java.util.Arrays;

public class AnagramArrays {
    public static void main(String[] args) {
        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        ArrayList<ArrayList<String>> output = new ArrayList<>();
        boolean[] visited = new boolean[input.length];
        for (int i = 0; i < input.length; i++) {
            if (visited[i]) {
                continue;
            }
            ArrayList<String> group = new ArrayList<>();
            char[] word = input[i].toCharArray();
            Arrays.sort(word);
            group.add(input[i]);
            visited[i] = true;
            for (int j = i + 1; j < input.length; j++) {
                if (visited[j]) {
                    continue;
                }
                char[] word2 = input[j].toCharArray();
                Arrays.sort(word2);
                boolean isAnagram = true;
                for (int k = 0; k < word.length; k++) {
                    if (word[k] != word2[k]) {
                        isAnagram = false;
                        break;
                    }
                }
                if (isAnagram) {
                    group.add(input[j]);
                    visited[j] = true;
                }
            }
            output.add(group);
        }
        for (int i = 0; i < output.size(); i++) {
            System.out.println(output.get(i));
        }
    }
}
