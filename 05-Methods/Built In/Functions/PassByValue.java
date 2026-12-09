public class PassByValue {
    public static void change(int x){
        x = 10;
    }
    public  static void main(String[] args){
        
        int x = 4;
        System.out.println(x);
        change(x);
        System.out.println(x);
}
}