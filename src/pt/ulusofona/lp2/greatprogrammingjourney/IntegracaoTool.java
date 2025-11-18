package pt.ulusofona.lp2.greatprogrammingjourney;

public class IntegracaoTool extends Tool {

    public IntegracaoTool(int position) {
        super(5, position);
    }

    @Override
    public String getName() {
        return "Integração";
    }

    @Override
    public String getImageName() {
        return "IDE.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 4;
    }
}