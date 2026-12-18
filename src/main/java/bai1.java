public class bai1 {

    public int tinhtong(int[] arr) {
        if (arr == null|| arr.length==0) {
            throw new IllegalArgumentException("mang 0 dc trống");
        }

        int tong = 0;
        for (int x: arr) {
            if(x > 1000 || x < 1){
                throw new IllegalArgumentException("mang 0 hop le");
            }
            tong+= x;
        }
       return tong;
    }
}
