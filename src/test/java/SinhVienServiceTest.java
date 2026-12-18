import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    public SinhVienService service;
    @BeforeEach
    public void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("SV01","Long",17,7f,2,"CNTT"));
    }

    public SinhVien dtb(float dtb){
        return new SinhVien("SV01","Long",17,dtb,2,"CNTT");
    }

    @Test
    public void Test_hople1(){
        boolean thucte = service.sua(dtb(5f));
        assertTrue(thucte);
        assertEquals(5f,service.timtheoma("SV01").getDtb());
    }
    @Test
    public void Test_hople2(){
        boolean thucte = service.sua(dtb(1f));
        assertTrue(thucte);
        assertEquals(1f,service.timtheoma("SV01").getDtb());
    }


    @Test
    public void Test_0hople3(){
        SinhVien s = new SinhVien("SV01","Long",17,-1f,2,"CNTT");
        assertThrows(IllegalArgumentException.class,()->service.them(s));
    }
    @Test
    public void Test_0hople4(){
        SinhVien s = new SinhVien(null,"Long",17,-1f,2,"CNTT");
        assertThrows(IllegalArgumentException.class,()->service.them(s));
    }

    @Test
    public void Test_0hople5(){
        SinhVien s = new SinhVien("","Long",17,-1f,2,"CNTT");
        assertThrows(IllegalArgumentException.class,()->service.them(s));
    }
}