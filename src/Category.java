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
    private String name;
    private List<Product> productList;
    //클래스 속성
    private static List<Category> categoryList = new  ArrayList<>();
    //생성자
    public Category(String name) {
        this.name = name;
        productList = new ArrayList<>();
        categoryList.add(this);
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
    public void setName(String name) {
        this.name = name;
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
    public static int getCategorySize() {
        return categoryList.size();
    }
    public static List<Category> getCategoryList() {
        return categoryList;
    }
    public static void printCategoryList(){
        int index = 1;
        for(Category category : categoryList){
            System.out.println(index++ + ". " + category.getName());
        }
        System.out.println("0. 종료");
    }
}
