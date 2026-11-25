public abstract class NhaVan {
    // Thuộc tính private (Tính đóng gói)
    private String maNV;
    private String hoTen;
    private String butDanh;
    private int namSinh;

    public NhaVan(String maNV, String hoTen, String butDanh, int namSinh) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.butDanh = butDanh;
        this.namSinh = namSinh;
    }

    // Getters & Setters
    public String getMaNV() { return maNV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getButDanh() { return butDanh; }
    public void setButDanh(String butDanh) { this.butDanh = butDanh; }

    public int getNamSinh() { return namSinh; }
    public void setNamSinh(int namSinh) {
        if (namSinh > 0) {
            this.namSinh = namSinh;
        }
    }

    // Phương thức giới thiệu chung
    public void gioiThieu() {
        System.out.printf("Tác giả: %s (Bút danh: %s) - Năm sinh: %d\n", hoTen, butDanh, namSinh);
    }

    // Phương thức trừu tượng (Tính trừu tượng)
    public abstract void sangTac();
}