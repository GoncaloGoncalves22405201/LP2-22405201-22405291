package pt.ulusofona.lp2.greatprogrammingjourney;

public class UnitTestsTool extends Tool {

    public UnitTestsTool(int position) {
        super(2, position);
    }

    @Override
    public String getName() {
        return "Testes unitários";
    }

    @Override
    public String getImageName() {
        return "unit-tests.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 1 || abyssId == 4 || abyssId == 8;
    }
}