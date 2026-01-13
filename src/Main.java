import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isWinning = true;
        int kiritoStrength = scanner.nextInt();
        int totDragons = scanner.nextInt();
        int [][] dragonStrength= new int [totDragons][2];
        int k=0;
        for (int j = 0; j < totDragons; j++) {
            dragonStrength[j][0] = scanner.nextInt();
            dragonStrength[j][1] = scanner.nextInt();
        }
       dragonStrength = Arrays.stream(dragonStrength).sorted((a,b) ->Integer.compare(a[0],b[1])).toArray(int [][]::new);
        for (int g = 0; g < totDragons; g++) {
            if (kiritoStrength>dragonStrength[k][0]){
                kiritoStrength += dragonStrength[k][1];
                isWinning = true;
            }else {
                isWinning = false;
                break;
            }
        }
        System.out.printf("%s", (isWinning)?"YES":"NO");
        scanner.close();
    }
}