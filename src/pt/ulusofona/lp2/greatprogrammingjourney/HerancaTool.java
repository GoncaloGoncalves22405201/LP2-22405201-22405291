package pt.ulusofona.lp2.greatprogrammingjourney;

public class HerancaTool extends Tool {

    public HerancaTool(int position) {
        super(0, position);
    }

    @Override
    public String getName() {
        return "HeranÃ§a";
    }

    @Override
    public String getImageName() {
        return "inheritance.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 5;
    }
}
