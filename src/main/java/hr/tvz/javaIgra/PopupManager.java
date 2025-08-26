package hr.tvz.javaIgra;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PopupManager {
    private GameController gameController;

    public PopupManager(GameController gameController) {
        this.gameController = gameController;
    }

    public void showDiamondPopup(boolean isSetback) {
        Platform.runLater(() -> {
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setTitle(isSetback ? "Setback Opponent?" : "Use a Diamond?");

            int setbackValue = Board.getSetbackValue(gameController.getPlayer().getPosition());
            String messageText;

            if (isSetback) {
                messageText = gameController.getPlayer().getName() + ", do you want to setback your opponent by "
                        + setbackValue + " spaces?\n"
                        + "You have " + gameController.getPlayer().getDiamonds() + " diamonds.";
            } else {
                messageText = gameController.getPlayer().getName() + ", you landed on a Diamond Field!\n"
                        + "You have " + gameController.getPlayer().getDiamonds() + " diamonds.\nUse one?";
            }

            Label message = new Label(messageText);
            Button yesButton = new Button("Yes");
            Button noButton = new Button("No");

            yesButton.setOnAction(event -> {
                popupStage.close();
                if (isSetback) {
                    if (gameController.getPlayer().getDiamonds() > 0) {
                        gameController.getPlayer().useDiamond();
                        gameController.applySetbackToOpponent(setbackValue);
                    } else {
                        showNoDiamondsPopup(popupStage);
                    }
                } else {
                    if (gameController.getPlayer().getDiamonds() > 0) {
                        gameController.getPlayer().useDiamond();
                    } else {
                        System.out.println("⚠️ No diamonds left!");
                    }
                }

                if (gameController.getOpponent() != null) {
                    int opponentSetbackValue = Board.getSetbackValue(gameController.getOpponent().getPosition());
                    gameController.getOpponent().retreat(opponentSetbackValue);
                    gameController.updateStatus();
                }

                gameController.endTurn();
            });

            noButton.setOnAction(event -> {
                popupStage.close();
                gameController.endTurn();
            });

            VBox layout = new VBox(10);
            layout.getChildren().addAll(message, yesButton, noButton);
            layout.setAlignment(javafx.geometry.Pos.CENTER);

            Scene scene = new Scene(layout, 300, 150);
            popupStage.setScene(scene);
            popupStage.showAndWait();
        });
    }

    public void showNoDiamondsPopup(Stage parentPopup) {
        Stage errorPopup = new Stage();
        errorPopup.initModality(Modality.APPLICATION_MODAL);
        errorPopup.setTitle("No Diamonds!");

        Label errorMessage = new Label("⚠️ You have no diamonds left!");
        Button okButton = new Button("OK");

        okButton.setOnAction(event -> {
            errorPopup.close();
            parentPopup.close();
        });

        VBox layout = new VBox(10);
        layout.getChildren().addAll(errorMessage, okButton);
        layout.setAlignment(javafx.geometry.Pos.CENTER);

        Scene scene = new Scene(layout, 250, 120);
        errorPopup.setScene(scene);
        errorPopup.showAndWait();
    }

    public void showWinnerPopup(String winnerName) {
        Platform.runLater(() -> {
            Stage winnerPopupStage = new Stage();
            winnerPopupStage.initModality(Modality.APPLICATION_MODAL);
            winnerPopupStage.setTitle("Game Over");

            Label winnerMessage = new Label(winnerName + " wins the game!");
            Button closeButton = new Button("Close Game");

            closeButton.setOnAction(event -> {
                winnerPopupStage.close();
                gameController.returnToMainMenu();
            });

            VBox layout = new VBox(10);
            layout.getChildren().addAll(winnerMessage, closeButton);
            layout.setAlignment(javafx.geometry.Pos.CENTER);

            Scene scene = new Scene(layout, 300, 150);
            winnerPopupStage.setScene(scene);
            winnerPopupStage.showAndWait();
        });
    }
}
