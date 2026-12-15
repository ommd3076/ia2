public class AppTest {
    public static void main(String[] args) {
        int a = 10, b = 20, sum = a + b;
        System.out.println("Testing java application");
        System.out.println("Sum = " + sum);
        if (sum == 30) {
            System.out.println("Test passed.");
        } else {
            throw new RuntimeException("Test failed.");
        }
    }
}