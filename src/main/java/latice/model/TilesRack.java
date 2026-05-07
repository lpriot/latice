package latice.model;

import java.util.ArrayList;

public class TilesRack {
	
	private int tilesNumber;
	private ArrayList<Tiles> tiles;
	private Deck deck;
	
	public TilesRack(int tilesNumber, ArrayList<Tiles> tiles, Deck deck) {
		this.tilesNumber = tilesNumber;
		this.tiles = tiles;
		this.deck = deck;
	}

	public ArrayList<Tiles>  getTiles() {
		return this.tiles;
	}

	public void setTiles(ArrayList<Tiles>  tiles) {
		this.tiles = tiles;
	}

	@Override
	public String toString() {
		return "TilesRack [tilesNumber=" + tilesNumber + ", tiles=" + tiles.toString() + ", number of tiles remaining in the deck=" + deck.getTilesNumber() + "]";
	}
	
	public boolean isEmpty() {
		for (int i = 0; i < 5; i++) {
			if (this.tiles.get(i) != null) return false;
		}
		return true;
	}
	
	
	
	public void addTile(Tiles tile) {
	    for (int i = 0; i < this.tiles.size(); i++) {
	        if (this.tiles.get(i) == null) {
	            this.tiles.set(i, tile);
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
	
	public void fillRack (Deck deck) {
		ArrayList<Tiles> tilesExchange = new ArrayList<>();
		for (int i = 0; i < this.tiles.size(); i++) {
			tilesExchange.add(this.tiles.get(i));
			this.tiles.set(i, deck.getTiles().get(0));
			deck.rmFirstTile();
		}
		deck.setTiles(tilesExchange);
	}
	

}
