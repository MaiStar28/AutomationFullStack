package javaBasic;

public class TopicConditionLoop {
    static void main(String[] args){
        String fullName = "Hoang Mai";
        //if
        if(fullName.equals("Hoang Mai")){
            System.out.println("Dung");
        }
        //if-else
        if(fullName.equals("Hoang Mai")){
            System.out.println("Dung");
        }else {
            System.out.println("Sai");
        }
        //if-else-if-else
        float point=5;
        if(point<5){
            System.out.println("Yeu");
        }else if (point>5 && point<7){
            System.out.println("Trung Binh");
        }else if (point>7 && point<9){
            System.out.println("Kha");
        }else {
            System.out.println("Gioi");
        }
        //switch-case
        String enviromentName = "QA";
        String url = null;
        switch (enviromentName){
            case "local":
                url = "https://localhost:8888";
                break;
            case "dev":
                url = "https://localhost:4564";
                break;
            case "tesst":
                url = "https://localhost:6557";
                break;
            default:
                throw  new RuntimeException("No data");
        }
        //for
        int number = 100;
        for (int i=0;i<number;i++){
            System.out.println("So thu" + i);
        }
    }
}
