class basics
{
    public static void main(String[] args) {
        

    //total bill amount
    double price = 100.0;
    double discount=10;
    
    double disamnt= price * discount/100;
    double total = price - disamnt;

    System.out.println("Total price ater discount:"+ total);


    //convert days into years,weeks,and remaining days

    int days = 1562436;

    int years = days/365;
    int remaining=days%365;

    int weeks = remaining /7;
    int remdays = weeks%7;

    System.out.println("Years:"+years);
    System.out.println("weeks:"+weeks);
    System.out.println("days:"+remdays);

    
    //calculate perimeter of a square

    int side =46;
    int perimeter = 4*side;

    System.out.println("Perimeter of a square:"+perimeter);


    //volume of a cube

    int side1 =15;

    int volume = side1 *side1*side1;

    System.out.println("Volume of a cube:"+volume);

    
    //gross salary

    double basicsalary = 100000;

    double homeallowance = 30000;

    double drivingallowance = 10000;

    double grossSalary = basicsalary + homeallowance + drivingallowance;

    System.out.println("Gross salary : "+ grossSalary );


    //percentage of five subject marks

    int m1 = 90;
    int m2 = 92;
    int m3 = 99;
    int m4 = 98;
    int m5 = 100;

    int total1 = m1 + m2 + m3 + m4 + m5;

    double  percentage = total/5.0; 

    System.out.println("Percentage of five subjects :"+ percentage);


    //convert minutes into hours

    int minutes = 785;

    int hours = minutes/60;
    int rem = minutes % 60;

    System.out.println("Hours:"+hours);
    System.out.println("Minutes:"+ rem);


    //calculate total price

    double unitprice = 70;
    int  quantity = 15;
    
    System.out.println("Total price:"+ quantity * unitprice);


    //remainder


    int a =78;
    int b= 35;

     int rem1 = a%b;

     System.out.println("Remainder:"+rem1);


     //amount after adding gst

     double  amount = 20000;
     double  gstper =  6;

     double gstamnt =  amount * gstper/100;
     double total2 =   amount + gstamnt;

     System.out.println("Total amount after adding gst:"+ total2);


    }
}