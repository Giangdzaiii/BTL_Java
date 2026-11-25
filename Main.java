import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Thiết lập mã hóa UTF-8 cho console để hiển thị đúng tiếng Việt
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        } catch (Exception ignored) {
        }

        System.out.println("=== QUẢN LÝ DANH SÁCH NHÀ VĂN ===");

        // Đa hình: Khởi tạo danh sách bằng kiểu lớp cha NhaVan
        List<NhaVan> danhSachNhaVan = new ArrayList<>();

        NhaVanTieuThuyet nv1 = new NhaVanTieuThuyet("NV01", "Nguyễn Nhật Ánh", "Nguyễn Nhật Ánh", 1955, "Tuổi học trò / Lãng mạn", 40);
        NhaTho nt1 = new NhaTho("NT02", "Nguyễn Duy Nhuệ", "Xuân Diệu", 1916, "Thơ tình / Thơ mới", 15);

        danhSachNhaVan.add(nv1);
        danhSachNhaVan.add(nt1);

        // Duyệt danh sách và thể hiện tính ĐA HÌNH
        for (NhaVan nv : danhSachNhaVan) {
            nv.gioiThieu();
            nv.sangTac(); // Gọi cùng một hàm nhưng mỗi đối tượng thực hiện khác nhau
            System.out.println("----------------------------------------");
        }

        // Kiểm tra tính nạp chồng (Overloading)
        System.out.println("=== KIỂM TRA OVERLOADING ===");
        nv1.xuatBan("Mắt Biếc");
        nv1.xuatBan("Tôi thấy hoa vàng trên cỏ xanh", 100000);
    }
}