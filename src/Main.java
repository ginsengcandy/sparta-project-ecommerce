import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//Main의 역할 : CommerceSystem이 데이터를 fetch하는 DB (DB가 없으므로, 각 클래스 생성자를 이용해 직접 생성하여 공급)
//Main CommerceSystem 객체에 전달하는 데이터
//1. 카테고리리스트(각 제품 카테고리 포함, 각 제품 카테고리는 각 제품 정보 포함)
//2. 사용자 정보(고객 또는 관리자) - 추후 로그인시스템 클래스로 구현 (LoginSystem)
//3. 카트 - 빈 리스트 List<Product> 전달
public class Main {
    public static void main(String[] args) {
        //상품 객체 생성 및 제네릭 리스트에 포장
        List<Product> electronics = List.of(
                new Product("GeForce RTX 5090",3_690_000, "지구 최강 그래픽카드", 3),
                new Product("GeForce RTX 5080", 1_890_000, "상급자용 그래픽카드", 10),
                new Product("GeForce RTX 5070 Ti",1_390_000, "중상급자용 그래픽카드", 15)
        );
        List<Product> garments = List.of(
                new Product("버버리 롱 헤링본 울 트렌치코트",5_050_000, "보온성과 고급스러움을 동시에", 7),
                new Product( "버버리 미드 렝스 캐시미어 트렌치코트",5_960_000, "극강의 부드러움과 우아한 광택", 6),
                new Product( "버버리 울 테일러드 코트",3_750_000, "비즈니스 룩부터 격식 있는 자리에 모두 어울리는 정석적인 코트", 5)
        );
        List<Product> foods = List.of(
                new Product("알마스 캐비어 30g",300_000, "세계에서 가장 비싼 음식", 6),
                new Product( "얼바니 화이트 알바 트러플",220_000, "최고급 이탈리안 트러플", 3),
                new Product("루지에 통 오리 푸아그라 180g",165_000, "프랑스의 대표적인 프리미엄 푸아그라 브랜드", 3)
        );
        //위에서 생성한 리스트를 카테고리 생성자에 넣어주기(이름, 리스트)
        Category category1 = new Category("electronics", electronics);
        Category category2 = new Category("garments", garments);
        Category category3 = new Category("foods", foods);
        //카테고리를 묶는 리스트 만들기 List<Category> categoryList
        List<Category> categoryList = List.of(category1, category2, category3);
        //고객 객체 생성
        Customer customer1 = new Customer("Paul", "abcabc@gmail.com", 1);
        //카트 객체 생성 및 주입
        List<Product> cart = new ArrayList<>();
        //카테고리, 제품, 카트 객체 주입 및 생성자 실행
        CommerceSystem comSystem = new CommerceSystem(customer1, categoryList, cart);
        comSystem.start();
    }
}
