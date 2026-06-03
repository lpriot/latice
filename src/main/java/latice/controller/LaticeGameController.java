package latice.controller;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import latice.model.*;

import java.util.ArrayList;
import java.util.List;

public class LaticeGameController {

    // --- Rack du joueur 1 (bottom) ---
    @FXML private ImageView rackCard1;
    @FXML private ImageView rackCard2;
    @FXML private ImageView rackCard3;
    @FXML private ImageView rackCard4;
    @FXML private ImageView rackCard5;

    // --- Modèle ---
    private Player player1;
    private Player player2;

    @FXML
    public void initialize() {
        // Création des decks et distribution
        Deck deck1 = new Deck(new ArrayList<>());
        Deck deck2 = new Deck(new ArrayList<>());
        TilesFactory.createAndDistribute(deck1, deck2);

        // Création des racks et remplissage
        TilesRack rack1 = new TilesRack(deck1);
        TilesRack rack2 = new TilesRack(deck2);
        rack1.pick();
        rack2.pick();

        // Création des joueurs
        player1 = new Player(rack1, 0, 1);
        player2 = new Player(rack2, 0, 2);

        // Affichage du rack de player1
        displayRack(player1.getTilesRack().getTiles());
    }

    private void displayRack(ArrayList<Tiles> tiles) {
        List<ImageView> slots = List.of(rackCard1, rackCard2, rackCard3, rackCard4, rackCard5);

        for (int i = 0; i < slots.size(); i++) {
            if (i < tiles.size()) {
                Tiles tile = tiles.get(i);
                String imagePath = "/latice/view/tile/" + getImageName(tile);
                Image img = new Image(getClass().getResourceAsStream(imagePath));
                slots.get(i).setImage(img);
            } else {
                slots.get(i).setImage(null);
            }
        }
    }

    private String getImageName(Tiles tile) {
        String shape = tile.getShapes().name().toLowerCase();   // "bird", "feather", etc.
        String color = getColorCode(tile.getColors());           // "g", "y", etc.
        return shape + "_" + color + ".png";
    }

    private String getColorCode(TileColors color) {
        switch (color) {
            case GREEN:   return "g";
            case MAGENTA: return "m";
            case NAVY:    return "n";
            case RED:     return "r";
            case TEAL:    return "t";
            case YELLOW:  return "y";
            default: throw new IllegalArgumentException("Couleur inconnue : " + color);
        }
    }
}