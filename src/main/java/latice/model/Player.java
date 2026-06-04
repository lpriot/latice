package latice.model;

public class Player {

    private TilesRack tilesRack;
    private int points;
    private int idPlayer;
    private int nbAction;

    
    public Player(TilesRack tilesRack, int points, int idPlayer) {
        this.tilesRack = tilesRack;
        this.points = points;
        this.idPlayer = idPlayer;
        this.nbAction = 1;
    }

    public int getNbAction() {
        return nbAction;
    }

    public void setNbAction(int nbAction) {
        this.nbAction = nbAction;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public TilesRack getTilesRack() {
        return tilesRack;
    }

    public int getIdPlayer() {
        return idPlayer;
    }

    public void decrementAction() {
        if (this.nbAction > 0) {
            this.nbAction--;
        }
    }

    public boolean exchange() {
    
    public boolean exchange() {
        if (this.nbAction < 1) {
            System.out.println("You dont have any actions !");
            return false;
        } else {
            this.nbAction--; // (AJOUT 2 : on consomme une action)
            this.tilesRack.fillRack();
            System.out.println("Rack exchanged.");
            return true;
        }
    }

    public void pass() {
        if (this.nbAction < 1) {
            System.out.println("You dont have any actions !");
            return false;
        } else {
            this.tilesRack.fillRack();
            this.nbAction--;
            return true;
        }
    }

    public void pass() {
        this.nbAction = 0;
    }

        this.nbAction--; // (AJOUT 3 : on consomme une action)
        System.out.println("Player " + idPlayer + " passes.");
    }
    
    public boolean buy() {
        int cost = 2;
        if (this.points < cost) {
            System.out.println("You don't have enough points !");
            return false;
        } else {
            this.nbAction++;
            this.points = this.points - cost;
            return true;
        }
    }

    public boolean play(int x, int y, GameBoard board, int tileIndex) {
        if (this.nbAction < 1) {
            System.out.println("You dont have any actions !");
            return false;
        }

        if (tileIndex < 0 || tileIndex >= this.tilesRack.getTiles().size()) {
            System.out.println("Invalid tile index !");
            return false;
        }

        Tiles tile = this.tilesRack.getTiles().get(tileIndex);

        if (!board.isValidPlacement(x, y, tile)) {
            System.out.println("Invalid placement !");
            return false;
        }

        board.setPositionnedTile(x, y, tile);
        this.tilesRack.rmTile(tileIndex);
        this.tilesRack.pick();
        this.nbAction--;
        
        board.setPositionnedTile(x, y, tile);
        this.tilesRack.rmTile(tileIndex);
        this.tilesRack.pick(); 
        
        this.nbAction--; // (AJOUT 5 : on consomme une action pour jouer)

        if (board.getPosition(x, y).getType() == Type.SUN) {
            this.nbAction += 2;
            System.out.println("SUN BONUS ! +2 actions");
        }

        return true;
    }
}
