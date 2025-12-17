import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//CommerceSystem R&R
//컨트롤러 & 파사드
//전체 시스템 초기화
//카테고리, 고객 리스트 관리 : List<Category>, List<Customer>
//고객 전체 관리
//카테고리 간 상품 검색 기능
//전체 상품 통계 (총 상품 수, 전체 카테고리 목록 등)

public class CommerceSystem {
    Category category;
    public CommerceSystem() {
        //상품 리스트 생성
        //상품 객체 생성
        //리스트에 담기
        category = new Category();
    }
    public void start(){
        while(true){
            System.out.println("[실시간 커머스 플랫폼 메인]");
            //상품 목록 출력
            category.getAllCategories();
            //입력 받기
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            category.categoryChoice(choice);
        }
    }
}
