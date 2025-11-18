package pt.ulusofona.lp2.greatprogrammingjourney;

public class TestesUnitariosTool extends Tool {

    public TestesUnitariosTool(int position) {
        super(2, position);
    }

    @Override
    public String getName() {
        return "Testes Unitarios";
    }

    @Override
    public String getImageName() {
        return "unit-tests.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 2;
    }
}