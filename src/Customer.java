//고객 정보 관리
//장바구니 관리
//장바구니 총액 계산
//주문 처리
//설명 : 고객 정보를 관리하는 클래스입니다.
//클래스는 `고객명`, `이메일`, `등급` 필드를 갖습니다.

public class Customer {
    //속성
    private String name;
    private String email;
    private int rank;
    //생성자
    public Customer(String name, String email, int rank){
        this.name = name;
        this.email = email;
        this.rank = rank;
    }
    //기능
    public String getName(){return name;}
    public String getEmail(){return email;}
    public int getRank(){return rank;}
}
