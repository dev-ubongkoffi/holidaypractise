public class CountDivisibleNumbers {

    public static void main(String[] args) {

        int divideBy5 = 0;
        int divideBy7 = 0;

        for (int count = 1; count <= 100; count++) {

            if (count % 5 == 0) {
                divideBy5++;
            }

            if (count % 7 == 0) {
                divideBy7++;
            }
        }

        System.out.println("Numbers divisible by 5: " + divideBy5);
        System.out.println("Numbers divisible by 7: " + divideBy7);
    }
}
