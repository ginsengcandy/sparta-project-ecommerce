import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
//카테고리 정보 관리
//해당 카테고리 내 상품 관리(추가, 삭제, 수정, 조회)
//카테고리별 통계 (상품 수, 평균 가격 등)
//카테고리도 제품이 어떻게 만들어지는지는 알 필요가 없다(의존성 주입, 역할 분리)
//설명 : Product 클래스를 관리하는 클래스입니다.
//    전자제품, 의류, 식품 등 각 카테고리 내에 여러 `Product`를 만들어 줍니다.
//    `List<Product>` 은 `CommerceSystem` 클래스가 관리하기에 적절하지 않으므로 Category 클래스가 관리하도록 변경합니다.
//    여러 상품들을 포함하는 상위 개념 '전자제품' 같은 `카테고리 이름` 필드를 갖습니다.
//    카테고리 이름을 반환하는 메서드가 구현되어야 합니다.
//카테고리 객체가 만들어질 때 외부에서 List<Product>를 주입받자.

//Product 클래스를 관리하는 클래스
public class Category{
    //속성 - 외부에서 주입된 값을 복사함.
    private String name;
    private List<Product> productList;
    //생성자
    public Category(String name, List<Product> productList) {
        this.name = name;
        this.productList = productList;
    }
    //기능
    public boolean selectProduct(Scanner userChoice){
        try{
            int productChoice = userChoice.nextInt();
            if (productChoice == 0) return false; //카테고리 선택 화면으로 이동
            else if(1 <= productChoice && productChoice <= productList.size()){
                System.out.println("선택한 상품: " + productList.get(productChoice-1)+ "\n");
                return false; //카테고리 선택 화면으로 재이동
            }
            else{
                System.out.println("상품 범위를 벗어났습니다.");
                return true; //상품 선택 화면으로 다시 이동
            }
        } catch (InputMismatchException e){
            System.out.println("정수를 입력해주시기 바랍니다.");
            userChoice.nextLine(); //버퍼 초기화
            return true; //상품 선택 화면으로 재이동
        }
    }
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
}
