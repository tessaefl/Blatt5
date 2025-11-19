package h1;

public class H1_main {

    public static void main(String[] args) {
        int[] myArray = { 5, 6, 7, 10 };

        for (int i = 0; i < myArray.length; i++) {
            System.out.println("Altes Array: " + myArray[i]);
        }

        int start = 0;
        int ende = myArray.length - 1;

        while (start < ende) {
            int temp = myArray[start];
            myArray[start] = myArray[ende];
            myArray[ende] = temp;
            start++;
            ende--;
        }

        for (int j = 0; j < myArray.length; j++) {
            System.out.println("Neues Array: " + myArray[j]);
        }
    }
}
