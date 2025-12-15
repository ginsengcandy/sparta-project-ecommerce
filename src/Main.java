import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("코팡에 오신 것을 환영합니다!");
        //상품 리스트 생성
        List<Product> products = new ArrayList<>();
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
        //상품 목록 출력
        for(int i = 1;i<=products.size();i++){
            System.out.print(i+". ");
            System.out.println(products.get(i - 1));
        }
        //옵션 출력
        System.out.println("0. 프로그램 종료");
        //사용자 입력 받기
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        switch(input){
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println(input + "번 상품 선택");
                System.out.println("프로그램 종료");
                break;
            case 0 :
                System.out.println("프로그램 종료");
                break;
            default:
                System.out.println("잘못된 입력입니다.");
        }
    }
}
