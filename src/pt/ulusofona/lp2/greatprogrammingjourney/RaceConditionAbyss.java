package pt.ulusofona.lp2.greatprogrammingjourney;

import java.util.Random;

public class RaceConditionAbyss extends Abyss {

    private Random random;

    public RaceConditionAbyss(int position) {
        super(10, position);
        this.random = new Random();
    }

    @Override
    public String getName() {
        return "Race Condition";
    }

    @Override
    public String getImageName() {
        return "race-condition.png";
    }

    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        int chance = random.nextInt(100);

        if (chance < 50) {
            // 50% - Recua 4 casas
            int novaPosicao = programmer.getPosicao() - 4;
            if (novaPosicao < 1) {
                novaPosicao = 1;
            }
            programmer.setPosicao(novaPosicao);
        } else if (chance < 80) {
            // 30% - Fica preso (deadlock)
            programmer.setPreso(true);
            programmer.setEstado("Preso");
        } else {
            // 20% - Troca de posição com outro jogador
            java.util.ArrayList<Programmer> outrosJogadores = new java.util.ArrayList<>();
            for (Programmer p : gameManager.jogadores) {
                if (p.getId() != programmer.getId() && p.isAlive()) {
                    outrosJogadores.add(p);
                }
            }

            if (!outrosJogadores.isEmpty()) {
                Programmer outroJogador = outrosJogadores.get(random.nextInt(outrosJogadores.size()));
                int tempPosicao = programmer.getPosicao();
                programmer.setPosicao(outroJogador.getPosicao());
                outroJogador.setPosicao(tempPosicao);
            } else {
                // Se não há outros jogadores, recua 2 casas
                int novaPosicao = programmer.getPosicao() - 2;
                if (novaPosicao < 1) {
                    novaPosicao = 1;
                }
                programmer.setPosicao(novaPosicao);
            }
        }
    }
}