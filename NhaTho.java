public class NhaTho extends NhaVan {
    private String theThoSoTruong; // ví dụ: Lục bát, Thơ tự do...
    private int soTapTho;

    public NhaTho(String maNV, String hoTen, String butDanh, int namSinh, 
                  String theThoSoTruong, int soTapTho) {
        super(maNV, hoTen, butDanh, namSinh);
        this.theThoSoTruong = theThoSoTruong;
        this.soTapTho = soTapTho;
    }

    public String getTheThoSoTruong() { return theThoSoTruong; }
    public int getSoTapTho() { return soTapTho; }

    // Ghi đè phương thức (Tính đa hình - Overriding)
    @Override
    public void sangTac() {
        System.out.println("-> Nhà thơ " + getButDanh() + " đang tìm cảm hứng sáng tác thơ theo thể " + theThoSoTruong + ".");
    }

    @Override
    public void gioiThieu() {
        super.gioiThieu();
        System.out.println("   Thể thơ sở trường: " + theThoSoTruong + " | Số tập thơ: " + soTapTho);
    }

    public void ngamTho(String baiTho) {
        System.out.println(getButDanh() + " đang ngâm bài thơ: \"" + baiTho + "\"");
    }
}