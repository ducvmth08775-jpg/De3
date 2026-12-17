import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List <SanPham>dsSanPham = new ArrayList<>();
    public boolean themSanPham(SanPham sp){
        if(sp ==null){
            throw new IllegalArgumentException("Sp ko dc de trong");
        }
        if(sp.getMa()==null||sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Ma ko dc de trong");
        }
        if(sp.getSoLuong()<1||sp.getSoLuong()>200){
            throw new IllegalArgumentException("Số lượng phải trong khoảng 1-200");
        }
        for (SanPham item : dsSanPham){
            if(item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma da ton tai"+sp.getMa());
            }
        }
        dsSanPham.add(sp);
        return true;
    }
}
