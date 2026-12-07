public class NhaVanTieuThuyet extends NhaVan {
    private String theLoai; // ví dụ: Lãng mạn, Giả tưởng, Lịch sử...
    private int soBoTieuThuyet;

    public NhaVanTieuThuyet(String maNV, String hoTen, String butDanh, int namSinh,
                            String theLoai, int soBoTieuThuyet) {
        super(maNV, hoTen, butDanh, namSinh); // Gọi constructor của lớp cha
        setTheLoai(theLoai);
        setSoBoTieuThuyet(soBoTieuThuyet);
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = kiemTraChuoiKhongRong(theLoai, "Thể loại");
    }

    public int getSoBoTieuThuyet() {
        return soBoTieuThuyet;
    }

    public void setSoBoTieuThuyet(int soBoTieuThuyet) {
        this.soBoTieuThuyet = kiemTraSoKhongAm(soBoTieuThuyet, "Số bộ tiểu thuyết");
    }

    // Ghi đè phương thức (Tính đa hình - Overriding) kèm xử lý ngoại lệ
    @Override
    public void sangTac() {
        try {
            if (theLoai == null || theLoai.trim().isEmpty()) {
                throw new IllegalStateException("Chưa xác định thể loại sáng tác!");
            }
            System.out.println("-> Nhà văn " + getButDanh()
                    + " đang xây dựng cốt truyện cho tiểu thuyết thể loại " + theLoai + ".");
        } catch (IllegalStateException e) {
            System.err.println("Lỗi khi sáng tác tiểu thuyết: " + e.getMessage());
        }
    }

    @Override
    public void gioiThieu() {
        try {
            super.gioiThieu();
            System.out.println("   Thể loại chính: " + theLoai + " | Đã phát hành: "
                    + soBoTieuThuyet + " bộ tiểu thuyết.");
        } catch (Exception e) {
            System.err.println("Lỗi khi giới thiệu nhà văn tiểu thuyết: " + e.getMessage());
        }
    }

    // Cài đặt phương thức từ IAction/NhaVan và Nạp chồng (Overloading)
    @Override
    public void xuatBan(String tenSach) {
        String tenHopLe = kiemTraChuoiKhongRong(tenSach, "Tên sách");
        System.out.println("Đã xuất bản tiểu thuyết: " + tenHopLe);
    }

    public void xuatBan(String tenSach, int soBanIn) {
        String tenHopLe = kiemTraChuoiKhongRong(tenSach, "Tên sách");
        if (soBanIn <= 0) {
            throw new IllegalArgumentException("Số bản in phải lớn hơn 0!");
        }
        System.out.println("Đã xuất bản tiểu thuyết: " + tenHopLe + " với số lượng " + soBanIn + " bản.");
    }
}
