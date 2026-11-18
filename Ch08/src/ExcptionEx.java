
public class ExcptionEx {

    public static void main(String[] args) {

        try {
            int dividend = 10;
            int divisor = 0;

            System.out.println(dividend / divisor);
            System.out.println("정상적으로 수행됨");

        } catch (ArithmeticException e) {
            System.out.println("0으로 나눈 예외가 발생함");
        }

        System.out.println("첫번째 예제 수행이 완료됨");


        try {
            int[] numbers = new int[2];

            numbers[0] = 1;
            numbers[1] = 2;
            numbers[3] = 3;

        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println(e.getMessage());
        }

        System.out.println("두번째 예제 수행이 완료됨");
    }
}
