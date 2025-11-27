package pt.ulusofona.lp2.greatprogrammingjourney;

public class StackOverflowAbyss extends Abyss {

    public StackOverflowAbyss(int position) {
        super(10, position);
    }

    @Override
    public String getName() {
        return "Stack Overflow";
    }

    @Override
    public String getImageName() {
        return "stack-overflow.png";
    }

    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int novaPosicao = programmer.getPosicao() - 5;
        if (novaPosicao < 1) {
            novaPosicao = 1;
        }
        programmer.setPosicao(novaPosicao);
        
        programmer.getFerramentas().clear();
    }
}