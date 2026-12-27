package javaKeyword;

public abstract class Computer {
    //Access modifier -pham vi truy cap
    //public - protected - default - private
    //private: bien/ham thi chi co class hien tai moi su dung dc
    private String ramName = "Mai";
    protected String hddName = "Hoang";
    String screenName ="1080";
    public String mouseName ="TWolf";

    //Biến - Variable/Properties
    //non-static
    String fullName;
    int size = 10;
    //static - truy cập trực tiếp từ tên lớp
    static String city ="Ha Noi";
    //final - k muốn gán lại dữ liệu
    final String add = "Phu Dien";

    //Method-Function
    //1. Ham non-static - ham k co tu khoa static

    //2. Ham static - goi ra su dung o pham vi lop
    public static void showHHD(){

    }
    //3. Ham final - k th override - k cho phep lop con viet lai ham nay
    public final void showSSD(){

    }
    //4. Ham abstract - bat buoc lop con phai viet lai
    public abstract void showWifi();

    //Interface - cho phep đa kế thừa 1 class có thể kế thừa n interface

}
