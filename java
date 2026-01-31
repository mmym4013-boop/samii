import java.util.Scanner;
public class Main
{
public static void main(String[] args)
{
    Scanner scanner = new Scanner(System.in);
    String[] products = {"حذاء رياضي","جاكيت","بنطلون جينز","تيشيرت"};
    double[]price = {250.0,150.0,120.0,80.0};

double total = 0;
int choice;


System.out.println("---مرحبا بكم في متجرنا الرقمي---")


while (true)


{

     System.out.println("\nقائمة الملابس المتوفره:");

for (int i = 0; i < products.length; i++)

{
System.out.println((i + 1) + ". " + products[i] + " - السعر : " + price[i]);

}

System.out.println("0.انهاء الشراء وحساب الفاتورة")ك
System.out.println("\nالرجاء اختيار رقم المنتج للشراء")ك
choice = scanner.nextInt();


    if (choice == 0)
{
        break;

}
else if (choice < 1 || choice > products.length );
{


    System.out.println(".اختيار غير صالح الرجاء المحاولة مرة اخرى")
}

{

    total += price[choice - 1];
    System.out.println("لقد تم اضافة " +products[choice - 1]) + "الى سلة المشتريات الخاصة بكز");
}









}

System.out.println("\nاجمالي الفاتورة الخاصة بك هي: " + total + "ريال سعودي");







}



}