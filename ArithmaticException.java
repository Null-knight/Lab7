//Write a Java program to handle an ArithmeticException using try, catch, and finally block.
class ArithmaticException {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int c = a / b;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught by try-catch-finally block");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
