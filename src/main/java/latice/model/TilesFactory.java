package latice.model;

import java.util.ArrayList;
import java.util.Random;

public class TilesFactory {

    public static ArrayList<Tiles> createOrderedTiles() {
        ArrayList<Tiles> orderedTiles = new ArrayList<>();
        for (TileColors color : TileColors.values()) {
            for (TileShapes shape : TileShapes.values()) {
                orderedTiles.add(new Tiles(color, shape));
                orderedTiles.add(new Tiles(color, shape));
            }
        }
        return orderedTiles;
    }

    public static ArrayList<Tiles> shuffleTiles(ArrayList<Tiles> tiles) {
        ArrayList<Tiles> remaining = new ArrayList<>(tiles);
        ArrayList<Tiles> shuffled  = new ArrayList<>();
        Random random = new Random();

        while (!remaining.isEmpty()) {
            int rand = random.nextInt(remaining.size());
            shuffled.add(remaining.get(rand));
            remaining.remove(rand);
        }
        return shuffled;
    }

    public static Deck[] splitIntoDecks(ArrayList<Tiles> shuffledTiles) {
        int total = shuffledTiles.size();
        if (total % 2 != 0) {
            throw new IllegalArgumentException(
                "The list must contain an even number of tiles received : " + total
            );
        }

        int half = total / 2;
        ArrayList<Tiles> tilesPlayerOne = new ArrayList<>(shuffledTiles.subList(0, half));
        ArrayList<Tiles> tilesPlayerTwo = new ArrayList<>(shuffledTiles.subList(half, total));

        Deck deckOne = new Deck(tilesPlayerOne.size(), tilesPlayerOne);
        Deck deckTwo = new Deck(tilesPlayerTwo.size(), tilesPlayerTwo);
        return new Deck[] { deckOne, deckTwo };
    }

    public static Tiles drawFirstTile(Deck deck) {
        if (deck.getTiles().isEmpty()) {
            return null;
        }
        Tiles drawn = deck.getTiles().get(0);
        deck.rmFirstTile();
        return drawn;
    }

    public static Deck[] createAndDistribute() {
        ArrayList<Tiles> ordered  = createOrderedTiles();
        ArrayList<Tiles> shuffled = shuffleTiles(ordered);
        return splitIntoDecks(shuffled);
    }
}