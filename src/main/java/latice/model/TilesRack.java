package latice.model;

import java.util.ArrayList;

public class TilesRack {

    private ArrayList<Tiles> tiles;
    private Deck deck;

    public TilesRack(Deck deck) {
        this.deck = deck;
        this.tiles = new ArrayList<>();
    }

    public ArrayList<Tiles> getTiles() {
        return this.tiles;
    }

    public Deck getDeck() {
        return deck;
    }

    public boolean isEmpty() {
        return this.tiles.isEmpty();
    }

    public void addTile(Tiles tile) {
        tiles.add(tile);
    }

    public void pick() {
        while (tiles.size() < 5 && deck.getTilesNumber() > 0) {
            Tiles t = deck.draw();
            if (t != null) tiles.add(t);
        }
    }

    public void fillRack() {
        ArrayList<Tiles> tilesExchange = new ArrayList<>();
        for (int i = 0; i < this.tiles.size(); i++) {
            tilesExchange.add(this.tiles.get(i));
            this.tiles.set(i, deck.getTiles().get(i));
            deck.rmFirstTile();
        }
        deck.addTiles(tilesExchange);
    }

    public void rmTile(int tileIndex) {
        this.tiles.remove(tileIndex);
    }

    @Override
    public String toString() {
        String result = "TilesRack [tilesNumber=" + tiles.size() + ",\n";
        for (int i = 0; i < tiles.size(); i++) {
            result += "  " + (i + 1) + " : " + tiles.get(i) + "\n";
        }
        result += "number of tiles remaining in the deck=" + deck.getTilesNumber() + "]";
        return result;
    }
}
