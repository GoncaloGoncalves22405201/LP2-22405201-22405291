package pt.ulusofona.lp2.greatprogrammingjourney;

public class ExceptionAbyss extends Abyss {

    public ExceptionAbyss(int position) {
        super(2, position);
    }

    @Override
    public String getName() {
        return "Exception";
    }

    @Override
    public String getImageName() {
        return "exception.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int novaPosicao = programmer.getPosicao() - 2;
        if (novaPosicao < 1) {
            novaPosicao = 1;
        }
        programmer.setPosicao(novaPosicao);
    }
}
