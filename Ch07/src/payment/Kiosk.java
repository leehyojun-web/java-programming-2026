package payment;

import java.util.Scanner;

public class Kiosk {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 업캐스팅을 위한 부모 타입 변수
        Payment payment = null;

        System.out.println("===== 키오스크 결제 =====");
        System.out.println("1. 카드 결제");
        System.out.println("2. 현금 결제");
        System.out.print("결제 방법 선택: ");

        int choice = sc.nextInt();

        // 결제 방법 선택
        if (choice == 1) {
            payment = new Card();
        } else if (choice == 2) {
            payment = new CachPayment();
        } else {
            System.out.println("잘못된 선택입니다.");
            sc.close();
            return;
        }

        // 다형성
        payment.pay();

        sc.close();
    }
}
