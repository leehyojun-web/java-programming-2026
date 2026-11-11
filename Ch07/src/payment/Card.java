
package payment;

public class Card extends Payment {

    @Override
    public void pay() {
        System.out.println("카드로 지불합니다.");
    }

}
