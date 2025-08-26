package hr.tvz.javaIgra;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainMenuManager {

    private final GameController gameController;

    public MainMenuManager(GameController gameController) {
        this.gameController = gameController;
    }

    public void openMainMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("mainMenu.fxml"));
            Parent root = loader.load();
            Stage mainMenuStage = new Stage();
            mainMenuStage.setScene(new Scene(root));
            mainMenuStage.setTitle("Main Menu");
            mainMenuStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnToMainMenu() {
        Platform.runLater(() -> {
            if (gameController.getOpponentController() != null && gameController.getOpponentController().getGameStage() != null) {
                gameController.getOpponentController().getGameStage().close();
            }
            if (gameController.getGameStage() != null) {
                gameController.getGameStage().close();
            }
            openMainMenu();
        });
    }
}
