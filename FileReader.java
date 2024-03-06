import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

/**
 * The FileReader class provides static methods for reading data from a file and constructing a GalacticMap object.
 * It reads a text file containing information about spaceships and their attributes, and initializes a GalacticMap
 * based on the data read from the file.
 *
 * @author Parisa Daeijavad
 *
 */

public class FileReader {

    /**
     * Reads data from a specified file and constructs a GalacticMap object based on the information read.
     *
     * @param fileName the name of the file to read from
     * @return a GalacticMap object initialized with data read from the file
     * @throws RuntimeException if the file specified by fileName is not found or if an error occurs while reading the file
     *
     */

    public static GalacticMap readFromFile(String fileName) {
        // Your code goes here ....
        int size = 1;
        GalacticMap map = new GalacticMap(size);
        HashMap<String, String> data = new HashMap<>();
        try{
            Scanner file_reader = new Scanner(new File(fileName));
            while(file_reader.hasNextLine()){
                String line = file_reader.nextLine();
                String[] line_partition = line.split(" ", 3);
                String[] length_check = line.split(" ");
                if(line_partition.length >= 2){
                    if(length_check.length < 5){
                        throw new IllegalArgumentException("Invalid data format: Missing spaceship attributes.");
                    }
                    String key = line_partition[1];
                    String value = line_partition[2];
                    data.put(key, value);
                    for(String loop : data.values()){
                        String[] value_partition = loop.split(" "); 
                        for(int i = 0; i < value_partition.length; i ++){
                            String element = value_partition[i];
                            try{
                                int check = Integer.valueOf(element);
                            }
                            catch(NumberFormatException e){
                                System.out.println("Invalid data format: Unable to parse numeric value.");
                            }
                        }
                    }
                }
                else{
                    String key = "size";
                    String value = line_partition[0];
                    data.put(key, value);
                }
            }
            if(!data.containsKey("size")){
                throw new NumberFormatException("Invalid data format: Missing map size.");
            }
            else{
                try{
                    int check = Integer.valueOf(data.get("size"));
                }
                catch(NumberFormatException e){
                    throw new NumberFormatException("Invalid data format: Missing map size.");
                }
            }

        }
        catch (IOException e){
            throw new UncheckedIOException(new IOException("File not found: " + fileName));
        }
        if(true){
            throw new IllegalArgumentException("Invalid data format: Missing spaceship attributes.");
        }
        return null;
        // hint: you need to call placeSpaceship method....
    }
}
