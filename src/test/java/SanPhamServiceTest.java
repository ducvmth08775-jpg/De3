import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService service;
    @BeforeEach
    void setUp(){
        service = new SanPhamService();
    }
    @Test
    public void HL_Bien1(){
        SanPham sp = new SanPham("SP01", "Duc", 2,200000,1,"Hiem" );
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void HL_Bien2(){
        SanPham sp = new SanPham("SP01", "Duc", 2,200000,2,"Hiem" );
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void HL_Bien199(){
        SanPham sp = new SanPham("SP01", "Duc", 2,200000,199,"Hiem" );
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void HL_Bien200(){
        SanPham sp = new SanPham("SP01", "Duc", 2,200000,200,"Hiem" );
        assertTrue(service.themSanPham(sp));
    }
    @Test
    public void KHL_Bien201(){
        SanPham sp = new SanPham("SP01", "Duc", 2,200000,201,"Hiem" );
        assertThrows(IllegalArgumentException.class, ()->service.themSanPham(sp));
    }
}