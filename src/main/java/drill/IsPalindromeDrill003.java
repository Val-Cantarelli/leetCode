package drill;

public class IsPalindromeDrill003 {
    public boolean isPalindromeDrill003(String s) {
        return helperIsPalindromeDrill003(s, 0, s.length()-1);

    }

    private boolean helperIsPalindromeDrill003(String s, int start, int end){
        if(start >= end) return true; // se vazia ou se apenas 1 elemento
        if(s.charAt(start) != s.charAt(end))return  false;
        return helperIsPalindromeDrill003(s,start+1,end-1);
    }

    static void main() {
        String word = "";
        System.out.println(new IsPalindromeDrill003().isPalindromeDrill003(word));
    }
}
