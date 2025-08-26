package hr.tvz.javaIgra;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.image.ImageView;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Optional;

public class GameLoader {

    private final GameController gameController;
    private final GameXMLLoader xmlLoader;
    private static final String SAVE_FILE = "gameState.ser";
    private static final String XML_FILE = "gameMoves.xml";

    public GameLoader(GameController gameController, GameXMLLoader xmlLoader) {
        this.gameController = gameController;
        this.xmlLoader = xmlLoader;
    }

    public void loadGame() {
        Task<Void> loadGameTask = new Task<>() {
            @Override
            protected Void call() {
                try {
                    xmlLoader.loadFromXML(XML_FILE);

                    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
                        GameState gameState = (GameState) in.readObject();

                        Platform.runLater(() -> {
                            applyLoadedGameState(gameState);
                            System.out.println("✅ Game loaded successfully.");
                        });

                        Optional.ofNullable(gameController.getOpponentController()).ifPresent(oc ->
                                Platform.runLater(() -> oc.updateAfterLoad(gameState)));

                    } catch (IOException | ClassNotFoundException e) {
                        e.printStackTrace();
                        System.out.println("Failed to load game.");
                    }

                } catch (Exception e) {
                    System.err.println("Error while loading XML: " + e.getMessage());
                }
                return null;
            }
        };

        new Thread(loadGameTask).start();
    }

    public void applyLoadedGameState(GameState gameState) {
        if (gameState == null) return;

        Player player = gameController.getPlayer();
        Player opponent = gameController.getOpponent();
        ImageView playerToken = gameController.getPlayerToken();
        ImageView opponentToken = gameController.getOpponentToken();

        if (player.getName().equals(xmlLoader.getPlayer())) {
            player.setPosition(gameState.getPlayerPosition());
            opponent.setPosition(gameState.getOpponentPosition());
        } else {
            player.setPosition(gameState.getOpponentPosition());
            opponent.setPosition(gameState.getPlayerPosition());
        }

        player.setDiamonds(gameState.getPlayerDiamonds());
        opponent.setDiamonds(gameState.getOpponentDiamonds());

        gameController.updateStatus();

        MovementManager.moveToken(playerToken, player.getPosition(), true, () -> {});
        MovementManager.moveToken(opponentToken, opponent.getPosition(), false, () -> {});
    }
}
