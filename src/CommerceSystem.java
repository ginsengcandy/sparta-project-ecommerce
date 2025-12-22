import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
//전체 시스템 초기화
//카테고리, 고객 리스트 관리 : List<Category>, List<Customer>
//외부(Main)에서 만들어진 고객 정보, 제품 및 이를 감싸고 있는 카테고리 정보의 생성 과정을 알 필요가 없어야 한다(의존성 주입, 책임 분리 원칙)
//커머스 플랫폼의 상품을 관리하고 사용자 입력을 처리하는 클래스입니다.
//`Product`를 관리하는 리스트가 필드로 존재합니다.
//`main` 함수에서 관리하던 입력과 반복문 로직은 이제 `start` 함수를 만들어 관리합니다.
//`List<Product> products` 는 `CommerceSystem` 클래스 생성자를 통해 값을 할당합니다.
//  `CommerceSystem` 객체를 생성하고 사용하는 `main` 함수에서 객체를 생성할 때 값을 넘겨줍니다. -> 데이터는 외부(main)에서 만들어서 넣어주자.
public class CommerceSystem {
    private Customer customer;
    private List<Category> categoryList;
    private List<Product> cart;
    public CommerceSystem(Customer customer, List<Category> categoryList, List<Product> cart) {
        this.customer = customer;
        this.categoryList = categoryList;
        this.cart = cart;
    }
    public void start() {
        Scanner userChoice = new  Scanner(System.in); //start 함수가 종료될때까지 해당 객체 재사용
        while (true) {
            System.out.println("[실시간 커머스 플랫폼 메인]");

            //customer.displayInfo(); - 이름과 함께 환영 메시지 및 고객 등급 출력
            System.out.print("환영합니다, " + customer.getName() + "님. ");
            System.out.println("(현재 등급 : " + customer.getRank() + ")");

            printCategory(categoryList);
            if(!cart.isEmpty()) {
                printCartMenu();
            }

            //사용자 입력 받기
            boolean proceed = selectCategory(userChoice);
            if(!proceed)
                break;
        }
    }
    public void printCartMenu() {
        System.out.println("4. 장바구니 보기");
        System.out.println("5. 장바구니 비우기");
    }
    public void printCategory(List<Category> categoryList) {
        System.out.println("카테고리 또는 메뉴를 선택하세요");
        int i = 1;
        for(Category category:categoryList){
            System.out.println(i++ + ". " + category.getName());
        }
        System.out.println("0. 뒤로가기");
    }
    public boolean selectCategory(Scanner userChoice) {
        //입력값을 받고 값에 따라 다른 기능을 호출
        //입력값 == 0 : 종료
        //0 < 입력값 <= 카테고리 길이 : 카테고리 소환
        //카테고리 길이 < 입력값 <= 카테고리 길이 + 장바구니 관련 메뉴(우선 2로 지정) : 장바구니 관련 메뉴 실행
        try {
            int categoryChoice = userChoice.nextInt(); //InputMismatchException 발생 가능
            if (categoryChoice == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                return false; //종료 조건
            } else if (1 <= categoryChoice && categoryChoice <= categoryList.size()) { //카테고리 선택 및 상품 출력
                Category chosenCategory = categoryList.get(categoryChoice - 1);
                while (true) {
                    chosenCategory.printCategory(); //선택한 카테고리의 상품목록 출력
                    try{
                        int productChoice = userChoice.nextInt();
                        if (productChoice == 0) return false; //카테고리 선택 화면으로 이동
                        else if(1 <= productChoice && productChoice <= chosenCategory.getProductCount()){
                            Product chosenProduct = chosenCategory.getProductList().get(productChoice - 1);
                            while(true){
                                System.out.println("선택한 상품: " + chosenProduct+ "\n");
                                System.out.println("위 상품을 장바구니에 추가하시겠습니까?");
                                System.out.println("1. 확인" + "\t" + "2. 취소");
                                try {
                                    switch (userChoice.nextInt()) {
                                        case 1:
                                            cart.add(chosenProduct);
                                            System.out.println(chosenProduct.getName() + "(이)가 장바구니에 추가되었습니다.");
                                            break; //카테고리 선택 화면으로 재이동
                                        case 2:
                                            continue;//상품 선택 화면으로 재이동
                                        default:
                                            System.out.println("범위를 벗어난 입력입니다.");
                                            continue; //상품 선택 화면으로 재이동
                                    }
                                } catch (InputMismatchException e) {
                                    System.out.println("정수를 입력해주시기 바랍니다.");
                                    userChoice.nextLine(); //버퍼 초기화
                                    continue;
                                }
                                return true;
                            }
                        }
                        else{
                            System.out.println("상품 범위를 벗어났습니다."); //상품 선택 화면으로 다시 이동
                        }
                    } catch (InputMismatchException e){
                        System.out.println("정수를 입력해주시기 바랍니다.");
                        userChoice.nextLine(); //버퍼 초기화
                        // 상품 선택 화면으로 재이동
                    }
                }
            } else if (categoryList.size() < categoryChoice && categoryChoice<= categoryList.size() + 2) {
                if(cart.isEmpty()) {
                    System.out.println("잘못된 입력입니다.");
                    return true;
                } //장바구니가 비어있는지 확인하고 비어있으면 예외 발생, 비어있지 않으면 장바구니 관련 메서드를 실행하는 메서드
                switch(categoryChoice-categoryList.size()) {
                    //장바구니 1번 메뉴 : 장바구니 확인
                    case 1:
                        checkOut(cart);
                        break;
                    case 2:
                        cart.clear();
                        System.out.println("장바구니가 초기화되었습니다.");
                        break;
                }
                return true;
            }
            else {
                System.out.println("범위를 벗어난 입력입니다.");
                return true;
            }
        } catch (InputMismatchException e) {
            System.out.println("정수를 입력해주시기 바랍니다.");
            userChoice.nextLine(); //버퍼 초기화
            return true;
        }
    }
    public boolean checkOut(List<Product> cart) {
        Scanner userChoice = new  Scanner(System.in);
        System.out.println("[ 장바구니 내역 ]");
        int i = 1;
        int total = 0;
        for(Product product:cart){
            System.out.println(i + ". " + product);
            i++;
            total+=product.getPrice();
        }
        System.out.println("\n[ 총 주문 금액 ]");
        System.out.printf("%,d원\n", total);
        System.out.println("1. 주문 확정" + "\t" + "2. 메인으로 돌아가기");
        switch(userChoice.nextInt()) {
            case 1:
                System.out.printf("주문이 완료되었습니다! 총 금액 : %,d원", total);
                //재고 업데이트
                for(Product product:cart){
                    //카트에 있던 제품과 같은 제품을 categoryList 안에서 찾아서 재고숫자를 변경시켜줘야 함.
                    for(Category category:categoryList){//카테고리들을 순회하면서
                        for(Product stock:category.getProductList()){ //개별 품목들을 순회하면서
                            if(product.getName().equals(stock.getName())){ //카트에 담은 물건과 이름이 동일한 게 있으면
                                stock.shipInventory();
                            }
                        }
                    }
                    System.out.println(product.getName() + "재고가 " + (product.getInventory()+1) + "개 -> " + product.getInventory() + "개로 업데이트되었습니다.");
                    return true;
                }
            default:
                return true;
        }
    }
}
