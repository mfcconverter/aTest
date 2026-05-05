public class TesterUtility {
    public static void main(String[] args) {
        dork();
        sayHello("Alice");
        printSquaresOneToFive();
    }

    public static void dork(){
        System.out.println("Test 1");
    }

    public static void sayHello(String name) {
        System.out.println("Hello, " + name);
    }

    public static void printSquaresOneToFive() {
        for (int number = 1; number <= 5; number++) {
            int square = number * number;
            System.out.println(number + " squared is " + square);
        }
    }
}