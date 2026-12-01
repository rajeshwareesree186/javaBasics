
class basics {
    public static void main(String[] args) {

        // 1. Check Neon Number

        int num = 9;
        int square = num * num;
        int sum = 0;

        while (square > 0) {
            int digit = square % 10;
            sum = sum + digit;
            square = square / 10;
        }

        if (sum == num) {
            System.out.println(num + " is a Neon Number");
        }
        else {
            System.out.println(num + " is not a Neon Number");
        }


        // 2. Check Automorphic Number

        int num1 = 25;
        int square1 = num1 * num1;

        if (String.valueOf(square1).endsWith(String.valueOf(num1))) {
            System.out.println(num1 + " is an Automorphic Number");
        }
        else {
            System.out.println(num1 + " is not an Automorphic Number");
        }


        // 3. Check Harshad Number

        int num2 = 18;
        int temp = num2;
        int sum1 = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum1 = sum1 + digit;
            temp = temp / 10;
        }

        if (num2 > 0 && num2 % sum1 == 0) {
            System.out.println(num2 + " is a Harshad Number");
        }
        else {
            System.out.println(num2 + " is not a Harshad Number");
        }


        // 4. Check Spy Number

        int num3 = 1234;
        int temp1 = num3;
        int sum2 = 0;
        int product = 1;

        while (temp1 > 0) {
            int digit = temp1 % 10;
            sum2 = sum2 + digit;
            product = product * digit;
            temp1 = temp1 / 10;
        }

        if (sum2 == product) {
            System.out.println(num3 + " is a Spy Number");
        }
        else {
            System.out.println(num3 + " is not a Spy Number");
        }


        // 5. Check Duck Number

        int num4 = 1023;
        int temp2 = num4;
        boolean duck = false;

        while (temp2 > 0) {
            int digit = temp2 % 10;

            if (digit == 0) {
                duck = true;
                break;
            }

            temp2 = temp2 / 10;
        }

        if (duck) {
            System.out.println(num4 + " is a Duck Number");
        }
        else {
            System.out.println(num4 + " is not a Duck Number");
        }


        // 6. Difference between largest and smallest digits

        int num5 = 58321;
        int temp3 = num5;
        int largest = 0;
        int smallest = 9;

        while (temp3 > 0) {
            int digit = temp3 % 10;

            if (digit > largest) {
                largest = digit;
            }

            if (digit < smallest) {
                smallest = digit;
            }

            temp3 = temp3 / 10;
        }

        int difference = largest - smallest;

        System.out.println("Largest Digit: " + largest);
        System.out.println("Smallest Digit: " + smallest);
        System.out.println("Difference: " + difference);


        // 7. Print Armstrong Numbers between 1 and 1000

        System.out.println("Armstrong Numbers:");

        for (int i = 1; i <= 1000; i++) {
            int temp4 = i;
            int digits = 0;
            int sum3 = 0;

            while (temp4 > 0) {
                digits++;
                temp4 = temp4 / 10;
            }

            temp4 = i;

            while (temp4 > 0) {
                int digit = temp4 % 10;
                int power = 1;

                for (int j = 1; j <= digits; j++) {
                    power = power * digit;
                }

                sum3 = sum3 + power;
                temp4 = temp4 / 10;
            }

            if (sum3 == i) {
                System.out.println(i);
            }
        }


        // 8. Sum of factors excluding the number itself

        int num6 = 12;
        int sum4 = 0;

        for (int i = 1; i < num6; i++) {
            if (num6 % i == 0) {
                sum4 = sum4 + i;
            }
        }

        System.out.println("Sum of factors: " + sum4);


        // 9. Check Amicable Numbers

        int a = 220;
        int b = 284;

        int sumA = 0;
        int sumB = 0;

        for (int i = 1; i < a; i++) {
            if (a % i == 0) {
                sumA = sumA + i;
            }
        }

        for (int i = 1; i < b; i++) {
            if (b % i == 0) {
                sumB = sumB + i;
            }
        }

        if (sumA == b && sumB == a && a != b) {
            System.out.println(a + " and " + b + " are Amicable Numbers");
        }
        else {
            System.out.println(a + " and " + b + " are not Amicable Numbers");
        }


        // 10. Find Nth Prime Number

        int n = 10;
        int count = 0;
        int number = 2;

        while (count < n) {
            boolean prime = true;

            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                count++;
            }

            if (count < n) {
                number++;
            }
        }

        System.out.println("Nth Prime Number: " + number);

    }
}
