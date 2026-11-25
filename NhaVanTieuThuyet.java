public class NhaVanTieuThuyet extends NhaVan {
    private String theLoai; // ví dụ: Trinh thám, Lãng mạn, Giả tưởng...
    private int soBoTieuThuyet;

    public NhaVanTieuThuyet(String maNV, String hoTen, String butDanh, int namSinh, 
                             String theLoai, int soBoTieuThuyet) {
        super(maNV, hoTen, butDanh, namSinh); // Gọi constructor của lớp cha
        this.theLoai = theLoai;
        this.soBoTieuThuyet = soBoTieuThuyet;
    }

    public String getTheLoai() { return theLoai; }
    public int getSoBoTieuThuyet() { return soBoTieuThuyet; }

    // Ghi đè phương thức (Tính đa hình - Overriding)
    @Override
    public void sangTac() {
        System.out.println("-> Nhà văn " + getButDanh() + " đang xây dựng cốt truyện cho tiểu thuyết thể loại " + theLoai + ".");
    }

    @Override
    public void gioiThieu() {
        super.gioiThieu();
        System.out.println("   Thể loại chính: " + theLoai + " | Đã phát hành: " + soBoTieuThuyet + " bộ tiểu thuyết.");
    }

    // Nạp chồng phương thức (Tính đa hình - Overloading)
    public void xuatBan(String tenSach) {
        System.out.println("Đã xuất bản tiểu thuyết: " + tenSach);
    }

    public void xuatBan(String tenSach, int soBanIn) {
        System.out.println("Đã xuất bản tiểu thuyết: " + tenSach + " với số lượng " + soBanIn + " bản.");
    }
}