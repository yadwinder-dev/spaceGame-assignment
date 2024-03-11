import java.util.HashSet;
import java.util.Random;

/**
 * The GalacticMap class represents the grid-based map of the galactic space.
 * It stores information about the positions of spaceships and provides methods
 * for managing the entities within the map.
 *
 * <p>This class contains functionality to add fighters, retrieve a list of reported spaceships,
 * and check three game winning conditions for the galactic space.</p>
 *
 * @author Parisa Daeijavad
 */
public class GalacticMap {
    private Spaceship[][] grid; // 2D array representing the grid of the galactic map
    private int fighterNumber = 0; // Counter for the number of fighters in the map
    private HashSet<Spaceship> reportList = new HashSet<Spaceship>(); // Set to store reported fighter spaceships

    /**
     * Constructs a GalacticMap object with the specified size.
     *
     * @param size The size of the grid for the galactic map.
     */
    public GalacticMap(int size) {
        this.grid = new Spaceship[size][size];
    }

    /**
     * Adds a fighter spaceship to the report list.
     *
     * @param fighter The fighter spaceship to add to the report list.
     */
    public void AddReportedFighter(FighterShip fighter) {
        reportList.add(fighter);
    }

    /**
     * Adds one to the count of fighters in the GalacticMap.
     */
    public void addOneFighter() {
        fighterNumber++;
    }

    /**
     * Retrieves the spaceship at the specified coordinates in the GalacticMap.
     *
     * @param x The x-coordinate of the position to retrieve the spaceship.
     * @param y The y-coordinate of the position to retrieve the spaceship.
     * @return The spaceship at the specified coordinates.
     */
    public Spaceship getSpaceshipAt(int x, int y) {
        return this.grid[x][y];
    }

    /**
     * Retrieves a random spaceship from the GalacticMap.
     *
     * @return A random spaceship from the GalacticMap.
     */
    public Spaceship getRandomSpaceship() {
        Random random = new Random();
        Spaceship randomSpaceship = null;

        // Keep generating random coordinates until a non-null grid cell is found
        while (randomSpaceship == null) {
            int randomX = random.nextInt(grid.length);
            int randomY = random.nextInt(grid[0].length);
            randomSpaceship = grid[randomX][randomY];
        }

        return randomSpaceship;
    }

    /**
     * Returns a string representation of the GalacticMap.
     *
     * ...............
     *
     */
    @Override
    public String toString() {
        String grid_row = "";
        int x = 0;
        for (Spaceship[] row : grid){
            for (Spaceship element : row){
                if (element != null) {
                    SpaceshipType type = element.getType();
                    String id = element.getID();
                    switch (type) {
                        case CARGOSHIP:
                            grid_row += "[ C-" + id + " ]";
                            break;
                    
                        case FIGHTER:
                            grid_row += "[ F-" + id + " ]";
                            this.fighterNumber += 1;
                            break;

                        case EXPLORER:
                            grid_row += "[ E-" + id + " ]";
                            break;
                    }
                }
                else {
                    grid_row += "[         ]";
                }
            }
            x ++;
            if(x != grid.length) {
                grid_row += "\n";
            }
        }
        return grid_row;
    }

    /**
     * Removes the spaceship at the specified coordinates in the GalacticMap.
     *
     * @param x The x-coordinate of the position to remove the spaceship.
     * @param y The y-coordinate of the position to remove the spaceship.
     */
    public void removeSpaceshipAt(int x, int y) {
        this.grid[x][y] = null;
    }

    /**
     * Moves the specified spaceship to the new coordinates in the GalacticMap.
     *
     * ........
     *
     */
    public void moveSpaceshipTo(Spaceship spaceship, int newX, int newY) {
        // ....
        if (isValidMove(newX, newY) && !isCollision(newX, newY)){
            grid[newX][newY] = spaceship;
            removeSpaceshipAt(spaceship.getX(), spaceship.getY());
            spaceship.setX(newX);
            spaceship.setY(newY);
            System.out.println("Moving configuration:\n" + toString());
        }
        else if (!isValidMove(newX, newY)) {
            System.out.println("Moving Failed! out of bound x or y!");
        }
        else if (isCollision(newX, newY)) {
            System.out.println("Moving Failed! the position is filled with another spaceship!");
        }
    }
    /**
     * Checks if the specified coordinates represent a valid move within the GalacticMap grid.
     *
     * ............
     *
     */
    private boolean isValidMove(int newX, int newY) {
        if(newX >= 0 && newX < grid.length && newY >= 0 && newY < grid.length){
            return true;
        }
        else{
            return false;
        }
        // Check if the new position is within the grid boundaries

    }

    /**
     * Checks if the specified coordinates represent a collision with another spaceship.
     *
     * .......
     *
     */
    private boolean isCollision(int newX, int newY) {
        boolean decision = true;
        Spaceship check_place = getSpaceshipAt(newX, newY);
        if (check_place == null) {
            decision = !decision;
        }
        // Check if the new position is occupied by another spaceship
        return decision;
    }

    /**
     * Places the specified spaceship, that is read from the file, in the GalacticMap.
     *
     * .............
     *
     */
    public void placeSpaceship(Spaceship spaceship) {
        // Place the spaceship in its position
        int x = spaceship.getX();
        int y = spaceship.getY();

        if (!isCollision(x, y) && isValidMove(x, y)) {
            grid[x][y] = spaceship;
        }
        else if (isCollision(x, y)){
            throw new IllegalArgumentException("Wrong input file! the position is filled with another item!");
        }
        else if (!isValidMove(x, y)) {
            throw new ArrayIndexOutOfBoundsException("Wrong input file! position is outside of the map!");
        }
    }

    /**
     * Checks if all cargoes have reached their destinations.
     *
     * ..............
     *
     */
    public boolean allCargoesReachedDestination() {
        boolean decision = false;
        int cargo_destination = 0;
        int cargo_count = 0;
        for (Spaceship[] row : grid) {
            for (Spaceship element : row) {
                if (element != null) {
                    if (element.getType() == SpaceshipType.CARGOSHIP) {
                        cargo_count ++;
                        CargoShip cargoShip = (CargoShip) element;
                        if (element.getX() == cargoShip.getTargetX() && element.getY() == cargoShip.getTargetY()) {
                            cargo_destination ++;
                        }
                    }
                }
            }
        }
        if ( cargo_count > 0 && cargo_destination == cargo_count) {
            decision = true;
        }

        return decision;
        //...
        // Check if all cargoes have reached their destination
        //...

    }

    /**
     * Checks if all explorers and cargoes have been removed by fighters.
     *
     * ............
     *
     */
    public boolean allExplorersAndCargoesRemoved() {
        int ship_count = 0;
        for (Spaceship[ ] row: grid){
            for(Spaceship spaceship : row){
                if((spaceship != null) && (spaceship.getType() == SpaceshipType.CARGOSHIP || spaceship.getType() == SpaceshipType.EXPLORER)){
                    ship_count ++;
                }
            }
        }
        if (ship_count == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Checks if all fighters have been reported by explorers.
     *
     * ................
     *
     */
    public boolean allFightersReported() {
        for (Spaceship[] row : grid) {
            for (Spaceship element : row) {
                if (element != null && element.getType() == SpaceshipType.FIGHTER) {
                    addOneFighter(); //Add one to the number of reported fighters
                }
            }
        }
        if (fighterNumber == reportList.size()) {
            return true;
        }
        else{
            return false;
        }
        // Check if explorers have interacted/reported all fighters
    }
}
