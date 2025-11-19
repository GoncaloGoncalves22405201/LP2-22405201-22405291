package pt.ulusofona.lp2.greatprogrammingjourney;

import java.util.ArrayList;

public class SecondaryEffectsAbyss extends Abyss {

    public SecondaryEffectsAbyss(int position) {
        super(6, position);
    }

    @Override
    public String getName() {
        return "Secondary Effects";
    }

    @Override
    public String getImageName() {
        return "secondary-effects.png";
    }
    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }
    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        ArrayList<Integer> historico = programmer.getHistoricoPosicoes();
        if (historico.size() >= 3) {
            int posicaoDoisMovimentosAtras = historico.get(historico.size() - 3);
            programmer.setPosicao(posicaoDoisMovimentosAtras);
        }
    }
}