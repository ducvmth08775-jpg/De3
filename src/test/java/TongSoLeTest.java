import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TongSoLeTest {
    private TongSoLe tsl;
    @BeforeEach
    void setUp(){
    tsl = new TongSoLe();
    }
    @Test
    public void Bien1(){
        assertEquals(1,tsl.tongSoLe(1));
    }
    @Test
    public void Bien2(){
        assertEquals(1,tsl.tongSoLe(2));
    }
    @Test
    public void Bien5(){
        assertEquals(9,tsl.tongSoLe(5));
    }
    @Test
    public void BienAm1(){
        assertThrows(IllegalArgumentException.class, ()->tsl.tongSoLe(-1));
    }
    @Test
    public void Bien501(){
        assertThrows(IllegalArgumentException.class, ()->tsl.tongSoLe(501));
    }
}