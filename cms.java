import java.util.*;
public class cms
{    
    static Scanner sc=new Scanner(System.in);
    static String name, addr, phno;
    void mainmenu()//The main menu of the system
    {
        System.out.println("-----------------------------------------------------");
        System.out.println("\t\tMAIN MENU");
        System.out.println("-----------------------------------------------------");
        System.out.println("[1]: Order");
        System.out.println("[2]: View Bill");
        System.out.println("[3]: Exit");
        System.out.println("-----------------------------------------------------");
        System.out.print("Enter your Choice: ");
    }
    void dishes()//Names of the dishes
    {
        System.out.println("-----------------------------------------------------");
        System.out.println("\t\tORDER MENU");
        System.out.println("-----------------------------------------------------");
        System.out.println("Dishes: \t\t\tPrice/plate");
        System.out.println("-----------------------------------------------------");
        System.out.println("[1]: Biryani\t\t\t150");
        System.out.println("[2]: Chicken Chilli\t\t95");
        System.out.println("[3]: Fried Rice\t\t\t100");
        System.out.println("[4]: Back to Main Menu");
        System.out.println("-----------------------------------------------------");
        System.out.print("Enter your choice: ");
    }
    void custDetails()//Function to accept customer details
    {   
        System.out.println("-----------------------------------------------------");
        System.out.println("\t\tWelcome to the Canteen");
        System.out.println("-----------------------------------------------------");
        System.out.println("Please: ");
        System.out.print("Enter your name: ");
        name=sc.nextLine();
        System.out.print("Enter your address: ");
        addr=sc.nextLine();
        System.out.print("Enter your Phone number: ");
        phno=sc.nextLine();        
    }
    public static void main(String[]args)
    {
        int cho,cho1,cnt,qt,amt1,amt2,amt3,total;
        cnt=1;
        total=0;
        qt=0;
        amt1=0;amt2=0;amt3=0;
        cms obj=new cms();
        obj.custDetails();
        obj.mainmenu();
        while(cnt!=0)
        {
            cho=sc.nextInt();
             switch(cho)
            {
                case 1: obj.dishes();               
                        while(cnt!=0)
                        {
                            cho1=sc.nextInt();
                            switch(cho1)
                            {
                                case 1: System.out.print("Enter quantity: ");
                                        qt=sc.nextInt();
                                        amt1+=qt*150;
                                        System.out.println("Order more?[1]/[0]: ");
                                        cnt=sc.nextInt();
                                        if(cnt==1)
                                        {
                                            obj.dishes();
                                        }
                                        else
                                        {
                                            System.out.print("Are you sure you want to exit? Press '0' again to confirm else Press '1': ");
                                            cnt=sc.nextInt();
                                            if(cnt==1)
                                                obj.dishes();
                                            else
                                                System.out.println("Order placed successfully...");
                                        }
                                        break;
                                case 2: System.out.print("Enter quantity: ");
                                        qt=sc.nextInt();
                                        amt2+=qt*95;
                                        System.out.println("Order more?[1]/[0]: ");
                                        cnt=sc.nextInt();
                                        if(cnt==1)
                                        {
                                            obj.dishes();
                                        }
                                        else
                                        {
                                            System.out.print("Are you sure you want to exit? Press '0' again to confirm else Press '1': ");
                                            cnt=sc.nextInt();
                                            if(cnt==1)
                                                obj.dishes();
                                            else
                                                System.out.println("Order placed successfully...");
                                        }
                                        break;
                                case 3: System.out.print("Enter quantity: ");
                                        qt=sc.nextInt();
                                        amt3+=qt*100;
                                        System.out.println("Order more?[1]/[0]: ");
                                        cnt=sc.nextInt();
                                        if(cnt==1)
                                        {
                                            obj.dishes();
                                        }
                                        else
                                        {
                                            System.out.print("Are you sure you want to exit? Press '0' again to confirm else Press '1': ");
                                            cnt=sc.nextInt();
                                            if(cnt==1)
                                                obj.dishes();
                                            else
                                                System.out.println("Order placed successfully...");
                                        }
                                        break;
                                case 4: cnt=0;
                                        break;
                                default: System.out.println("Invalid Choice. Please try again...");
                                         obj.dishes();
                                         break;
                            }
                        }
                        cnt=1;
                        obj.mainmenu();     
                        break;
                case 2: total=amt1+amt2+amt3;
                        if(total!=0)
                        {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("\t\tBill");
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Name: "+name);
                            System.out.println("Adress: "+addr);
                            System.out.println("Phone number: "+phno);
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Dishes\t\t\tPrice\tQuantity\tTotal");
                            System.out.println("-----------------------------------------------------");
                            if(amt1>0)
                            {
                                System.out.println("Biryani\t\t\t150\t"+(amt1/150)+"\t\t"+amt1);
                            }
                            if(amt2>0)
                            {
                                System.out.println("Chicken Chilli\t\t95\t"+(amt2/95)+"\t\t"+amt2);
                            }
                            if(amt3>0)
                            {
                                System.out.println("Fried Rice\t\t100\t"+(amt3/100)+"\t\t"+amt3);
                            }
                            System.out.println("-----------------------------------------------------");
                            System.out.println("\t\t\t\t   Grand Total: "+total);
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Do you want to exit?[1]/[0]: ");
                            cnt=sc.nextInt();
                            if(cnt==0)
                                System.out.println("Come Again!");
                            else
                                obj.mainmenu();
                        }   
                        else
                        {
                            System.out.println("Nothing has been ordered. PLease order first then check here...\n\n\n\n");
                            obj.mainmenu();
                        }
                        break;
                case 3: cnt=0;
                        System.out.println("Come Again!");
                        break;
                default: System.out.println("Invalid choice. Please try again...");
                         obj.mainmenu();
            }   
        }        
    }       
}