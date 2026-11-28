/**
 * Lớp con 1: ChalkBoard (Bảng phấn) kế thừa Board.
 */
public class ChalkBoard extends Board {
    private static final double PHU_PHI_HOP_PHAN = 50_000; // kèm hộp phấn

    private String chalkColor; // màu phấn

    // Constructor mặc định
    public ChalkBoard() {
        super("Bảng phấn", "Gỗ sơn xanh", 400_000, 1.2, 0.8);
        this.chalkColor = "Trắng";
    }

    // Constructor đầy đủ tham số
    public ChalkBoard(String name, String material, double price, double width, double height,
                      String chalkColor) {
        super(name, material, price, width, height); // gọi constructor lớp cha
        setChalkColor(chalkColor);
    }

    // ===== Getter / Setter =====
    public String getChalkColor() { return chalkColor; }
    public void setChalkColor(String chalkColor) { this.chalkColor = chalkColor; }

    // ===== Ghi đè (override) =====
    @Override
    public double calculatePrice() {
        return getPrice() + PHU_PHI_HOP_PHAN;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // in phần thông tin chung của lớp cha
        System.out.println("    -> Loại: Bảng phấn | Màu phấn: " + chalkColor);
    }
}
