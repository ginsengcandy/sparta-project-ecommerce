import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//전체 시스템 초기화
//카테고리, 고객 리스트 관리 : List<Category>, List<Customer>
//카테고리 객체를 생성하긴 하지만, 멤버로 가지고 있을 필요는 없다. 생성하고 필요한 함수에 전달해주기만 하면 된다.
//커머스 플랫폼의 상품을 관리하고 사용자 입력을 처리하는 클래스입니다.
//`Product`를 관리하는 리스트가 필드로 존재합니다.
//`main` 함수에서 관리하던 입력과 반복문 로직은 이제 `start` 함수를 만들어 관리합니다.
//`List<Product> products` 는 `CommerceSystem` 클래스 생성자를 통해 값을 할당합니다.
//  `CommerceSystem` 객체를 생성하고 사용하는 `main` 함수에서 객체를 생성할 때 값을 넘겨줍니다.
public class CommerceSystem {
    private Category electronics;
    private Category garments;
    private Category foods;
    Customer customer1;

    public CommerceSystem() {
        //카테고리 객체 생성
        electronics = new Category("Electronics");
        garments = new Category("Garments");
        foods = new Category("Food");
        //카테고리 내 리스트에 상품 등록
        electronics.addProduct(new Product("전자제품", "GeForce RTX 5090",
                3_690_000, "지구 최강 그래픽카드", 3));
        electronics.addProduct(new Product("전자제품", "GeForce RTX 5080",
                1_890_000, "상급자용 그래픽카드", 10));
        electronics.addProduct(new Product("전자제품", "GeForce RTX 5070 Ti",
                1_390_000, "중상급자용 그래픽카드", 15));
        garments.addProduct(new Product("의류", "버버리 롱 헤링본 울 트렌치코트",
                5_050_000, "보온성과 고급스러움을 동시에", 7));
        garments.addProduct(new Product("의류", "버버리 미드 렝스 캐시미어 트렌치코트",
                5_960_000, "극강의 부드러움과 우아한 광택", 6));
        garments.addProduct(new Product("의류", "버버리 울 테일러드 코트",
                3_750_000, "비즈니스 룩부터 격식 있는 자리에 모두 어울리는 정석적인 코트", 5));
        foods.addProduct(new Product("식품", "알마스 캐비어 30g",
                300_000, "세계에서 가장 비싼 음식", 6));
        foods.addProduct(new Product("식품", "얼바니 화이트 알바 트러플",
                220_000, "최고급 이탈리안 트러플", 3));
        foods.addProduct(new Product("식품", "루지에 통 오리 푸아그라 180g",
                165_000, "프랑스의 대표적인 프리미엄 푸아그라 브랜드", 3));
        //고객 객체 생성
        customer1 = new Customer("Paul", "abcabc@gmail.com", 1);
    }
    public void start() {
        while (true) {
            System.out.println("[실시간 커머스 플랫폼 메인]");
            //사용자 입력 받기
            boolean proceed = selectCategory();
            if(!proceed)
                break;
        }
    }
    public boolean selectCategory(){
        while(true) {
            try {
                //카테고리 리스트 출력
                Category.printCategoryList();
                //사용자 입력 대기
                System.out.println("원하시는 메뉴를 선택해주세요.");
                Scanner scanner = new Scanner(System.in);
                int categoryInput = scanner.nextInt();
                //종료 조건
                if(categoryInput == 0){
                    System.out.println("프로그램을 종료합니다");
                    return false;
                }
                //예외값
                if(categoryInput < 1 || categoryInput > Category.getCategorySize()){
                    throw new IllegalArgumentException();
                }
                //정상값
                switch(categoryInput){
                    case 1:
                        while(true){
                            electronics.printCategory();
                            try{
                                //제품 선택받기
                                int productInput =  scanner.nextInt();
                                //이전으로 돌아가기
                                if(productInput == 0)
                                    return true;
                                if(productInput < 1 || productInput > electronics.getProductCount()) throw new IllegalArgumentException();
                                //정상값 (카테고리 클래스에 접근하여 제품 정보 출력)
                                System.out.println("선택한 상품 " + electronics.getProduct(productInput-1));
                                return true;
                            } catch (IllegalArgumentException e) {
                                System.out.println("잘못된 입력입니다.");
                            }
                        }
                    case 2:
                        while(true){
                            garments.printCategory();
                            try{
                                //제품 선택받기
                                int productInput =  scanner.nextInt();
                                //이전으로 돌아가기
                                if(productInput == 0)
                                    return true;
                                if(productInput < 1 || productInput > garments.getProductCount()) throw new IllegalArgumentException();
                                //정상값 (카테고리 클래스에 접근하여 제품 정보 출력)
                                System.out.println("선택한 상품 " + garments.getProduct(productInput-1));
                                return true;
                            } catch (IllegalArgumentException e) {
                                System.out.println("잘못된 입력입니다.");
                            }
                        }
                    case 3:
                        while(true){
                            foods.printCategory();
                            try{
                                //제품 선택받기
                                int productInput =  scanner.nextInt();
                                //이전으로 돌아가기
                                if(productInput == 0)
                                    return true;
                                if(productInput < 1 || productInput > foods.getProductCount()) throw new IllegalArgumentException();
                                //정상값 (카테고리 클래스에 접근하여 제품 정보 출력)
                                System.out.println("선택한 상품 " + foods.getProduct(productInput-1));
                                return true;
                            } catch (Exception e) {
                                System.out.println("잘못된 입력입니다.");
                            }
                        }
                }
            } catch (Exception e) {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }
}
