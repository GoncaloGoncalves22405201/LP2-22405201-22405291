package pt.ulusofona.lp2.greatprogrammingjourney;

public class DebuggingTool extends Tool {

    public DebuggingTool(int position) {
        super(3, position);
    }

    @Override
    public String getName() {
        return "Debugging";
    }

    @Override
    public String getImageName() {
        return "catch.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 3;
    }
}