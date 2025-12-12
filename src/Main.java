public class Main {
    public static void main(String[] args) {
        System.out.println("코팡에 오신 것을 환영합니다!");
        //여러 전자제품 출력
        //입력받은 숫자에 따라 다른 로직 실행(상품 정보 표시 로직 / 관리자 메뉴 로직 / 종료 로직)

        //상품 등록
        Product iphone = new Product("아이폰18", 1_800_000, "애플의 마지막 혁신", 100);
        System.out.println(iphone);

    }
}
