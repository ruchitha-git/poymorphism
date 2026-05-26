class parent{
    public void demo1(){
        System.out.println("parent mobile");
    }
}
class child extends parent{
    public void demo1(){
        System.out.println("new mobile");
    }
}
public class overriding {
    public static void main(String[]args){
        child sc=new child();
        sc.demo1();
        parent sc1=new parent();
        sc1.demo1();
    }

}
