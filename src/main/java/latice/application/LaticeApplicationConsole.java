package latice.application;

import java.util.ArrayList;
import java.util.Random;

import latice.model.TileColors;
import latice.model.TileShapes;
import latice.model.Tiles;

public class LaticeApplicationConsole {

	public static void main(String[] args) {
		System.out.println("-------------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de latice ! --");
		System.out.println("-------------------------------------------------------");
		ArrayList<Tiles> orderedTiles= new ArrayList<>();		
		ArrayList<Tiles> shuffledTiles= new ArrayList<>();
		ArrayList<Tiles> tilesPlayerOne = new ArrayList<>();
		ArrayList<Tiles> tilesPlayerTwo = new ArrayList<>();
		Random random = new Random();
		
		//tiles initialisation
		for (TileColors colors : TileColors.values()) {
			for (TileShapes shapes : TileShapes.values()) {
				orderedTiles.add(new Tiles(colors,shapes));
				orderedTiles.add(new Tiles(colors,shapes));
			}
		}
		
		//tiles shuffle
		for (int i = 1 ; i <= 72;i++) {
			int rand = random.nextInt(orderedTiles.size());
			shuffledTiles.add(orderedTiles.get(rand));
			orderedTiles.remove(rand);
		}
		
		for (Tiles tile : shuffledTiles) {
			System.out.println(tile.toString());
		}
		System.out.println(shuffledTiles.size());
		
		
	}

}
