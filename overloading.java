class abcd{
    public void abc(int a,int b){
        System.out.println(a+b);
    }
    public void abc(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
public class overloading {
    public static void main(String[]args){
        abcd sc=new abcd();
        sc.abc(2,4,9);
        sc.abc(6,9);
    }
}
