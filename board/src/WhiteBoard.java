/**
 * Lớp con 2: WhiteBoard (Bảng trắng) kế thừa Board.
 */
public class WhiteBoard extends Board {
    private static final double PHU_PHI_BUT_KHAN = 100_000; // kèm bút lông và khăn lau

    private String markerColor; // màu bút lông

    // Constructor mặc định
    public WhiteBoard() {
        super("Bảng trắng", "Mica", 700_000, 1.2, 0.8);
        this.markerColor = "Đen";
    }

    // Constructor đầy đủ tham số
    public WhiteBoard(String name, String material, double price, double width, double height,
                      String markerColor) {
        super(name, material, price, width, height); // gọi constructor lớp cha
        setMarkerColor(markerColor);
    }

    // ===== Getter / Setter =====
    public String getMarkerColor() { return markerColor; }
    public void setMarkerColor(String markerColor) { this.markerColor = markerColor; }

    // ===== Ghi đè (override) =====
    @Override
    public double calculatePrice() {
        return getPrice() + PHU_PHI_BUT_KHAN;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("    -> Loại: Bảng trắng | Màu bút: " + markerColor);
    }
}
