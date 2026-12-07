public class Meal extends MenuItem {
    public Meal(String code, String name, double price, int stock) {
        super(code, name, "Meal", price, stock);
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }
}
