package pt.ulusofona.lp2.greatprogrammingjourney;

public class ExceptionHandlingTool extends Tool {

    public ExceptionHandlingTool(int position) {
        super(3, position);
    }

    @Override
    public String getName() {
        return "Tratamento de Excepções";
    }

    @Override
    public String getImageName() {
        return "catch.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 2 || abyssId == 3;
    }
}