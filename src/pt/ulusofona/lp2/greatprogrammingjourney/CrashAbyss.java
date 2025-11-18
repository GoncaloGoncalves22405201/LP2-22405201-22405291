package pt.ulusofona.lp2.greatprogrammingjourney;

public class CrashAbyss extends Abyss {

    public CrashAbyss(int position) {
        super(4, position);
    }

    @Override
    public String getName() {
        return "Crash";
    }

    @Override
    public String getImageName() {
        return "crash.png";
    }

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        programmer.setPosicao(1);
    }
}