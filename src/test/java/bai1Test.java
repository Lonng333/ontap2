import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class bai1Test {
    public bai1 bai1;
    @BeforeEach
    public void setBai1() {
        bai1 = new bai1();
    }

    @Test
    public void Hople_01(){
        int thucte = bai1.tinhtong(new int[]{1,2,3});
        assertEquals(6,thucte);
    }

    @Test
    public void Hople_02(){
        int thucte = bai1.tinhtong(new int[]{1});
        assertEquals(1,thucte);
    }

    @Test
    public void Hople_03(){
        int thucte = bai1.tinhtong(new int[]{999});
        assertEquals(999,thucte);
    }

    @Test
    public void Test0Hople_04(){
        assertThrows(IllegalArgumentException.class,()->bai1.tinhtong(new  int[]{1001}));
    }
    @Test
    public void Test0Hople_05(){
        assertThrows(IllegalArgumentException.class,()->bai1.tinhtong(new  int[]{-1}));
    }
}