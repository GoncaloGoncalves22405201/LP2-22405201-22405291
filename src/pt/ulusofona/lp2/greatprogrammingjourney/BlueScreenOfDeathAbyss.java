package pt.ulusofona.lp2.greatprogrammingjourney;

public class BlueScreenOfDeathAbyss extends Abyss {

    public BlueScreenOfDeathAbyss(int position) {
        super(7, position);
    }

    @Override
    public String getName() {
        return "Blue Screen of Death";
    }

    @Override
    public String getImageName() {
        return "bsod.png";
    }

    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        programmer.eliminar(gameManager.getContadorTurnos());
    }
}
