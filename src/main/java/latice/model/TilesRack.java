package latice.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TilesRack {
	
	private int tilesNumber;
	private Tiles tiles[];
	private Deck deck;
	
	public TilesRack(int tilesNumber, Tiles[] tiles, Deck deck) {
		this.tilesNumber = tilesNumber;
		this.tiles = tiles;
		this.deck = deck;
	}

	public Tiles[] getTiles() {
		return this.tiles;
	}

	public void setTiles(Tiles[] tiles) {
		this.tiles = tiles;
	}

	@Override
	public String toString() {
		return "TilesRack [tilesNumber=" + tilesNumber + ", tiles=" + Arrays.toString(tiles) + ", number of tiles remaining in the deck=" + deck.tilesNumber + "]";
	}
	
	public boolean isEmpty() {
		for (int i = 0; i < 5; i++) {
			if (this.tiles[i] != null) return false;
		}
		return true;
	}
	
	
	
	public void addTile(Tiles tile) {
	    for (int i = 0; i < this.tiles.length; i++) {
	        if (this.tiles[i] == null) {
	            this.tiles[i] = tile;
	            return;
	        }
	    }
	}

	public void pick (Deck deck, TilesRack rack) {
		/*throws EmptyDeckException {
			if (deck.getTilesNumber() <= 0)
				throws new EmptyDeckException;
			else {*/
				Tiles tile = deck.getTiles().get(0);
				deck.rmFirstTile();
				rack.addTile(tile);
			/*}
		}*/
	}
	
	public void fillRack (Deck deck, TilesRack rack) {
		ArrayList<Tiles> tilesExchange = new ArrayList<>();
		for (int i = 0; i < this.tiles.length; i++) {
			tilesExchange.add(rack.tiles[i]);
			rack.tiles[i] = deck.getTiles().get(0);
			deck.rmFirstTile();
		}
		deck.setTiles(tilesExchange);
	}
	

}
