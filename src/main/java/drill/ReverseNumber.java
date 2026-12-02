package drill;

public class ReverseNumber {
    public int reverseNumber(int num) {
        return helperReverseNumber(num, 0);

    }

    private int helperReverseNumber(int num, int reversed) {
        if (num == 0) return reversed;
        if (num <= 9 && num >= 1) return reversed + num;
        reversed = (reversed + num % 10) * 10; // 30


        return helperReverseNumber(num / 10, reversed);

    }

    public static void main(String[] args) {
        int num = 123;
        ReverseNumber reverseNumber = new ReverseNumber();
        System.out.println(reverseNumber.reverseNumber(num));
    }
}
