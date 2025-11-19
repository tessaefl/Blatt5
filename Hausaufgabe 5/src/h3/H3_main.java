package h3;

public class H3_main {
    public static void main(String[] args) {

        int[][] einheiten = { { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, } };

        int input = 6279;

        for (int a = 0; a < einheiten[0].length; a++) {
            if (input >= einheiten[0][a]) {
                einheiten[1][a] = input / einheiten[0][a];
                input = input % einheiten[0][a];
            } else {
                einheiten[1][a] = 0;
            }
        }

        for (int i = 0; i < einheiten.length; i++) {
            for (int j = 0; j < einheiten[i].length; j++) {
                System.out.print(einheiten[i][j] + "\t");
            }
            System.out.println();
        }

    }
}
