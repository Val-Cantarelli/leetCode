package drill;

public class ReverseNumberDrill {
    public int reverseNumberDrill(int num) {
        return helperReverseDrill(num, 0);

    }private int helperReverseDrill(int num, int reversed){
        if (num == 0) return reversed;
        int digit = num % 10;
        reversed = reversed * 10 + digit;
        return helperReverseDrill(num /10,reversed);
    }

    static void main() {
        int num = 123;
        ReverseNumberDrill solution = new ReverseNumberDrill();
        System.out.println(solution.reverseNumberDrill(num));
    }
}
