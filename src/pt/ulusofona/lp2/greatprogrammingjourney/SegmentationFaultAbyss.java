package pt.ulusofona.lp2.greatprogrammingjourney;

public class SegmentationFaultAbyss extends Abyss {

    public SegmentationFaultAbyss(int position) {
        super(9, position);
    }

    @Override
    public String getName() {
        return "Segmentation Fault";
    }

    @Override
    public String getImageName() {
        return "core-dumped.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int novaPosicao = programmer.getPosicao() - 3;
        if (novaPosicao < 1) {
            novaPosicao = 1;
        }
        programmer.setPosicao(novaPosicao);
    }
}
