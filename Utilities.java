import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Utility class for loading and saving PGM images.
 */
public final class Utilities
{
    /**
     * Loads a P2 format PGM file and converts it into an Short.
     *
     * @param pgmFile path to the PGM file
     * @return the loaded image
     * @throws RuntimeException if the file format is invalid or cannot be read
     */
    public static Image<Short> loadImage(String pgmFile) 
    {
        try{
            File file = new File(pgmFile);
            Scanner scan = new Scanner(file);

            String line1 = scan.nextLine();
            if (!line1.equals("P2")){
                scan.close();
                throw new RuntimeException();
            }

            String line2 = scan.nextLine();
            Scanner scanInt = new Scanner(line2);
            int width = scanInt.nextInt();
            int height = scanInt.nextInt();
            scanInt.close();
        
            scan.nextLine();

            Image<Short> image = new Image<Short>(width, height);
            for (Node<Short> i : image){
                if (scan.hasNextShort()){
                    short value = scan.nextShort();
                    i.setValue(value);
                }
            }
            scan.close();
            return image;
        }
        catch(FileNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    /**
     * Saves the given image to a P2 format PGM file.
     *
     * @param image the image to save
     * @param pgmFile path of the output file
     * @throws RuntimeException if the file cannot be written
     */
    public static void saveImage(Image<Short> image, String pgmFile)
    {
        try{
            PrintWriter print = new PrintWriter(pgmFile);
            print.println("P2");
            print.println(image.getWidth() + " " + image.getHeight());
            print.println("255");

            for (Node<Short> i : image){
                print.println(i.getValue());
            }
            print.close();
        }
        catch(FileNotFoundException e){
            throw new RuntimeException(e);
        }
    }
}