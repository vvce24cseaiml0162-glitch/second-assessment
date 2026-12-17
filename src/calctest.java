public class calctest {
    public static void main(String[] args) {
        calc c = new calc();
        if (c.add(2, 3) != 5 || c.subtract(5, 3) != 2) {
            System.out.println("TEST FAILED!");
            System.exit(1);
        }
        System.out.println("ALL TESTS PASSED!");
    }
}
