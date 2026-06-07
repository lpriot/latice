package latice.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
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

    private static final DataFormat TILE_FORMAT = new DataFormat("latice/tile-index");

    private Player player1;
    private Player player2;
    private Player currentPlayer;

    private int round = 1;
    private boolean playMode = false;
    private GameBoard board;

    @FXML
    public void initialize() {
    	board = new GameBoard(9,9);
        Deck deckPlayerOne = new Deck(new ArrayList<>());
        Deck deckPlayerTwo = new Deck(new ArrayList<>());
        TilesFactory tilesFactory = new TilesFactory();
        tilesFactory.createAndDistribute(deckPlayerOne, deckPlayerTwo);

        TilesRack rackPlayerOne = new TilesRack(deckPlayerOne);
        TilesRack rackPlayerTwo = new TilesRack(deckPlayerTwo);
        rackPlayerOne.pick();
        rackPlayerTwo.pick();

        player1 = new Player(rackPlayerOne, 0, 1);
        player2 = new Player(rackPlayerTwo, 0, 2);

        currentPlayer = player1;

        displayRack(currentPlayer.getTilesRack().getTiles());
        updateRightPanel();
        setupBoardTargets();
    }

    private void updateRightPanel() {
        lblRoundValue.setText(String.valueOf(round));
        lblPlayerValue.setText("Player " + currentPlayer.getIdPlayer());
        lblActionValue.setText(String.valueOf(currentPlayer.getNbAction()));
        lblPointsValue.setText(String.valueOf(currentPlayer.getPoints()));
        lblDeckValue.setText(String.valueOf(currentPlayer.getTilesRack().getDeck().getTilesNumber()));
    }

    private void nextPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        currentPlayer.setNbAction(1);
        currentPlayer.getTilesRack().pick();
        round++;
        clearRackHighlight();
        displayRack(currentPlayer.getTilesRack().getTiles());
        updateRightPanel();
    }

    @FXML
    private void onBtnPlay() {
        if (currentPlayer.getNbAction() >= 1) {
            playMode = true;
            highlightRack(true);
        } else {
            highlightRack(false);
        }
    }

    @FXML
    private void onBuy() {
        cancelPlayMode(); // annule le DnD si play était actif
        if (currentPlayer.buy()) {
            updateRightPanel();
        }
    }

    @FXML
    private void onExchange() {
        cancelPlayMode(); // annule le DnD si play était actif
        if (currentPlayer.exchange()) {
            displayRack(currentPlayer.getTilesRack().getTiles());
            updateRightPanel();
        }
    }

    @FXML
    private void onPass() {
        cancelPlayMode(); // annule le DnD si play était actif
        currentPlayer.pass();
        nextPlayer();
    }

    private void displayRack(ArrayList<Tiles> tiles) {
        List<ImageView> slots = List.of(rackCard1, rackCard2, rackCard3, rackCard4, rackCard5);

        for (int i = 0; i < slots.size(); i++) {
            ImageView slot = slots.get(i);
            if (i < tiles.size()) {
                slot.setImage(loadTileImage(tiles.get(i)));
                setupDragSource(slot, i);
            } else {
                slot.setImage(null);
                slot.setOnDragDetected(null);
            }
        }
    }

    private void highlightRack(boolean canPlay) {
        List<ImageView> slots = List.of(rackCard1, rackCard2, rackCard3, rackCard4, rackCard5);
        String style = canPlay
            ? "-fx-effect: dropshadow(gaussian, limegreen, 12, 0.8, 0, 0);"
            : "-fx-effect: dropshadow(gaussian, red, 12, 0.8, 0, 0);";
        slots.forEach(s -> s.setStyle(style));
    }

    private void clearRackHighlight() {
        List.of(rackCard1, rackCard2, rackCard3, rackCard4, rackCard5)
            .forEach(s -> s.setStyle(""));
    }

    private void setupDragSource(ImageView iv, int tileIndex) {
        iv.setOnDragDetected(event -> {
            if (!playMode) {
                event.consume();
                return;
            }
            Dragboard db = iv.startDragAndDrop(TransferMode.MOVE);
            db.setDragView(iv.getImage(), 25, 25);

            ClipboardContent content = new ClipboardContent();
            content.put(TILE_FORMAT, tileIndex);
            db.setContent(content);

            event.consume();
        });
    }

    private void setupBoardTargets() {
        gameGrid.getChildren().forEach(node -> {
            if (node instanceof ImageView cellIV) {

                cellIV.setOnDragOver(event -> {
                    if (playMode
                            && event.getGestureSource() != cellIV
                            && event.getDragboard().hasContent(TILE_FORMAT)
                            && cellIV.getUserData() == null) {                  	
                    		event.acceptTransferModes(TransferMode.MOVE);
                    }
                    event.consume();
                });

                cellIV.setOnDragEntered(event -> { 
                    if (playMode
                            && event.getDragboard().hasContent(TILE_FORMAT)
                            && cellIV.getUserData() == null) {

                        Integer col = GridPane.getColumnIndex(cellIV);
                        Integer row = GridPane.getRowIndex(cellIV);
                        int x = (col == null) ? 0 : col;
                        int y = (row == null) ? 0 : row;

                        int tileIndex = (int) event.getDragboard().getContent(TILE_FORMAT);
                        Tiles tile = currentPlayer.getTilesRack().getTiles().get(tileIndex);

                        if (board.isValidPlacement(x, y, tile)) {
                            cellIV.setStyle("-fx-effect: dropshadow(gaussian, limegreen, 10, 0.8, 0, 0);");
                            System.out.println("Valid placement at (" + x + ", " + y + ")");
                        } else {
                            cellIV.setStyle("-fx-effect: dropshadow(gaussian, red, 10, 0.8, 0, 0);");
                            System.out.println("Invalid placement at (" + x + ", " + y + ")");
                        }
                    }
                    event.consume();
                });

                cellIV.setOnDragExited(event -> {
                    cellIV.setStyle("");
                    event.consume();
                });

                cellIV.setOnDragDropped(event -> {
                    Dragboard db = event.getDragboard();
                    boolean success = false;
                    int tileIndex = (int) db.getContent(TILE_FORMAT);
                    Integer col = GridPane.getColumnIndex(cellIV);
                    Integer row = GridPane.getRowIndex(cellIV);
                    int x = (col == null) ? 0 : col;
                    int y = (row == null) ? 0 : row;
                	Tiles currentTile = currentPlayer.getTilesRack().getTiles().get(tileIndex);
                	
                    if (playMode && db.hasContent(TILE_FORMAT)&& board.isValidPlacement(x, y, currentTile)) {
                        ArrayList<Tiles> rack = currentPlayer.getTilesRack().getTiles();

                        if (tileIndex < rack.size()) {
                        	
                            Tiles tile = rack.get(tileIndex);

                            cellIV.setImage(loadTileImage(tile));
                            cellIV.setUserData(tile);
                            

                            currentPlayer.play(x, y, board, tileIndex);
                            currentPlayer.getTilesRack().rmTile(tileIndex);
                            currentPlayer.decrementAction();

                            displayRack(currentPlayer.getTilesRack().getTiles());
                            updateRightPanel();

                            playMode = false;
                            clearRackHighlight();
                            

                        	
                        	success =true;
                        	

                        } 
                    }

                    event.setDropCompleted(success);
                    event.consume();
                });
            }
        });
    }

    private Image loadTileImage(Tiles tile) {
        String imagePath = "/latice/view/tile/" + getImageName(tile);
        return new Image(getClass().getResourceAsStream(imagePath));
    }

    private String getImageName(Tiles tile) {
        String shape = tile.getShapes().name().toLowerCase();
        String color = getColorCode(tile.getColors());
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

    private void cancelPlayMode() {
    	playMode = false;
    	clearRackHighlight();
    }
}
