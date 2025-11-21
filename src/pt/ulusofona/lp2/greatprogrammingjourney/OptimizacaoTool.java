package pt.ulusofona.lp2.greatprogrammingjourney;

public class OptimizacaoTool extends Tool {

    public OptimizacaoTool(int position) {
        super(4, position);
    }

    @Override
    public String getName() {
        return "Optimização";
    }

    @Override
    public String getImageName() {
        return "syntax.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 5 || abyssId == 6;
    }
}