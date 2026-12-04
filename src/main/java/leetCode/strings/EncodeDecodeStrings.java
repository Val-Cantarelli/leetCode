package leetCode.strings;

import java.util.ArrayList;
import java.util.List;

public class EncodeDecodeStrings {
    public String encode(List<String> strs) {
        //key: size + # + string
        StringBuilder resultEncoded = new StringBuilder();
        for (String word:strs){
            resultEncoded.append(word.length()).append("#").append(word);
        }
        return resultEncoded.toString();

    }

    public List<String> decode(String str) {
        List<String> resultDecoded = new ArrayList<>();
        int i =0;
        while( i < str.length()) {
            StringBuilder num = new StringBuilder();
            while (str.charAt(i) != '#') {
                num.append(str.charAt(i));
                i++;
            }
            int size = Integer.parseInt(String.valueOf(num));

            String word = "";
            word = str.substring(i + 1, size + i + 1);
            resultDecoded.add(word);
            i = size + i + 1;

        }
        return resultDecoded;
    }
}
