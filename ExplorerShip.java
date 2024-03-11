/**
 * The ExplorerShip class represents a spaceship specialized in exploration within the galactic space.
 * It inherits from the Spaceship class and defines specific movement and interaction behaviors.
 * @author Parisa Daeijavad
 */
public class ExplorerShip extends Spaceship {
    private int scanRange; // The range within which the explorer ship can scan for nearby spaceships
    private boolean moveHorizontally = true; // Flag to track horizontal movement

    /**
     * Constructs an ExplorerShip object with the specified attributes.
     *
     * @param id        The unique identifier of the explorer ship.
     * @param x         The initial x-coordinate of the explorer ship.
     * @param y         The initial y-coordinate of the explorer ship.
     * @param scanRange The range within which the explorer ship can scan for nearby spaceships.
     */
    public ExplorerShip(String id, int x, int y, int scanRange) {
        super(id, x, y, SpaceshipType.EXPLORER);
        this.scanRange = scanRange;
    }

    /**
     * Implements the movement behavior of the explorer ship within the galactic map.
     * The explorer ship moves in a zigzag pattern, alternating between horizontal and vertical movements.
     *
     * .........
     *
     */
    @Override
    public void move(GalacticMap galacticMap) {
        Spaceship spaceship = galacticMap.getSpaceshipAt(getX(), getY());
        if (spaceship.getType().equals(SpaceshipType.EXPLORER)) {
            System.out.print("........Moving.......");

            if (moveHorizontally) {
                System.out.println("Start moving " + spaceship.getName() + " to the position: (" + getX() + "," + (getY() + 1) + ")");
                galacticMap.moveSpaceshipTo(spaceship, getX(), getY() + 1);
                moveHorizontally = false;
            }
            else if (!moveHorizontally) {
                System.out.println("Start moving " + spaceship.getName() + " to the position: (" + (getX() + 1) + "," + getY() + ")");
                galacticMap.moveSpaceshipTo(spaceship, getX() + 1, getY());
                moveHorizontally = true;
            }
        }
        // Implementation for explorer ship movement
        // they move in a zigzag pattern, alternating between horizontal and vertical movements.

    }

    /**
     * Implements the interaction behavior of the explorer ship with another spaceship.
     * The explorer ship reports nearby spaceships found within its scan range during interaction.
     *
     * ......
     */
    @Override
    public void interact(GalacticMap galacticMap, Spaceship other) {
        System.out.println(".........interacting...........with.... " + other.getName());
        int right_dis = other.getY() - getY();
        int left_dis = getY() - other.getY();
        int up_dis = getX() - other.getX();
        int down_dis = other.getX() - getX();
        boolean upright_scan = right_dis <= scanRange && up_dis <= scanRange;
        boolean upleft_scan = left_dis <= scanRange && up_dis <= scanRange;
        boolean dright_scan = right_dis <= scanRange && down_dis <= scanRange;
        boolean dleft_scan = left_dis <= scanRange && down_dis <= scanRange;

        if (galacticMap.getSpaceshipAt(getX(), getY()) == other) {
            System.out.println("the spaceship cannot interact with itself");
        }
        else if (upright_scan || upleft_scan || dright_scan || dleft_scan) {
            System.out.println("Found: " + other.getName() + " at distance: 1");
        }
        else{
            System.out.println("Spaceship: " + other.getName() + " is not in the scan-range");
        }
        // Implementation for explorer ship interaction
    }
}
