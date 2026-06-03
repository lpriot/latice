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

    /** Décrémente nbAction de 1 (utilisé par le contrôleur JavaFX après un drag and drop). */
    public void decrementAction() {
        if (this.nbAction > 0) {
            this.nbAction--;
        }
    }

    public boolean exchange() {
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
        } else {
            Tiles tile = this.tilesRack.getTiles().get(tileIndex);
            board.setPositionnedTile(x, y, tile);
            this.tilesRack.rmTile(tileIndex);
        }
        this.nbAction--;
        return true;
    }
}