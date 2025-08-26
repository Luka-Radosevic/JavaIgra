package hr.tvz.javaIgra;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.util.Optional;

public class GameController {

    @FXML
    private Label playerStatus, opponentStatus, turnStatus;
    @FXML
    private Button drawTokenButton;
    @FXML
    private ImageView playerToken, opponentToken;

    private boolean isPlayerTurn;
    private GameController opponentController;
    private PopupManager diamondPopupManager;
    private Player player, opponent;
    private Stage gameStage;
    private GameXMLHandler xmlHandler;
    private GameXMLLoader xmlLoader;
    private MovementManager movementManager;
    private GameLoader gameLoader;
    private GameSaver gameSaver;
    private MainMenuManager mainMenuManager;

    public void initialize(String playerName, String opponentName, Stage gameStage) {
        this.player = new Player(playerName);
        this.opponent = new Player(opponentName);
        this.gameStage = gameStage;
        this.isPlayerTurn = false;
        this.diamondPopupManager = new PopupManager(this);
        this.movementManager = new MovementManager(this);
        this.xmlHandler = new GameXMLHandler();
        this.xmlLoader = new GameXMLLoader();
        this.gameLoader = new GameLoader(this, xmlLoader);
        this.gameSaver = new GameSaver(this, xmlHandler);
        this.mainMenuManager = new MainMenuManager(this);

        updateStatus();
        MovementManager.moveToken(playerToken, 0, true, () -> {});
        MovementManager.moveToken(opponentToken, 0, false, () -> {});

        Optional.ofNullable(opponentStatus).ifPresent(label -> label.setText(opponent.getName() + " is at position 0"));
        updateTurnStatus();
    }

    @FXML
    public void saveGame() {gameSaver.saveGame();}
    public void notifyGameSaved() {
        Platform.runLater(this::updateStatus);
    }
    public void loadGame() {gameLoader.loadGame();}
    public void updateAfterLoad(GameState gameState) {
        Platform.runLater(() -> gameLoader.applyLoadedGameState(gameState));
    }

    @FXML
    public void replayGame() {
        movementManager.replayGame(xmlLoader.getLoadedMoves());
    }

    public boolean isPlayerTurn() {return isPlayerTurn;}
    public GameXMLHandler getXmlHandler() {return xmlHandler;}
    public GameController getOpponentController() {return opponentController;}
    public Player getPlayer() {return player;}
    public Player getOpponent() {return opponent;}
    public ImageView getPlayerToken() {return playerToken;}
    public ImageView getOpponentToken() {return opponentToken;}
    public Label getPlayerStatus() {return playerStatus;}
    public PopupManager getDiamondPopupManager() {return diamondPopupManager;}
    public Stage getGameStage() {return gameStage;}
    public void setOpponentController(GameController opponentController) {
        this.opponentController = opponentController;
    }

    @FXML
    public void drawToken() {movementManager.drawToken();}

    void applySetbackToOpponent(int setbackValue) {
        if (opponentController != null) {
            opponentController.retreatPlayer(setbackValue);
        }
        endTurn();
    }

    public void startTurn() {
        isPlayerTurn = true;
        updateTurnStatus();
    }

    void endTurn() {
        isPlayerTurn = false;
        updateTurnStatus();

        if (opponentController != null) {
            opponentController.startTurn();
        }
    }

    void updateStatus() {
        Platform.runLater(() -> {
            playerStatus.setText(player.getName() + " - Position: " + player.getPosition());
            opponentStatus.setText(opponent.getName() + " - Position: " + opponent.getPosition());
        });
    }

    private void updateTurnStatus() {
        if (turnStatus == null || drawTokenButton == null) return;
        if (isPlayerTurn) {
            turnStatus.setText("It's your turn!");
            drawTokenButton.setDisable(false);
        } else {
            turnStatus.setText("Waiting for opponent's move...");
            drawTokenButton.setDisable(true);
        }
    }

    public void notifyOpponentMove(int opponentNewPosition, Runnable onFinished) {
        if (opponentController != null) {
            opponentController.updateOpponentStatus(player.getName(), opponentNewPosition, onFinished);
        } else if (onFinished != null) {
            onFinished.run();
        }
    }

    public void updateOpponentStatus(String opponentName, int opponentPosition, Runnable onFinished) {
        if (opponent != null) {
            opponent.setPosition(opponentPosition);
            String moveLog = opponent.getName() + " moved to position " + opponent.getPosition();
            xmlHandler.addMove(moveLog);
        }

        if (opponentStatus != null) {
            Platform.runLater(() -> {
                opponentStatus.setText(opponentName + " is at position " + opponentPosition);
                MovementManager.moveToken(opponentToken, opponentPosition, false, onFinished);
            });
        }
    }

    public void retreatPlayer(int steps) {
        player.retreat(steps);
        updateStatus();
        MovementManager.moveToken(playerToken, player.getPosition(), true, () -> {});
        notifyOpponentRetreat(player.getPosition());
    }

    private void notifyOpponentRetreat(int newOpponentPosition) {
        if (opponentController != null) {
            opponentController.updateOpponentStatus(player.getName(), newOpponentPosition, () -> {});
        }
    }

    void notifyOpponentGameOver() {
        if (opponentController != null) {
            opponentController.gameOver(player.getName());
        }
    }

    @FXML
    public void returnToMainMenu() {
        mainMenuManager.returnToMainMenu();
    }

    public void gameOver(String winnerName) {
        if (turnStatus != null) {
            turnStatus.setText(winnerName + " wins the game!");
        }
        disableButtons();
        diamondPopupManager.showWinnerPopup(winnerName);
    }

    void disableButtons() {
        if (drawTokenButton != null) drawTokenButton.setDisable(true);
    }
}