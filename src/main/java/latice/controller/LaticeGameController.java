package latice.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import latice.model.*;

import java.util.ArrayList;
import java.util.List;

public class LaticeGameController {

    @FXML private ImageView rackCard1;
    @FXML private ImageView rackCard2;
    @FXML private ImageView rackCard3;
    @FXML private ImageView rackCard4;
    @FXML private ImageView rackCard5;

    @FXML private Label lblRoundValue;
    @FXML private Label lblPlayerValue;
    @FXML private Label lblActionValue;
    @FXML private Label lblPointsValue;
    @FXML private Label lblDeckValue;

    @FXML private GridPane gameGrid;

    private Player player1;
    private Player player2;
    private Player currentPlayer;

    private GameBoard board;

    private int round = 1;

    @FXML
    public void initialize() {

        board = new GameBoard(9, 9);

        Deck deck1 = new Deck(new ArrayList<>());
        Deck deck2 = new Deck(new ArrayList<>());
        TilesFactory.createAndDistribute(deck1, deck2);

        TilesRack rack1 = new TilesRack(deck1);
        TilesRack rack2 = new TilesRack(deck2);
        rack1.pick();
        rack2.pick();

        player1 = new Player(rack1, 0, 1);
        player2 = new Player(rack2, 0, 2);

        currentPlayer = player1;

        displayRack(currentPlayer.getTilesRack().getTiles());
        updateRightPanel();
    }

    private void updateRightPanel() {
        lblRoundValue.setText(String.valueOf(round));
        lblPlayerValue.setText("Player " + currentPlayer.getIdPlayer());
        lblActionValue.setText(String.valueOf(currentPlayer.getNbAction()));
        lblPointsValue.setText(String.valueOf(currentPlayer.getPoints()));
        lblDeckValue.setText(
                String.valueOf(currentPlayer.getTilesRack().getDeck().getTilesNumber())
        );
    }

    private void nextPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        round++;
        updateRightPanel();
        displayRack(currentPlayer.getTilesRack().getTiles());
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
        default: throw new IllegalArgumentException("unknown colour : " + color);
        }
    }
    @FXML
    private void onPlay() {

        int x = 4;
        int y = 4;
        int tileIndex = 0;

        boolean ok = currentPlayer.play(x, y, board, tileIndex);

        if (ok) {
            nextPlayer();
        }
    }

    @FXML
    private void onBuy() {
        if (currentPlayer.buy()) {
            updateRightPanel();
        }
    }

    @FXML
    private void onExchange() {
        if (currentPlayer.exchange()) {
            displayRack(currentPlayer.getTilesRack().getTiles());
            updateRightPanel();
        }
    }

    @FXML
    private void onPass() {
        currentPlayer.pass();
        nextPlayer();
    }
   
}
