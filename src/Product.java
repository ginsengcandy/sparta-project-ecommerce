//순수 데이터 객체
//개별 상품 정보 관리
//Getter & Setter를 통한 정보 제공/수정
//재고 증감 메서드
//상품 정보 유효성 검증(setter에서)

public class Product{
    //속성
    private String category;
    private String productName;//상품명
    private int price;//가격
    private String description;//설명
    private int inventory;//재고수량
    //생성자
    public Product(String category, String productName, int price, String description, int inventory) {
        this.category = category;
        this.productName = productName;
        this.price = price;
        this.description = description;
        this.inventory = inventory;
    }
    //기능
    public String getCategory(){
        return category;
    }
    public void setCategory(String newCategory){
        this.category = newCategory;
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getDescription() {

        return description;
    }
    public void setDescription(String description) {

        this.description = description;
    }
    public int getInventory() {
        return inventory;
    }
    public void setInventory(int inventory) {
        this.inventory = inventory;
    }
    @Override
    public String toString() {
        return "[카테고리] " + category + " | " + "[상품 정보] " + "상품명 : " +
                productName + " | " + "가격 : " + price + "원 | " + "설명 : " + description + " | " +
                "재고 : " + inventory + "개";
    }
}
