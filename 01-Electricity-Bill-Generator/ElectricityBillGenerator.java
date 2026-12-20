import java.util.*;

public class ElectricityBillGenerator {
    public static void main(String[] args) {
    Scanner sc1 = new Scanner(System.in);
    System.out.print("Enter electricity consumption(in units): ");
    int elec_cons = sc1.nextInt();
    int appl_rate = 0;
    int serv_charge = 0;
    int base_bill = 0;
    if(elec_cons >= 0)
    {
      if(elec_cons <= 100){
        appl_rate = 2;
      }
      else if(elec_cons <= 200){
        appl_rate = 3;
      }
      else if(elec_cons <= 300){
        appl_rate = 5;
      }
      else{
        appl_rate = 7;
      }
      base_bill = elec_cons*appl_rate;
      System.out.println("Rate applied to all units= Rs."+appl_rate);
      System.out.println("Base bill= "+base_bill);

     if(base_bill <= 1000){
        System.out.println("Sevice charges not applicable");
      }
      else{
        serv_charge = 50;
        System.out.println("Service charges= Rs."+serv_charge);
      }
      System.out.println("Final bill= "+(base_bill + serv_charge));
  }
  else
  {
      System.out.println("Invalid input");
  }
  sc1.close();
}
}
