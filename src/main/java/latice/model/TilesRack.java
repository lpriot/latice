package latice.model;

import java.util.ArrayList;

public class TilesRack {
	
	private int tilesNumber;
	private ArrayList<Tiles> tiles;
	private Deck deck;
	
	public TilesRack(Deck deck) {
		this.deck = deck;
		this.tilesNumber = 0;
		this.tiles = new ArrayList<>();
	}

	public ArrayList<Tiles>  getTiles() {
		return this.tiles;
	}

	public void setTiles(ArrayList<Tiles>  tiles) {
		this.tiles = tiles;
	}

	@Override
	public String toString() {
	    String result = "TilesRack [tilesNumber=" + tilesNumber + ",\n";

	    for (int i = 0; i < tiles.size(); i++) {
	        result += "  " + (i + 1) + " : " + tiles.get(i) + "\n";
	    }

	    result += "number of tiles remaining in the deck=" + deck.getTilesNumber() + "]";

	    return result;
	}

	
	public boolean isEmpty() {
		return this.tiles.isEmpty();
	}
	
	public void addTile(Tiles tile) {
		tiles.add(tile);
	}

	public void pick () {
		/*throws EmptyDeckException {
			if (deck.getTilesNumber() <= 0)
				throws new EmptyDeckException;
			else {*/
				for (int i = 0; i < 5-this.tilesNumber; i++) {
					Tiles tile = deck.getTiles().get(0);
					deck.rmFirstTile();
					addTile(tile);
				}
				this.tilesNumber = this.tiles.size();
			/*}
		}*/
	}
	
	public void fillRack () {
		ArrayList<Tiles> tilesExchange = new ArrayList<>();
		for (int i = 0; i < this.tiles.size(); i++) {
			tilesExchange.add(this.tiles.get(i));
			this.tiles.set(i, deck.getTiles().get(0));
			deck.rmFirstTile();
		}
		deck.setTiles(tilesExchange);
	}

	public void rmTile(int tileIndex) {
		this.tiles.remove(tileIndex);
		this.tilesNumber --;
	}
	

}
