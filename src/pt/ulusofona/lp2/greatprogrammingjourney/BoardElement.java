package pt.ulusofona.lp2.greatprogrammingjourney;

public abstract class BoardElement {

    protected int id;
    protected int position;

    public BoardElement(int id, int position) {
        this.id = id;
        this.position = position;
    }

    public abstract String getName();

    public abstract String getImageName();

    public abstract void applyEffect(Programmer programmer, GameManager gameManager);

    public abstract boolean isAbyss();

    public abstract boolean isTool();

    public int getId() {
        return id;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}