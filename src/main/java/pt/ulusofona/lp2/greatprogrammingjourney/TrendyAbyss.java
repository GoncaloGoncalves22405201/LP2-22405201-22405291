package pt.ulusofona.lp2.greatprogrammingjourney;

public class TrendyAbyss extends Abyss {

    public TrendyAbyss(int position) {
        super(150, position);
    }

    @Override
    public String getName() {
        return "Trendy";
    }

    @Override
    public String getImageName() {
        return "trendy.png";
    }

    @Override
    public String toString() {
        return "A " + getId() + " @ " + getPosition();
    }

    @Override
    public void applyEffect(Programmer programmer, GameManager gameManager) {
        if (programmer.getLinguagensFavoritas().contains("Javascript")) {
            int novaPosicao = programmer.getPosicao() - 5;
            if (novaPosicao < 1) {
                novaPosicao = 1;
            }
            programmer.setPosicao(novaPosicao);
            System.out.println("Caiu na Trendy por isso recua 5 casas");
        } else {
            System.out.println("Caiu na Trendy mas safou-se");
        }
    }
}