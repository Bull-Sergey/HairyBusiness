import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class HairyBusiness {
    static void main(String[] args) {
        String inFile = "INPUT.TXT", outFile="OUTPUT.TXT";
        try (Scanner scanner = new Scanner( new File(inFile))) {
            int kolDay = scanner.nextInt();
            int [] priceDay = new int[kolDay];
            for (int i = 0; i < priceDay.length; i++) {
                priceDay[i] = scanner.nextInt();
            }
            int summa = getSumma(priceDay);

            System.out.println(Arrays.toString(priceDay));
            System.out.println(summa);
            try (FileWriter writer = new FileWriter(outFile, false)) {
                writer.write(Integer.toString(summa) + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }



        } catch (FileNotFoundException e) {
            System.out.println(e);
        }


    }

    // расчет суммы
    static int getSumma(int[] priceDay) {
        int day = 0; // текущий день
        int lengthHair = 1; // первоначальная длина волос
        int summa = 0; // сколько всего
        int maxPrice = 0;
        while ( day < priceDay.length) {
            lengthHair = 1;
            for (int i = day; i < priceDay.length; i++) {
                if (priceDay[i]*lengthHair > maxPrice) {
                    day = i;
                    maxPrice = priceDay[i]*lengthHair;
                }
                lengthHair++;
            }
            summa+=maxPrice;
            maxPrice = 0;
            day++;
        }
        return summa;
    }
}
