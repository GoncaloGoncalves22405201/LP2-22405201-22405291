package pt.ulusofona.lp2.greatprogrammingjourney;

public class InfiniteLoopAbyss extends Abyss {

    public InfiniteLoopAbyss(int position) {
        super(8, position);
    }

    @Override
    public String getName() {
        return "Infinite loop";
    }

    @Override
    public String getImageName() {
        return "infinite-loop.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        programmer.setPreso(true);
        programmer.setEstado("Preso");
    }
}