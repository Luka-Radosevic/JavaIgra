package hr.tvz.javaIgra;

import java.io.Serializable;

public class GameState implements Serializable {
    private static final long serialVersionUID = 1L;

    private int playerPosition, opponentPosition;
    private int playerDiamonds, opponentDiamonds;

    public GameState(int playerPosition, int opponentPosition, int playerDiamonds, int opponentDiamonds) {
        this.playerPosition = playerPosition;
        this.opponentPosition = opponentPosition;
        this.playerDiamonds = playerDiamonds;
        this.opponentDiamonds = opponentDiamonds;
    }

    public int getPlayerPosition() { return playerPosition; }
    public int getOpponentPosition() { return opponentPosition; }
    public int getPlayerDiamonds() { return playerDiamonds; }
    public int getOpponentDiamonds() { return opponentDiamonds; }
}
