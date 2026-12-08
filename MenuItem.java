public abstract class MenuItem {
    private String code;
    private String name;
    private String category;
    private double price;
    private int stock;

    public MenuItem(String code, String name, String category, double price, int stock) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public abstract double computePrice(int qty);

    public void displayInfo() {
        System.out.println(code + "  " + name + "  " + category + "  " + price + "  stock: " + stock);
    }

         public void setStock(int newStock) {
    this.stock = newStock;
    }
}
