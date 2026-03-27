import java.util.Objects;

public class MenuItem {
    private String code;
    private String name;
    private double price;
    private String category;
    private static int productCount;

    public MenuItem(String code, String name, double price, String category) {
        MenuItem.productCount++;
        this.code = code;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public static int getProductCount() {
        return productCount;
    }

    @Override
    public String toString() {
        return "MenuItem: " +
                "code - " + code  +
                ", name - " + name +
                ", price - " + price +
                ", category - " + category;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof MenuItem menuItem)) return false;

        return code.equals(menuItem.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }
}
