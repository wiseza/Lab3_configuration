public class Main {

    public static String convert(int n) {
        FizzBuzz fizzBuzz = new FizzBuzz();
        Fizz fizz = new Fizz();
        Buzz buzz = new Buzz();

        if (fizzBuzz.matches(n)) {
            return fizzBuzz.result();
        } else if (fizz.matches(n)) {
            return fizz.result();
        } else if (buzz.matches(n)) {
            return buzz.result();
        }
        return String.valueOf(n);
    }
    
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}
