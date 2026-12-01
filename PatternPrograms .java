
class PatternPrograms {
    public static void main(String[] args) {

        // 46. Binary Pattern
        System.out.println("46. Binary Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((i + j) % 2);
            }
            System.out.println();
        }

        // 47. Alphabet Pattern
        System.out.println("\n47. Alphabet Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char)('A' + j));
            }
            System.out.println();
        }

        // 48. Reverse Number Pattern
        System.out.println("\n48. Reverse Number Pattern");
        for (int i = 5; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // 49. Palindrome Number Pattern
        System.out.println("\n49. Palindrome Number Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // 50. Star Pattern
        System.out.println("\n50. Star Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || i == 5 || j == 1 || j == 5) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
