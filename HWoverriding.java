class parentmobile
{
    public void mobile(String rom,String ram,String color)
    {
        System.out.println(rom+" "+ram+" "+color);
    }
}
class childmobile extends parentmobile
{
    public void mobile(String name, String rom, String color)
    {
        System.out.println(rom+" "+color);
    }
}
public class HWoverriding
{
    public static void main(String[]args)
    {

       childmobile sc1=new childmobile();
       sc1.mobile("128gb","4gb","black");
    }
}
