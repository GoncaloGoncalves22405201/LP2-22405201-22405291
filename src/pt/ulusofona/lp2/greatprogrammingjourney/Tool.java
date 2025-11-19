package pt.ulusofona.lp2.greatprogrammingjourney;

public abstract class Tool extends BoardElement {

    public Tool(int id, int position) {
        super(id, position);
    }

    public String getType() {
        return "T:" + id;
    }

    public abstract boolean protectsAgainst(int abyssId);

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
    }

    @Override
    public String toString() {
        return "T:" + getId() + " @ " + getPosition();
    }

    @Override
    public boolean isAbyss() {
        return false;
    }

    @Override
    public boolean isTool() {
        return true;
    }
}