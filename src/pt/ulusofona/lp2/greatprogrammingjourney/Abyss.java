package pt.ulusofona.lp2.greatprogrammingjourney;

public abstract class Abyss extends BoardElement {

    public Abyss(int id, int position) {
        super(id, position);
    }

    public String getType() {
        return "A:" + id;
    }

    @Override
    public boolean isAbyss() {
        return true;
    }

    @Override
    public boolean isTool() {
        return false;
    }

    @Override
    public String toString() {
        return "A:" + getId() + " @ " + getPosition();
    }
}