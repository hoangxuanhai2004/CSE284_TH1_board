/**
 * Chương trình chạy thử: Board, ChalkBoard, WhiteBoard, DigitalBoard.
 */
public class Main {
    public static void main(String[] args) {
        // Đa hình: mảng kiểu lớp cha chứa đối tượng của cả lớp cha và lớp con
        Board[] boards = {
                new Board(),
                new ChalkBoard("Bảng phấn lớp học", "Gỗ sơn xanh", 400_000, 1.2, 0.8, "Trắng"),
                new WhiteBoard("Bảng trắng phòng họp", "Mica", 700_000, 1.5, 1.0, "Xanh"),
                new DigitalBoard("Bảng tương tác", "Kính cường lực", 15_000_000, 1.5, 0.9, 75),
        };

        System.out.println("===== DANH SÁCH BẢNG =====");
        for (Board b : boards) {
            b.displayInfo(); // mỗi đối tượng tự gọi đúng displayInfo() và calculatePrice() của lớp mình
        }

        System.out.println();
        System.out.println("===== KHỞI TẠO MẶC ĐỊNH + DÙNG GETTER/SETTER =====");
        WhiteBoard wb = new WhiteBoard();      // constructor mặc định
        wb.setName("Bảng trắng mini");          // setter kế thừa từ lớp cha
        wb.setWidth(0.6);
        wb.setHeight(0.4);
        wb.setMarkerColor("Đỏ");                // setter của lớp con
        System.out.println("Tên: " + wb.getName() + " | Rộng: " + wb.getWidth()
                + "m | Cao: " + wb.getHeight() + "m | Màu bút: " + wb.getMarkerColor());

        System.out.println();
        System.out.println("===== KIỂM TRA DỮ LIỆU KHÔNG HỢP LỆ =====");
        try {
            wb.setPrice(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}
