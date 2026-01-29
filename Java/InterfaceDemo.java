import java.util.*;

interface Payment{
    void pay();
}
class UPipayment implements Payment {
    public void pay()
    {
        System.out.println("Payment done using UPI");
    }
}
public class InterfaceDemo {
  public static void main (String []args)
  {
    Payment p =new UPipayment();
    p.pay();

  }  
}
