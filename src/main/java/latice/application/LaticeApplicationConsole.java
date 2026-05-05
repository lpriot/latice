package latice.application;

import java.util.ArrayList;

import latice.model.TileColors;
import latice.model.TileShapes;
import latice.model.Tiles;

public class LaticeApplicationConsole {

	public static void main(String[] args) {
		System.out.println("-------------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de latice ! --");
		System.out.println("-------------------------------------------------------");
		ArrayList<Tiles> orderedTiles= new ArrayList<>();
		
		//tiles initialisation
		for (TileColors colors : TileColors.values()) {
			for (TileShapes shapes : TileShapes.values()) {
				orderedTiles.add(new Tiles(colors,shapes));
			}
		}
		for (TileColors colors : TileColors.values()) {
			for (TileShapes shapes : TileShapes.values()) {
				orderedTiles.add(new Tiles(colors,shapes));
			}
		}
		for (Tiles tiles : orderedTiles) {
			System.out.println(tiles.toString());
		}
		
		
	}

}
