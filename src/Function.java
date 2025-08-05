public interface Function {
    int oneMethod(int x);
}
class Calculate {
    public static void main(String[] args) {
        int a =5;
        Function ff =(int x)->x*x;
        int ans =ff.oneMethod(a);
        System.out.println(ans);
    }
}
