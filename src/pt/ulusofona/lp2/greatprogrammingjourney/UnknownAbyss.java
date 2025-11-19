package pt.ulusofona.lp2.greatprogrammingjourney;

public class UnknownAbyss extends Abyss {

    public UnknownAbyss(int position) {
        super(0, position);
    }

    @Override
    public String getName() {
        return "Erro de sintaxe";
    }

    @Override
    public String getImageName() {
        return "unknownPiece.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int novaPosicao = programmer.getPosicao() - 1;
        if (novaPosicao < 1) {
            novaPosicao = 1;
        }
        programmer.setPosicao(novaPosicao);
    }
}