package latice.model;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class PlayerTest {
	
	@Test
	void player_initialisation() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		
		Player player = new Player(rack,0,1);
		
		assertEquals(player.getPoints(),0);
		assertEquals(player.getIdPlayer(),1);
		assertEquals(player.getTilesRack(),rack);
	}
	
	@Test
	void player_set_points() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		Player player = new Player(rack,0,1);
		
		player.setPoints(1);
		
		assertEquals(player.getPoints(),1);
	}
	@Test
	void player_exchange() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		TilesRack originRack = rack;
		Player player = new Player(rack,0,1);
		
		player.exchange();
		
		assertNotEquals(player.getTilesRack(),originRack.getTiles());
	}
	@Test
	void player_pass() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		Player player = new Player(rack,0,1);
		
		player.pass();
		
		assertFalse(player.exchange());
	}
	@Test
	void player_impossible_to_buy() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		TilesRack originRack = rack;
		Player player = new Player(rack,0,1);
		
		player.setPoints(0);
		
		assertFalse(player.buy());
	}
	@Test
	void player_possible_to_buy() {
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		TilesRack originRack = rack;
		Player player = new Player(rack,0,1);
		
		player.setPoints(2);
		
		assertTrue(player.buy());
	}
	@Test
	void player_impossible_to_play() {
		GameBoard board = new GameBoard(9,9);
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		TilesRack originRack = rack;
		Player player = new Player(rack,0,1);
		
		player.setPoints(0);
		
		assertFalse(player.play(0,0,board,0));
	}
	@Test
	void player_possible_to_play() {
		GameBoard board = new GameBoard(9,9);
		TilesFactory factory = new TilesFactory();
		ArrayList<Tiles> tiles = new ArrayList<Tiles>();
		Deck deckOne = new Deck(tiles);
		Deck decKTwo = new Deck(tiles);
		factory.createAndDistribute(deckOne, decKTwo);
		TilesRack rack =new TilesRack(deckOne);
		TilesRack originRack = rack;
		Player player = new Player(rack,0,1);
		
		player.setPoints(2);
		
		assertTrue(player.play(0,0,board,0));
		assertEquals(originRack.getTiles().get(0),board.matrice[0].getTile());
	}
	
}
