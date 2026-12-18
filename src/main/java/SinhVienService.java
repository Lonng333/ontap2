import java.util.*;
public class SinhVienService {
    private final List<SinhVien> sv = new ArrayList<>();

    public List<SinhVien> getSv() {
        return sv;
    }
    public SinhVien timtheoma(String maSV){
        for (SinhVien s: sv) {
            if(s.getMaSV().equals(maSV)){
                return s;
            }
        }
        return null;
    }

    public void them(SinhVien s){
        validate(s);
        sv.add(s);
    }

    public boolean sua(SinhVien svnew){

        validate(svnew);
        if (svnew == null)
            throw new IllegalArgumentException("sv moi trống");
        SinhVien svcu = timtheoma(svnew.getMaSV());
        svcu.setMaSV(svnew.getMaSV());
        svcu.setTen(svnew.getTen());
        svcu.setTuoi(svnew.getTuoi());
        svcu.setChuyenNganh(svnew.getChuyenNganh());
        svcu.setKyHoc(svnew.getKyHoc());
        svcu.setDtb(svnew.getDtb());
        return true;
    }


    public void validate(SinhVien s){
        if (s == null)
            throw new IllegalArgumentException("sinh viên 0 đc trống");
        if (s.getMaSV() == null || s.getMaSV().trim().isEmpty())
            throw new IllegalArgumentException(" mã sinh viên 0 đc trống");
        if (s.getTen() == null || s.getTen().trim().isEmpty())
            throw new IllegalArgumentException("tên sinh viên 0 đc trống");
        if (s.getChuyenNganh() == null || s.getChuyenNganh().trim().isEmpty())
            throw new IllegalArgumentException("sinh viên 0 đc trống");
        if (s.getTuoi() < 0 )
            throw new IllegalArgumentException("tuổi sinh viên 0 bé hơn 0");
        if (s.getKyHoc() < 0 )
            throw new IllegalArgumentException("kỳ học sinh viên 0 bé hơn 0");
        if (s.getDtb() < 0f ||s.getDtb() > 10 )
            throw new IllegalArgumentException("dtb sinh viên 0 bé hơn 0");
    }
}
