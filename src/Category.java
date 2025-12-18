import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//상품 그룹 관리자
//카테고리 정보 관리
//해당 카테고리 내 상품 관리(추가, 삭제, 수정, 조회)
//카테고리별 상품 검색
//카테고리별 통계 (상품 수, 평균 가격 등)
//설명 : Product 클래스를 관리하는 클래스입니다.
//    전자제품, 의류, 식품 등 각 카테고리 내에 여러 `Product`를 만들어 줍니다.
//    `List<Product>` 은 `CommerceSystem` 클래스가 관리하기에 적절하지 않으므로 Category 클래스가 관리하도록 변경합니다.
//    여러 상품들을 포함하는 상위 개념 '전자제품' 같은 `카테고리 이름` 필드를 갖습니다.
//    카테고리 이름을 반환하는 메서드가 구현되어야 합니다.

//Product 클래스를 관리하는 클래스
public class Category {
    //속성
    private String name;
    private List<Product> productList;
    //클래스 속성
    private static int categoryCount = 0;
    //생성자
    public Category(String name) {
        this.name = name;
        productList = new ArrayList<>();
        categoryCount++;
    }
    //기능
    public Product getProduct(int index) {
        return productList.get(index);
    }
    public void addProduct(Product product) {
        productList.add(product);
    }
    public String getName() {
        return name;
    }
    public List<Product> getProductList() {
        return productList;
    }
    public int getProductCount(){
        return productList.size();
    }
    public void printCategory(){
        System.out.println("제품 또는 메뉴를 선택하세요");
        int i = 1;
        for(Product product:productList){
            System.out.println(i++ + ". " + product);
        }
        System.out.println("0. 뒤로가기");
    }
    //클래스 메서드
    public static int getCategoryCount(){
        return categoryCount;
    }
}
