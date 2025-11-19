package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 499;
        int digits = 0;
        int[] a = new int[9];

        int tempN = n;

        if (n == 0) {
            a[a.length - 1] = 0;
            digits = 1;
        } else {
            int arrayIndex = a.length - 1;
            while (tempN > 0) {
                int lastDigit = tempN % 10;
                a[arrayIndex] = lastDigit;
                tempN = tempN / 10;
                digits++;
                arrayIndex--;
            }
        }

        System.out.println("Zahl n: " + n);
        System.out.println("Anzahl der Ziffern (digits): " + digits);
        System.out.print("Array a: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " | ");
        }
        System.out.println();
    }
}
