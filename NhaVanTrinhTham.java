public class NhaVanTrinhTham extends NhaVan {
    private String phongCach; // ví dụ: Trinh thám cổ điển, Tâm lý tội phạm...
    private int soVuAn;       // số vụ án / tác phẩm trinh thám đã sáng tác

    public NhaVanTrinhTham(String maNV, String hoTen, String butDanh, int namSinh,
                           String phongCach, int soVuAn) {
        super(maNV, hoTen, butDanh, namSinh);
        setPhongCach(phongCach);
        setSoVuAn(soVuAn);
    }

    public String getPhongCach() {
        return phongCach;
    }

    public void setPhongCach(String phongCach) {
        this.phongCach = kiemTraChuoiKhongRong(phongCach, "Phong cách trinh thám");
    }

    public int getSoVuAn() {
        return soVuAn;
    }

    public void setSoVuAn(int soVuAn) {
        this.soVuAn = kiemTraSoKhongAm(soVuAn, "Số vụ án");
    }

    // Ghi đè phương thức (Tính đa hình - Overriding) kèm xử lý ngoại lệ
    @Override
    public void sangTac() {
        try {
            if (phongCach == null || phongCach.trim().isEmpty()) {
                throw new IllegalStateException("Chưa xác định phong cách trinh thám!");
            }
            System.out.println("-> Nhà văn trinh thám " + getButDanh()
                    + " đang xây dựng kịch bản phá án theo phong cách " + phongCach + ".");
        } catch (IllegalStateException e) {
            System.err.println("Lỗi khi sáng tác truyện trinh thám: " + e.getMessage());
        }
    }

    @Override
    public void gioiThieu() {
        try {
            super.gioiThieu();
            System.out.println("   Phong cách trinh thám: " + phongCach + " | Số vụ án đã viết: "
                    + soVuAn + " tác phẩm.");
        } catch (Exception e) {
            System.err.println("Lỗi khi giới thiệu nhà văn trinh thám: " + e.getMessage());
        }
    }

    @Override
    public void xuatBan(String tenTacPham) {
        String tenHopLe = kiemTraChuoiKhongRong(tenTacPham, "Tên tác phẩm trinh thám");
        System.out.println("Đã xuất bản tiểu thuyết trinh thám: " + tenHopLe
                + " (Phong cách: " + phongCach + ").");
    }

    // Phương thức đặc thù của nhà văn trinh thám
    public void phanTichManhMoi(String manhMoi) {
        String manhMoiHopLe = kiemTraChuoiKhongRong(manhMoi, "Manh mối");
        System.out.println(getButDanh() + " đang phân tích manh mối vụ án: \"" + manhMoiHopLe + "\"");
    }
}
