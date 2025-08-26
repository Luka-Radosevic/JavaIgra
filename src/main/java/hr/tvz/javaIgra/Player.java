package hr.tvz.javaIgra;

public class Player {
    private String name;
    private int position;
    private int diamonds;

    public Player(String name) {
        this.name = name;
        this.position = 0;
        this.diamonds = 3;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public int getDiamonds() {
        return diamonds;
    }

    public void advance(int steps) {
        position += steps;
    }

    public void retreat(int steps) {
        position = Math.max(0, position - steps);
    }

    public void useDiamond() {
        if (diamonds > 0) {
            diamonds--;
        }
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setDiamonds(int diamonds) {
        this.diamonds = diamonds;
    }
}
