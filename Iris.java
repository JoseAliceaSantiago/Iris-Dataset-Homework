import java.io.*;
import java.util.Scanner;
/*
 * @author: Jose Alicea Santiago
 */
/*
Important Flower Stuff to know:
*Petals: Attracts pollinators, like Bees for example, seen by pollinators as "big red targets" to land on
*Sepals: The outer part of the Flower, usually green, helps in closing the flower
*/
public class Iris {
    public static void main(String[] args) throws FileNotFoundException {
        String filename = "iris.csv";
        int counter = 0;
        float sumofpetalWidth = 0f;
        float sumofpetalLength = 0f;
        float sumofsepalWidth = 0f;
        float sumofsepalLength = 0f;
        //Some of what's below is taken from Page A-59 of the textbook
        try (Scanner fileReader=new Scanner(new File(filename));) {
            while (fileReader.hasNextLine()) {
                String lineString=fileReader.nextLine().trim();//Reads lines as strings
                if (lineString.isEmpty()) continue; //skips empty spaces

                String[]parts=lineString.split(","); //Individually cuts
                if (parts.length<5) continue;
                float petalWidth=Float.parseFloat(parts[0]);
                float petalLength=Float.parseFloat(parts[1]);
                float sepalWidth=Float.parseFloat(parts[2]);
                float sepalLength=Float.parseFloat(parts[3]);
                sumofsepalLength += sepalLength;
                sumofsepalWidth  += sepalWidth;
                sumofpetalLength += petalLength;
                sumofpetalWidth  += petalWidth;
                counter++; //It's incremented to show the amount of times the rows are read, is later used to find the average of the traits
            }
           if (counter > 0) {
                float avgSepalLength = sumofsepalLength / counter;
                float avgSepalWidth  = sumofsepalWidth / counter;
                float avgPetalLength = sumofpetalLength / counter;
                float avgPetalWidth  = sumofpetalWidth / counter;
                System.out.printf("Averages from %d samples:%n", counter);
                System.out.printf("  Sepal Length: %.2f cm%n", avgSepalLength);
                System.out.printf("  Sepal Width:  %.2f cm%n", avgSepalWidth);
                System.out.printf("  Petal Length: %.2f cm%n", avgPetalLength);
                System.out.printf("  Petal Width:  %.2f cm%n", avgPetalWidth);
        }
    }
        catch(FileNotFoundException e) {
            System.err.println("Error: "+ e.getMessage());
        }
        catch (Exception e) {
            System.err.println("Error: "+ e.getMessage());
        }
    }
}
