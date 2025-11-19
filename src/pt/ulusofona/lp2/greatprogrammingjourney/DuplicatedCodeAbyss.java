package pt.ulusofona.lp2.greatprogrammingjourney;

import java.util.ArrayList;

public class DuplicatedCodeAbyss extends Abyss {

    public DuplicatedCodeAbyss(int position) {
        super(5, position);
    }

    @Override
    public String getName() {
        return "Duplicated code";
    }

    @Override
    public String getImageName() {
        return "duplicated-code.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        ArrayList<Integer> historico = programmer.getHistoricoPosicoes();
        if (historico.size() >= 2) {
            int posicaoAnterior = historico.get(historico.size() - 2);
            programmer.setPosicao(posicaoAnterior);
        }
    }
}
