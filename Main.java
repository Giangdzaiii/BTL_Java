import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Thiết lập mã hóa UTF-8 cho console để hiển thị đúng tiếng Việt
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        } catch (Exception ignored) {
        }

        System.out.println("=== QUẢN LÝ DANH SÁCH NHÀ VĂN (INTERFACE & ABSTRACT) ===");

        // Đa hình: Khởi tạo danh sách theo kiểu giao diện IAction (hoặc lớp cha NhaVan)
        List<IAction> danhSachHanhDong = new ArrayList<>();

        NhaVanTieuThuyet nv1 = new NhaVanTieuThuyet(
                "NV01", "Nguyễn Nhật Ánh", "Nguyễn Nhật Ánh", 1955, "Tuổi học trò / Lãng mạn", 40);
        NhaVanTrinhTham nv2 = new NhaVanTrinhTham(
                "TT02", "Arthur Conan Doyle", "Conan Doyle", 1859, "Suy luận logic / Trinh thám cổ điển", 60);

        danhSachHanhDong.add(nv1);
        danhSachHanhDong.add(nv2);

        // Duyệt danh sách và thể hiện tính ĐA HÌNH qua giao diện IAction
        for (IAction hanhDong : danhSachHanhDong) {
            hanhDong.gioiThieu();
            hanhDong.sangTac();
            System.out.println("----------------------------------------");
        }

        // Kiểm tra tính nạp chồng (Overloading) & phương thức đặc thù
        System.out.println("=== KIỂM TRA XUẤT BẢN & PHƯƠNG THỨC RIÊNG ===");
        nv1.xuatBan("Mắt Biếc");
        nv1.xuatBan("Tôi thấy hoa vàng trên cỏ xanh", 100000);
        nv2.xuatBan("Sherlock Holmes - Chiếc nhẫn tình cờ");
        nv2.phanTichManhMoi("Dấu vân tay dính bùn bên cửa sổ thư phòng");

        // Kiểm tra xử lý ngoại lệ (Exception Handling)
        System.out.println("\n=== KIỂM TRA XỬ LÝ NGOẠI LỆ ===");
        try {
            new NhaVanTrinhTham("TT03", "Tác giả Lỗi", "Ẩn Danh", 2099, "Tâm lý tội phạm", 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ khởi tạo năm sinh: " + e.getMessage());
        }

        try {
            nv2.setSoVuAn(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ số vụ án âm: " + e.getMessage());
        }

        try {
            nv1.xuatBan("Kính Vạn Hoa", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ số bản in: " + e.getMessage());
        }

        try {
            nv2.phanTichManhMoi("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ manh mối rỗng: " + e.getMessage());
        }
    }
}
