import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//프로그램 진입점
//비즈니스 로직 처리
//Category, Customer, Product 정의는 짧게

public class Main {
    public static void main(String[] args) {
        //CommerceSystem으로 전달하는 입력값에 따라 (카테고리 1~4번, 0번 종료) 달라지도록
        CommerceSystem comSystem = new CommerceSystem();
        comSystem.start();
    }
}
