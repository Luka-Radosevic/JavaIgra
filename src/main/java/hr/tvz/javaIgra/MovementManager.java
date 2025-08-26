package hr.tvz.javaIgra;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.List;

public class MovementManager {
    private final GameController gameController;

    public MovementManager(GameController gameController) {
        this.gameController = gameController;
    }

    public void drawToken() {
        if (!gameController.isPlayerTurn()) return;

        int tokenValue = (int) (Math.random() * 3) + 1;
        gameController.getPlayer().advance(tokenValue);

        String moveLog = gameController.getPlayer().getName() + " moved to position " + gameController.getPlayer().getPosition();
        gameController.getXmlHandler().addMove(moveLog);

        moveToken(gameController.getPlayerToken(), gameController.getPlayer().getPosition(), true, () -> {
            gameController.notifyOpponentMove(gameController.getPlayer().getPosition(), () -> {
                if (gameController.getPlayer().getPosition() >= 53) {
                    if (gameController.getPlayerStatus() != null) {
                        gameController.getPlayerStatus().setText(gameController.getPlayer().getName() + " wins!");
                    }
                    gameController.disableButtons();
                    gameController.notifyOpponentGameOver();
                } else {
                    gameController.updateStatus();

                    if (Board.isSetbackField(gameController.getPlayer().getPosition())) {
                        if (gameController.getDiamondPopupManager() != null) {
                            gameController.getDiamondPopupManager().showDiamondPopup(true);
                        }
                    } else if (Board.isDiamondField(gameController.getPlayer().getPosition())) {
                        if (gameController.getDiamondPopupManager() != null) {
                            gameController.getDiamondPopupManager().showDiamondPopup(true);
                        }
                    } else {
                        gameController.endTurn();
                    }
                }
            });
        });
    }

    public void resetTokensSmoothly(Runnable onFinished) {
        Platform.runLater(() -> {
            ImageView playerToken = gameController.getPlayerToken();
            ImageView opponentToken = gameController.getOpponentToken();
            Player player = gameController.getPlayer();
            Player opponent = gameController.getOpponent();

            if (playerToken == null || opponentToken == null || player == null || opponent == null) return;

            TranslateTransition playerTransition = new TranslateTransition(Duration.millis(1000), playerToken);
            playerTransition.setToX(661 - playerToken.getLayoutX());
            playerTransition.setToY(338 - playerToken.getLayoutY());

            TranslateTransition opponentTransition = new TranslateTransition(Duration.millis(1000), opponentToken);
            opponentTransition.setToX(696 - opponentToken.getLayoutX());
            opponentTransition.setToY(338 - opponentToken.getLayoutY());

            playerTransition.setOnFinished(event -> {
                player.setPosition(0);
                playerToken.setLayoutX(661);
                playerToken.setLayoutY(338);
            });

            opponentTransition.setOnFinished(event -> {
                opponent.setPosition(0);
                opponentToken.setLayoutX(696);
                opponentToken.setLayoutY(338);
                if (onFinished != null) {
                    onFinished.run();
                }
            });

            playerTransition.play();
            opponentTransition.play();
        });
    }

    public void replayGame(List<String> moves) {
        if (moves.isEmpty()) {
            System.out.println("⚠️ No moves available for replay.");
            return;
        }

        resetTokensSmoothly(() -> {
            Task<Void> replayTask = new Task<>() {
                @Override
                protected Void call() {
                    for (String move : moves) {
                        Platform.runLater(() -> replayMove(move));
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    return null;
                }
            };
            new Thread(replayTask).start();
        });
    }

    public void replayMove(String move) {
        if (move.contains("moved to position")) {
            String[] parts = move.split(" ");
            String playerName = parts[0];
            int position = Integer.parseInt(parts[parts.length - 1]);

            Platform.runLater(() -> {
                Player player = gameController.getPlayer();
                Player opponent = gameController.getOpponent();
                ImageView playerToken = gameController.getPlayerToken();
                ImageView opponentToken = gameController.getOpponentToken();

                if (player.getName().equals(playerName)) {
                    player.setPosition(position);
                    moveToken(playerToken, position, true, () -> {});
                } else {
                    opponent.setPosition(position);
                    moveToken(opponentToken, position, false, () -> {});
                }
            });
        }
    }

    static void moveToken(ImageView token, int newPosition, boolean isPlayerOne, Runnable onFinished) {
        if (token == null) return;

        double[] coordinates = Board.getPosition(newPosition, isPlayerOne);
        double newX = coordinates[0];
        double newY = coordinates[1];

        Platform.runLater(() -> {
            TranslateTransition transition = new TranslateTransition(Duration.millis(500), token);
            transition.setToX(newX - token.getLayoutX());
            transition.setToY(newY - token.getLayoutY());

            transition.setOnFinished(event -> onFinished.run());
            transition.play();
        });
    }
}
