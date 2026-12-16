public class ReturnType {
    
}
static int add(int a, int b) {   // int is the return type
    return a + b;
}

public static void main(String[] args) {
    int result = add(5, 3);      // the returned 8 is stored in result
    System.out.println(result);  // 8
}