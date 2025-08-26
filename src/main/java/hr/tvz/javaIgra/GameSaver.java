package hr.tvz.javaIgra;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Optional;

public class GameSaver {

    private final GameController gameController;
    private final GameXMLHandler xmlHandler;
    private static final String SAVE_FILE = "gameState.ser";
    private static final String XML_FILE = "gameMoves.xml";

    public GameSaver(GameController gameController, GameXMLHandler xmlHandler) {
        this.gameController = gameController;
        this.xmlHandler = xmlHandler;
    }

    public void saveGame() {
        Player player = gameController.getPlayer();
        Player opponent = gameController.getOpponent();
        GameController opponentController = gameController.getOpponentController();

        if (player == null || opponent == null) return;

        GameState gameState = new GameState(
                player.getPosition(), opponent.getPosition(),
                player.getDiamonds(), opponent.getDiamonds()
        );

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            out.writeObject(gameState);
            System.out.println("Game saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to save game.");
        }

        xmlHandler.saveToXML(XML_FILE, player.getName(), opponent.getName());
        Optional.ofNullable(opponentController).ifPresent(GameController::notifyGameSaved);
    }
}
