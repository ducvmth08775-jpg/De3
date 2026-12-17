public class TongSoLe {
    public int tongSoLe(int n){
        if(n<1||n>500){
            throw new IllegalArgumentException("n phai nam trong khoang 1-500");
        }
        int tong =0;
        for (int i=1;i<=n;i++){
            if(i%2!=0){
                tong+=i;
            }
        }
        return tong;
    }
}
