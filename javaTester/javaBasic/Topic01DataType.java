package javaBasic;

import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.ArrayList;
import java.util.List;

public class Topic01DataType {
    //nguyên thuỷ (Primitive Type)
    //number
    //nguyên
    //byte/short/int/long
    byte bNumber = 10;
    short sNumber = 100;
    int iNumber = 1000;
    long lNumber = 10000;
    //thực
    //float/double
    float fNumber = 1.5f;
    double dNumber = 2.5d;

    //boolean
    //Boolean
    boolean ex = true;

    //Character
    //char
    char ec = 'm';

    //Tham chiếu (Reference  Type)
    //string/array/
    String studentAdd = "Thái Bình";
    String[] students = {"Mai","Hoàng"};
    List<String> studentNum  = new ArrayList<String>();
    FirefoxDriver firefoxDriver = new FirefoxDriver();
    //khai báo biến
    //1 - Access Modifier: public private protected default
    //2 - Data Type
    //3 - Variable Name: lower Camel Case
    //4 - Variable Value
    //= - gnas dữ liệu cho biến
    public String studentName = "Hoàng Mai";

}
