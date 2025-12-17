import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//Main의 R&R
//프로그램 진입점
//CommerceSystem 인스턴스 생성
//사용자 메뉴 출력 및 입력 처리
//입력값을 CommerceSystem에 전달

public class Main {
    public static void main(String[] args) {
        //CommerceSystem으로 전달하는 입력값에 따라 (카테고리 1~4번, 0번 종료) 달라지도록
        CommerceSystem comSystem = new CommerceSystem();
        comSystem.start();
    }
}
