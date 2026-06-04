package latice.model;

import java.util.ArrayList;

public class Deck {

    private int tilesNumber;
    private ArrayList<Tiles> tiles;

    public Deck(ArrayList<Tiles> tiles) {
        this.tilesNumber = tiles.size();
        this.tiles = tiles;
    }

    public ArrayList<Tiles> getTiles() {
        return tiles;
    }

    public void setTiles(ArrayList<Tiles> tiles) {
        this.tiles = tiles;
        this.tilesNumber = tiles.size();
    }

    public int getTilesNumber() {
        return tilesNumber;
    }

    public Tiles draw() {
        if (tiles.isEmpty()) return null;
        Tiles t = tiles.remove(0);
        tilesNumber = tiles.size();
        return t;
    }

    public void rmFirstTile() {
        if (!tiles.isEmpty()) {
            tiles.remove(0);
            tilesNumber = tiles.size();
        }
    }

    public void addTiles(ArrayList<Tiles> tiles) {
        this.tiles.addAll(tiles);
        this.tilesNumber = this.tiles.size();
    }
}
