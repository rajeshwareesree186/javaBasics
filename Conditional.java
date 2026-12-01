





public class Conditional {
    public static void main(String[] args) {
        

        // driving licence 
        int age = 20;

        if (age >= 18)
        {
            System.out.println("Eligible for driving license");
        }
        else
        {
            System.out.println("Not eligible");
        }


        //finding whether uppercasr or lowercase or digit

        char ch = 'R';

        if (ch>= 'a' && ch <='z')
        {
            System.out.println("lowercase letters");
        }
        else if(ch>= 'A' && ch<= 'Z')
        {

            System.out.println("UpperCase letters");
        }
        else if(ch >= '0' && ch <= '9' )
        {
            System.out.println("Digit");
        }
        else
        {
            System.out.println("special character");
        }


        //middle value among three numbers

        int a = 10;
        int b = 20;
        int c = 30;

        if (a>b && a<c || a<b && a>c)
        {
            System.out.println("middle value" + a);
        }
        else if(b>a && b<c || b<a && b>c)
        {
            System.out.println("middle value :"+b);
        }
        else
        {
            System.out.println("middle value :"+c);
        }
    


        //valid traingle

        int x= 10;
        int y= 45;
        int z= 30;

        if(x>0 && y>0 && z>0 && x+y>z && x+z>y && z+y>x)
        {
            System.out.println("Valid triangle");
        }
        else
        {
            System.out.println("Invalid triangle");
        }
    

        //identify whether a traingle is euilatral or iscoceles or scalene


        int p =48;
        int q = 23;
        int r = 20;

        if(p>0 && q>0 && r>0 && p+q>r && p+r>q && q+r>p)
        {
            if(p==q && q==r)
            {
                System.out.println("Equilateral triangle");
            }
            else if (p==q || q==r || r==p)
            {
                System.out.println("Isoceles triangle");
            }
            else
            {
                System.out.println("Scalene triangle");
            }
        }
        else
        {
            System.out.println("Invalid triangle");
        }


        //calculating elctricity charges

        int units = 150;

        double bill;

        if (units <= 100) {
            bill = units * 2;
        }
        else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        }
        else {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }

        System.out.println("bill:"+bill);



        //eligibility for exam

        int attendance = 80;

        if (attendance >=75)
        {
            System.out.println("Eligible for exam ");
        }
        else{
            System.out.println("not eligible for exam");
        }


        //to check whether a numbwer is two digi or three digit 


        int n = 1234;

        n = Math.abs(n);

        if(n>=10  &&  n<=99)
        {
            System.out.println("Two digit number");
        }
        else if(n>=100 && n<=999)
        {
            System.out.println("Three digit number");
        }
        else if (n>=1000)
        {
            System.out.println("More than three digit number");
        }
        else
        {
            System.out.println("single digit number");
        }


        //employee bonus
        int salary = 20000;
        int bonus;
        int years =8;

        if(years <2)
        {
            bonus =0;
        }
        else if (years <=5)
        {
            bonus = salary *5 /100;
        }
        else 
        {
            bonus = salary *10/100;
        }
        System.out.println("Bonus:"+bonus);

        //check no of days in a month


        int month = 4;

        if (month == 4 || month == 6 ||
            month == 9 || month == 11) {
            System.out.println("30 Days");
        }
        else if (month == 1 || month == 3 ||
                 month == 5 || month == 7 ||
                 month == 8 || month == 10 ||
                 month == 12) {
            System.out.println("31 Days");
        }
        else if (month == 2) {
            System.out.print("Enter year: ");
            int year = 2010;

            if ((year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("29 Days");
            }
            else {
                System.out.println("28 Days");
            }
        }
        else {
            System.out.println("Invalid Month");
        }
    }
}





    

