import java.time.Year;

public abstract class NhaVan implements IAction {
    // Thuộc tính private (Tính đóng gói)
    private String maNV;
    private String hoTen;
    private String butDanh;
    private int namSinh;

    public NhaVan(String maNV, String hoTen, String butDanh, int namSinh) {
        this.maNV = kiemTraChuoiKhongRong(maNV, "Mã nhà văn");
        setHoTen(hoTen);
        setButDanh(butDanh);
        setNamSinh(namSinh);
    }

    // Phương thức tiện ích kiểm tra dữ liệu hợp lệ dùng chung cho lớp cha và lớp con
    protected static String kiemTraChuoiKhongRong(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new IllegalArgumentException(tenTruong + " không được để trống!");
        }
        return giaTri.trim();
    }

    protected static int kiemTraSoKhongAm(int giaTri, String tenTruong) {
        if (giaTri < 0) {
            throw new IllegalArgumentException(tenTruong + " không được nhỏ hơn 0!");
        }
        return giaTri;
    }

    // Getters & Setters (kèm kiểm tra ngoại lệ)
    public String getMaNV() {
        return maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = kiemTraChuoiKhongRong(hoTen, "Họ tên");
    }

    public String getButDanh() {
        return butDanh;
    }

    public void setButDanh(String butDanh) {
        this.butDanh = kiemTraChuoiKhongRong(butDanh, "Bút danh");
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        int namHienTai = Year.now().getValue();
        if (namSinh <= 0 || namSinh > namHienTai) {
            throw new IllegalArgumentException(
                    "Năm sinh không hợp lệ (phải từ 1 đến " + namHienTai + ")!");
        }
        this.namSinh = namSinh;
    }

    // Cài đặt phương thức từ giao diện IAction kèm xử lý ngoại lệ
    @Override
    public void gioiThieu() {
        try {
            if (hoTen == null || butDanh == null) {
                throw new IllegalStateException("Thông tin tác giả chưa đầy đủ!");
            }
            System.out.printf("Tác giả [%s]: %s (Bút danh: %s) - Năm sinh: %d\n",
                    maNV, hoTen, butDanh, namSinh);
        } catch (IllegalStateException e) {
            System.err.println("Lỗi khi giới thiệu tác giả: " + e.getMessage());
        }
    }

    // Phương thức trừu tượng (Tính trừu tượng - bắt buộc lớp con cài đặt)
    @Override
    public abstract void sangTac();

    @Override
    public abstract void xuatBan(String tenTacPham);
}
