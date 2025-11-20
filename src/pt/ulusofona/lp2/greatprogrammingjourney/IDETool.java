package pt.ulusofona.lp2.greatprogrammingjourney;

public class IDETool extends Tool {

    public IDETool(int position) {
        super(5, position);
    }

    @Override
    public String getName() {
        return "IDE";
    }

    @Override
    public String getImageName() {
        return "ide.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 0 || abyssId == 8;
    }
}