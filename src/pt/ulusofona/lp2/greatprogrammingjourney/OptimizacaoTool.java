package pt.ulusofona.lp2.greatprogrammingjourney;

public class OptimizacaoTool extends Tool {

    public OptimizacaoTool(int position) {
        super(4, position);
    }

    @Override
    public String getName() {
        return "Optimizacao";
    }

    @Override
    public String getImageName() {
        return "syntax.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 6;
    }
}