package pt.ulusofona.lp2.greatprogrammingjourney;

public class FileNotFoundExceptionAbyss extends Abyss {

    public FileNotFoundExceptionAbyss(int position) {
        super(3, position);
    }

    @Override
    public String getName() {
        return "FileNotFoundException";
    }

    @Override
    public String getImageName() {
        return "file-not-found-exception.png";
    }

    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int novaPosicao = programmer.getPosicao() - 3;  // MUDANÇA: era -1, agora é -3
        if (novaPosicao < 1) {
            novaPosicao = 1;
        }
        programmer.setPosicao(novaPosicao);
    }
}