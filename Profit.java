import java.util.*;
class Profit{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the cost price:");
        double costprice=sc.nextDouble();
        System.out.println("Enter the profit percentage:");
        double profitpercentage=sc.nextDouble();
        double profit=costprice*profitpercentage/100;
        double sellingprice=costprice+profit;
        System.out.println("the total cost is :" + sellingprice);

        
    }
}