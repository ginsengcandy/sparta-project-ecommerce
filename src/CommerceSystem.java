import java.util.ArrayList;
import java.util.List;

public class CommerceSystem {
    List<Product> products;
    public CommerceSystem() {
        //상품 리스트 생성
        products = new ArrayList<>();
        //상품 객체 생성
        Product product1 = new Product("Galaxy S25", 1_500_000, "최신형 핸드폰", 30);
        Product product2 = new Product("그대로 말랑고구마", 5000, "반려동물 간식", 3);
        Product product3 = new Product("고운발", 7000, "보습케어 제품", 5);
        Product product4 = new Product("찰떡아이스", 1200, "아이스크림 GOAT", 10);
        //리스트에 담기
        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
    }
    public void start(){
        //상품 목록 출력
        for(int i = 1;i<=products.size();i++){
            System.out.print(i+". ");
            System.out.println(products.get(i - 1));
        }
        //옵션 출력
        System.out.println("0. 프로그램 종료");
    }


}
