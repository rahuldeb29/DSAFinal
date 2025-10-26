public class Main {

    public static void main(String[] args) {
        diamond(5);
    }

    // 1. Solid Square Pattern
    // *****
    // *****
    // *****
    // *****
    // *****
    static void pattern1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 2. Left-Aligned Increasing Triangle
    // *
    // **
    // ***
    // ****
    // *****
    static void pattern2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 3. Left-Aligned Decreasing Triangle
    // *****
    // ****
    // ***
    // **
    // *
    static void pattern3(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 4. Incremental Number Triangle
    // 1
    // 1 2
    // 1 2 3
    // 1 2 3 4
    // 1 2 3 4 5
    static void pattern4(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 5. Pyramid Diamond Pattern (Stars increase then decrease)
    // *
    // **
    // ***
    // ****
    // *****
    // ****
    // ***
    // **
    // *
    static void pattern5(int n) {
        // Increasing part
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // Decreasing part
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 6. Right-aligned Increasing Triangle
    static void pattern6(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = i; s <= n; s++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 7. Right-aligned Decreasing Triangle
    static void pattern7(int n) {
        for (int i = n; i >= 1; i--) {
            int noOfSpaces = n - i;
            for (int r = 0; r < noOfSpaces; r++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 8. Upper Pyramid
    static void pattern8(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print("  ");
            }
            for (int s = 1; s < i; s++) {
                System.out.print("* ");
            }
            for (int r = 1; r <= i; r++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 9. Inverted Pyramid
    static void pattern9(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("  ");
            }
            for (int s = i; s < n; s++) {
                System.out.print("* ");
            }
            for (int r = i; r <= n; r++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Diamond Pattern (Symmetric)
    static void diamond(int n) {
        // Upper pyramid
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) System.out.print("  ");
            for (int s = 1; s < i; s++) System.out.print("* ");
            for (int r = 1; r <= i; r++) System.out.print("* ");
            System.out.println();
        }
        // Lower inverted pyramid
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("  ");
            for (int s = i; s < n; s++) System.out.print("* ");
            for (int r = i; r <= n; r++) System.out.print("* ");
            System.out.println();
        }
    }
}
