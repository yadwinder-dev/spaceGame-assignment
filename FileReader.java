import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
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
        GalacticMap map = new GalacticMap(0);
        HashMap<String, String> data = new HashMap<>();
        HashMap<String, String> type_data = new HashMap<>();

        try{
            /**
             * If the file opens this code runs.
             */
            Scanner file_reader = new Scanner(new File(fileName));
            while(file_reader.hasNextLine()){ //This while loop runs until there is no more lines left to be read in the file.
                String line = file_reader.nextLine();
                if (line == "") {
                    continue; //Used to ignore the empty line and procceed to next.
                }
                else{
                    String[] line_partition = line.split(" ", 3);//Divides the line into 3 elements.
                    String[] length_check = line.split(" ");//used for length checking.
                    if(line_partition.length >= 2){ //Used to ignore the line that contains the size of grid, to avoid any error.
                        if(length_check.length < 5){ //if any line has less than 5 elements, means there is something missing.
                            throw new IllegalArgumentException("Invalid data format: Missing spaceship attributes.");
                        }
                        String key = line_partition[1]; //Stores id as key
                        String value = line_partition[2]; // stores rest of the  info as value
                        String type = line_partition[0]; //stores spaceship type as type

                        if(key.length() != 5){ //if id length is not 5.
                            throw new IllegalArgumentException("Invalid ID length: " + key);
                        }
                        if(!type.equals("FIGHTER") && !type.equals("EXPLORER") && !type.equals("CARGOSHIP")){ //if type is not among these types, then throws error.
                            throw new IllegalArgumentException("Invalid spaceship type: " + type);
                        }
                        if(type.equals("CARGOSHIP") && line.split(" ").length < 8){ //cargoship should have 8 elements in its line, if less, this means something is missing.
                            throw new IllegalArgumentException("Invalid data format: Missing map size.");
                        }
                        if(data.containsKey(key)){//if the key(id) already exists in the hashmap then it throws error as IDs should be unique.
                            throw new IllegalArgumentException("Non-unique ID: " + key);
                        }
                        String[] value_partition = value.split(" ");

                        /**
                         * Code below is for checking any error in coordinates,
                         * or any two or more have same coordinates.
                         */
                        int X = Integer.valueOf(value_partition[0]);
                        int Y = Integer.valueOf(value_partition[1]);
                        if (X < 0 || Y < 0 || X >= Integer.valueOf(data.get("size")) || Y >= Integer.valueOf(data.get("size"))) {
                            throw new ArrayIndexOutOfBoundsException("Wrong input file! position is out of map!");
                        }
                        for(String loop : data.values()){
                            if(loop.length() >= 2){
                                String[] XY_check = loop.split(" ");
                                int X_check = Integer.valueOf(XY_check[0]);
                                int Y_check = Integer.valueOf(XY_check[1]);
                                if (X == X_check && Y == Y_check) {
                                    throw new IllegalArgumentException("Wrong input file! the position is filled with another item!");
                                }
                            }
                        }
                        
                        /**
                         * Throws error if any attribute is not a number.
                         * tries to convert into integer, any alphanumerical or alphabet or
                         * non-numerical character will cause error.
                         */
                        for(int i = 0; i < value_partition.length; i ++){
                            String element = value_partition[i];
                            try{
                                int check = Integer.valueOf(element);
                            }
                            catch(NumberFormatException e){                                
                                throw new NumberFormatException("Invalid data format: Unable to parse numeric value.");
                            }
                        }
                        /**
                         * Puts values into respection hashmap and hashset.
                         */
                        data.put(key, value);
                        type_data.put(key, type);
                    }
                    /**
                     * If any line with just single element
                     * may become the size of the grid.
                     */
                    else{
                        String key = "size";
                        String value = line_partition[0];
                        data.put(key, value);
                    }

                    /**
                     * used to throw error if size is not present,
                     * or if present, is it integer or not.
                     */
                    if(!data.containsKey("size")){
                        throw new NumberFormatException("Invalid data format: Missing map size.");
                    }
                    else{
                        try{
                            int size = Integer.valueOf(data.get("size"));
                            map = new GalacticMap(size);
                            
                        }
                        catch(NumberFormatException e){
                            throw new NumberFormatException("Invalid data format: Missing map size.");
                        }
                    }
                }
            }
        }
        catch (IOException e){ //If file fails to open because it doesnt exist, this error is thrown.
            throw new UncheckedIOException(new IOException("File not found: " + fileName));
        }

        for(String key : data.keySet()){
            String[] value_partition = data.get(key).split(" ");
            if (key != "size") {
                if (type_data.get(key).equals("CARGOSHIP")) {
                    Spaceship cargo = new CargoShip(key, Integer.valueOf(value_partition[0]), Integer.valueOf(value_partition[1]),  Integer.valueOf(value_partition[2]),  Integer.valueOf(value_partition[3]),  Integer.valueOf(value_partition[4]),  Integer.valueOf(value_partition[5]));
                    map.placeSpaceship(cargo);
                }
                if (type_data.get(key).equals("FIGHTER")) {
                    Spaceship fighter = new FighterShip(key, Integer.valueOf(value_partition[0]), Integer.valueOf(value_partition[1]), Integer.valueOf(value_partition[2]));
                    map.placeSpaceship(fighter);
                }
                if (type_data.get(key).equals("EXPLORER")) {
                    Spaceship explorer = new ExplorerShip(key, Integer.valueOf(value_partition[0]), Integer.valueOf(value_partition[1]), Integer.valueOf(value_partition[2]));
                    map.placeSpaceship(explorer);
                }
            }
        }
        
        return map;
        // hint: you need to call placeSpaceship method....
    }
}