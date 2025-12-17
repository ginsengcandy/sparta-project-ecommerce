import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//상품 그룹 관리자
//카테고리 정보 관리
//해당 카테고리 내 상품 관리(추가, 삭제, 수정, 조회)
//카테고리별 상품 검색
//카테고리별 통계 (상품 수, 평균 가격 등)

//Product 클래스를 관리하는 클래스
public class Category {
    //속성
    private List<Product> electronics;
    private List<Product> foods;
    private List<Product> petItems;
    private List<Product> cosmetics;

    //생성자
    public Category() {
        //리스트 객체 생성
        this.electronics = new ArrayList<>();
        this.foods = new ArrayList<>();
        this.petItems = new ArrayList<>();
        this.cosmetics = new ArrayList<>();
        //상품 객체 생성, 각 리스트에 담기
        electronics.add(new Product("Electronics", "아이폰 20", 2_000_000, "최신형 핸드폰", 10));
        foods.add(new Product("Foods", "델몬트 오렌지", 1500, "100% 착즙주스", 100));
        petItems.add(new Product("PetItems", "츄르", 1000, "고양이가 좋아하는", 50));
        cosmetics.add(new Product("Cosmetics", "닥터지 수딩 토너", 15000, "수분 진정 토너", 30));
    }
    //기능
    public void addProduct(List<Product> list, Product product) {list.add(product);}
    public void removeProduct(List<Product> list, String productName) {
        list.removeIf(p -> p.getProductName().equals(productName));
    }

    public void getAllCategories(){
        System.out.println("1. 전자제품");
        System.out.println("2. 식품");
        System.out.println("3. 반려동물");
        System.out.println("4. 화장품");
        System.out.println("0. 프로그램 종료");
    }

    public void categoryChoice(int option){
        switch(option){ //나중에 상수로 변경
            case 0:
                System.out.println("프로그램을 종료합니다.");
                break;
            case 1:
                for(Product p : electronics){
                    System.out.println(p);
                }
                break;
            case 2:
                for(Product p : foods){
                    System.out.println(p);
                }
                break;
            case 3:
                for(Product p : petItems){
                    System.out.println(p);
                }
                break;
            case 4:
                for(Product p : cosmetics){
                    System.out.println(p);
                }
                break;
            default:
                System.out.println("잘못된 입력입니다.");
                break;
        }
        System.out.println("0 - 뒤로가기");
    }
}
