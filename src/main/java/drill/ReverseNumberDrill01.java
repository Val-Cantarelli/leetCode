package drill;

public class ReverseNumberDrill01 {
    public int reverseNumber(int num){
        return helperReverseNumberDrill01(num,0);
    }

    private int helperReverseNumberDrill01(int num, int reversed){
        if(num <= 9) return reversed+num;
        int digit = num % 10;
        reversed = (reversed + digit);

        return helperReverseNumberDrill01(num / 10, reversed *10);
    }

    static void main() {
        int num = 92;
        System.out.println(new ReverseNumberDrill01().reverseNumber(num));
    }
}
