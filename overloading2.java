class loading{
    public void area(int side){
        System.out.println("area of square"+(side*side));
    }
    public void area(int length,int breadth){

        System.out.println("area of rectangle"+(length*breadth));
    }
    public void area(double radius){

        System.out.println("area of circle"+(3.14*radius*radius));
    }
}
public class overloading2 {
    public static void main(String[]args){
        loading sc=new loading();
        sc.area(4);
        sc.area(5,6);
        sc.area(3.14);
    }

}
