
class Looping {
    public static void main(String[] args) {

        // 1. Print numbers divisible by 3 between 1 and N

        int n = 30;

        System.out.println("Numbers divisible by 3:");

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }


        // 2. Product of digits of a number

        int num = 234;
        int product = 1;

        while (num > 0) {
            int digit = num % 10;
            product = product * digit;
            num = num / 10;
        }

        System.out.println("Product of digits: " + product);


        // 3. First and last digit of a number

        int number = 12345;

        int last = number % 10;
        int first = number;

        while (first >= 10) {
            first = first / 10;
        }

        System.out.println("First digit: " + first);
        System.out.println("Last digit: " + last);


        // 4. Count even and odd digits

        int num1 = 123456;
        int even = 0;
        int odd = 0;

        while (num1 > 0) {
            int digit = num1 % 10;

            if (digit % 2 == 0) {
                even++;
            }
            else {
                odd++;
            }

            num1 = num1 / 10;
        }

        System.out.println("Even digits: " + even);
        System.out.println("Odd digits: " + odd);


        // 5. Print squares from 1 to N

        int n1 = 10;

        System.out.println("Squares:");

        for (int i = 1; i <= n1; i++) {
            System.out.println(i * i);
        }


        // 6. Print cubes from 1 to N

        int n2 = 10;

        System.out.println("Cubes:");

        for (int i = 1; i <= n2; i++) {
            System.out.println(i * i * i);
        }


        // 7. Sum of all odd numbers between 1 and N

        int n3 = 20;
        int sum = 0;

        for (int i = 1; i <= n3; i++) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
        }

        System.out.println("Sum of odd numbers: " + sum);


        // 8. Power of a number without Math.pow()

        int base = 2;
        int exponent = 5;
        int power = 1;

        for (int i = 1; i <= exponent; i++) {
            power = power * base;
        }

        System.out.println("Power: " + power);


        // 9. Accept numbers until zero and display sum

        java.util.Scanner sc = new java.util.Scanner(System.in);

        int value;
        int total = 0;

        System.out.println("Enter numbers (0 to stop):");

        do {
            value = sc.nextInt();
            total = total + value;
        } while (value != 0);

        System.out.println("Sum of numbers: " + total);


        // 10. First N multiples in reverse order

        int number1 = 5;
        int n4 = 10;

        System.out.println("Multiples in reverse order:");

        for (int i = n4; i >= 1; i--) {
            System.out.println(number1 * i);
        }

        sc.close();
    }
}
