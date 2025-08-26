package hr.tvz.javaIgra;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Pos;

import java.util.Optional;

public class MainMenuController {

    @FXML
    private Button joinGameButton;

    @FXML
    public void joinGame() {
        try {
            Stage promptStage = new Stage();
            promptStage.initModality(Modality.APPLICATION_MODAL);
            promptStage.setTitle("Enter Player Names");

            TextField player1NameField = new TextField();
            player1NameField.setPromptText("Player 1 Name");

            TextField player2NameField = new TextField();
            player2NameField.setPromptText("Player 2 Name");

            Button confirmButton = new Button("Start Game");
            confirmButton.setOnAction(event -> {
                String player1Name = player1NameField.getText().trim();
                String player2Name = player2NameField.getText().trim();

                if (player1Name.isEmpty() || player2Name.isEmpty()) {
                    showErrorAlert("Invalid Input", "Both players must enter their names!");
                } else {
                    promptStage.close();
                    startGame(player1Name, player2Name);
                }
            });

            VBox layout = new VBox(10);
            layout.getChildren().addAll(
                    new Text("Enter the names of the players:"),
                    new HBox(10, new Text("Player 1:"), player1NameField),
                    new HBox(10, new Text("Player 2:"), player2NameField),
                    confirmButton
            );
            layout.setAlignment(Pos.CENTER);
            layout.setPrefSize(400, 200);

            Scene promptScene = new Scene(layout);
            promptStage.setScene(promptScene);
            promptStage.showAndWait();
        } catch (Exception e) {
            showErrorAlert("Error Starting Game", "An unexpected error occurred while starting the game.");
            e.printStackTrace();
        }
    }

    private void startGame(String player1Name, String player2Name) {
        try {
            FXMLLoader loader1 = new FXMLLoader(getClass().getResource("gameView.fxml"));
            Parent root1 = loader1.load();
            Stage stage1 = new Stage();
            stage1.setScene(new Scene(root1, 1408, 1017));
            stage1.setTitle("Quacks of Quedlinburg - " + player1Name);

            FXMLLoader loader2 = new FXMLLoader(getClass().getResource("gameView.fxml"));
            Parent root2 = loader2.load();
            Stage stage2 = new Stage();
            stage2.setScene(new Scene(root2, 1408, 1017));
            stage2.setTitle("Quacks of Quedlinburg - " + player2Name);

            GameController player1Controller = loader1.getController();
            GameController player2Controller = loader2.getController();

            player1Controller.initialize(player1Name, player2Name, stage1);
            player2Controller.initialize(player2Name, player1Name, stage2);

            player1Controller.setOpponentController(player2Controller);
            player2Controller.setOpponentController(player1Controller);

            player1Controller.startTurn();

            stage1.show();
            stage2.show();

            Optional.ofNullable(joinGameButton)
                    .map(button -> (Stage) button.getScene().getWindow())
                    .ifPresent(Stage::close);

        } catch (Exception e) {
            showErrorAlert("Error Loading Game", "An error occurred while trying to start the game.");
            e.printStackTrace();
        }
    }

    @FXML
    public void showInstructions() {
        try {
            Stage instructionsStage = new Stage();
            instructionsStage.initModality(Modality.APPLICATION_MODAL);
            instructionsStage.setTitle("Game Instructions");

            Text instructionsText = new Text(
                    "Quacks of Quedlinburg Rules:\n\n" +
                            "1. Each player has 3 diamonds.\n" +
                            "2. Draw a token with the number 1, 2, or 3.\n" +
                            "3. Advance on the board based on the token number.\n" +
                            "4. Use diamonds strategically to set back your opponent.\n" +
                            "5. First player to reach position 35 wins the game."
            );
            instructionsText.setWrappingWidth(400);

            Button closeButton = new Button("Close");
            closeButton.setOnAction(event -> instructionsStage.close());

            VBox layout = new VBox(10, instructionsText, closeButton);
            layout.setAlignment(Pos.CENTER);
            layout.setPrefSize(450, 300);

            Scene scene = new Scene(layout);
            instructionsStage.setScene(scene);
            instructionsStage.showAndWait();
        } catch (Exception e) {
            showErrorAlert("Error Displaying Instructions", "An error occurred while trying to show the instructions.");
            e.printStackTrace();
        }
    }

    @FXML
    public void quitGame() {
        System.exit(0);
    }

    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText("");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
