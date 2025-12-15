import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommerceSystem {
    List<Product> products;
    Category category;
    public CommerceSystem() {
        //상품 리스트 생성
        //상품 객체 생성
        //리스트에 담기
        category = new Category();
    }
    public void start(){
        //상품 목록 출력
        category.getAllCategories();
        //종료 옵션 출력
        System.out.println("0. 프로그램 종료");
        //입력 받기
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        category.categoryChoice(choice);

    }


}
