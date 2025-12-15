import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("코팡에 오신 것을 환영합니다!");

        //상품 리스트 생성
        //상품 객체 생성
        //리스트에 담기
        //상품 목록 출력
        //옵션 출력
        CommerceSystem comSystem = new CommerceSystem();
        comSystem.start();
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
