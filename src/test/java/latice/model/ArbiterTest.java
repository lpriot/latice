package latice.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class ArbiterTest {
	
	@Test
	void arbiter_initialisation() {
		TilesFactory factory = new TilesFactory();
		Deck deckOne = new Deck(new ArrayList<Tiles>());
		Deck deckTwo = new Deck(new ArrayList<Tiles>());
		factory.createAndDistribute(deckOne, deckTwo);
		TilesRack rackOne = new TilesRack(deckOne);
		TilesRack rackTwo = new TilesRack(deckTwo);
		Player playerOne = new Player(rackOne,0,1);
		Player playerTwo = new Player(rackTwo,0,2);
		ArrayList<Player> players =new ArrayList<Player>();
		players.add(playerOne);
		players.add(playerTwo);
		
		Arbiter arbiter = new Arbiter();
		
		arbiter.setPlayers(players);
		
		arbiter.game();
	}
	
}
