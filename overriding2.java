class icicloan{
    public double interest()
    {
        return 9.5;
    }
}
class  vehicleloan extends icicloan{
    public double intrest(){
        return 7.5;
    }
}
class educationloan extends icicloan {
    public double intrest() {
        return 4.5;
    }
}
    class personloan  extends icicloan{
        public double intrest(){
            return 9.5;
        }
}
public class overriding2 {
        public static void main(String[]args){
            vehicleloan sc=new vehicleloan();
            System.out.println("intrest for vehicle loan"+sc.intrest());
            System.out.println("intrest for educationalloan"+sc.intrest());
        }
        }



