/**
 * Lớp cha: Board (Bảng).
 */
public class Board {
    private String name;      // tên bảng
    private String material;  // chất liệu
    private double price;     // giá gốc (VNĐ)
    private double width;     // chiều rộng (m)
    private double height;    // chiều cao (m)

    // Constructor mặc định
    public Board() {
        this("Bảng", "Gỗ", 500_000, 1.2, 0.8);
    }

    // Constructor đầy đủ tham số
    public Board(String name, String material, double price, double width, double height) {
        setName(name);
        setMaterial(material);
        setPrice(price);
        setWidth(width);
        setHeight(height);
    }

    // ===== Getter / Setter =====
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Tên bảng không được để trống");
        this.name = name;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Giá không được âm");
        this.price = price;
    }

    public double getWidth() { return width; }
    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("Chiều rộng phải lớn hơn 0");
        this.width = width;
    }

    public double getHeight() { return height; }
    public void setHeight(double height) {
        if (height <= 0) throw new IllegalArgumentException("Chiều cao phải lớn hơn 0");
        this.height = height;
    }

    // ===== Phương thức =====

    /** Giá bán: lớp cha bán đúng giá gốc, lớp con ghi đè để cộng phụ phí riêng. */
    public double calculatePrice() {
        return price;
    }

    /** In thông tin bảng. Lớp con ghi đè để in thêm thuộc tính riêng. */
    public void displayInfo() {
        System.out.printf("%s | Chất liệu: %s | Kích thước: %.1fm x %.1fm | Giá gốc: %,.0f VNĐ | Giá bán: %,.0f VNĐ%n",
                name, material, width, height, price, calculatePrice());
    }
}
