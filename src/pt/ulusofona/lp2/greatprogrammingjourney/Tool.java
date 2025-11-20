package pt.ulusofona.lp2.greatprogrammingjourney;

public abstract class Tool extends BoardElement {

    public Tool(int id, int position) {
        super(id, position);
    }

    public abstract boolean protectsAgainst(int abyssId);

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
    }

    @Override
    public boolean isAbyss() {
        return false;
    }

    @Override
    public boolean isTool() {
        return true;
    }

    public String getType() {
        return "T:" + id;
    }

    @Override
    public String toString() {
        return "T " + getId() + " @ " + getPosition();
    }
}