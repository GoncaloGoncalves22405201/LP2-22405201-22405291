package pt.ulusofona.lp2.greatprogrammingjourney;

public class TestesUnitariosToolNew extends Tool {

    public TestesUnitariosToolNew(int position) {
        super(2, position);
    }

    @Override
    public String getName() {
        return "Testes Unitários";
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