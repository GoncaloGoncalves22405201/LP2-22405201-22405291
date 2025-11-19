package pt.ulusofona.lp2.greatprogrammingjourney;

public class LogicalErrorAbyss extends Abyss {

    public LogicalErrorAbyss(int position) {
        super(1, position);
    }

    @Override
    public String getName() {
        return "Logical Error";
    }

    @Override
    public String getImageName() {
        return "logic.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int lastDice = gameManager.getLastDiceValue();
        int recuar = (int) Math.floor(lastDice / 2.0);
        int novaPosicao = programmer.getPosicao() - recuar;
        if (novaPosicao < 1) {
            novaPosicao = 1;
        }
        programmer.setPosicao(novaPosicao);
    }
}
