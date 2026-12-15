package drill;

import java.util.ArrayList;
import java.util.List;

public class EncodeDecodeDrill {
    public String encode(List<String> strs) {
        // string = strs[i].length + "#" + strs[i]
        StringBuilder finalString = new StringBuilder();
        for (String word:strs){
            finalString.append(word.length()).append("#").append(word);
        }
    return finalString.toString();
    }

    public List<String> decode(String str) {
        // capture the num up to #, then capture the word
        List<String> finalList = new ArrayList<>();
        int i =0;
        while ( i < str.length()){
            StringBuilder num = new StringBuilder();
            while (Character.isDigit(str.charAt(i))){
                num.append(str.charAt(i));
                i++;
            }
            int size = Integer.parseInt(num.toString());
            String currentWord = str.substring(i+1,(i+1+size));
            finalList.add(currentWord);
            i = i+1+size;
        }
        return finalList;

    }
}
