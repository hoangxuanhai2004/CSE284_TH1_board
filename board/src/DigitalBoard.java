/**
 * Lớp con 3: DigitalBoard (Bảng điện tử) kế thừa Board.
 */
public class DigitalBoard extends Board {
    private static final double PHU_PHI_MOI_INCH = 200_000; // phụ phí màn hình theo inch

    private double screenSize; // kích thước màn hình (inch)

    // Constructor mặc định
    public DigitalBoard() {
        super("Bảng điện tử", "Kính cường lực", 15_000_000, 1.5, 0.9);
        this.screenSize = 65;
    }

    // Constructor đầy đủ tham số
    public DigitalBoard(String name, String material, double price, double width, double height,
                        double screenSize) {
        super(name, material, price, width, height); // gọi constructor lớp cha
        setScreenSize(screenSize);
    }

    // ===== Getter / Setter =====
    public double getScreenSize() { return screenSize; }
    public void setScreenSize(double screenSize) {
        if (screenSize <= 0) throw new IllegalArgumentException("Kích thước màn hình phải lớn hơn 0");
        this.screenSize = screenSize;
    }

    // ===== Ghi đè (override) =====
    @Override
    public double calculatePrice() {
        return getPrice() + screenSize * PHU_PHI_MOI_INCH;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("    -> Loại: Bảng điện tử | Màn hình: " + screenSize + " inch");
    }
}
