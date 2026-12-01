package drill;

public class IsPalindromeDrill01 {
    public boolean isPalindromeDrill01(String s){
        int leftIndex = 0;
        int rightIndex = s.length()-1;
        boolean result = true;

        while (leftIndex < rightIndex){


            if(Character.isLetterOrDigit(s.charAt(leftIndex))){

                if(Character.isLetterOrDigit(s.charAt(rightIndex))){
                    char letterA =Character.toLowerCase(s.charAt(leftIndex));
                    char letterB = Character.toLowerCase(s.charAt(rightIndex));
                    if(letterA != letterB){
                        result = false;
                        break;
                    }
                    leftIndex++;
                    rightIndex--;
                }
                else rightIndex--;
            }
            else leftIndex++;
        }
        return result;
    }
}
