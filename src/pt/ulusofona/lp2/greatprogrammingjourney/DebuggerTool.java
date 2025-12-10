package pt.ulusofona.lp2.greatprogrammingjourney;

public class DebuggerTool extends Tool {

    public DebuggerTool(int position) {
        super(6, position);
    }

    @Override
    public String getName() {
        return "Debugger";
    }

    @Override
    public String getImageName() {
        return "debugger.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 10;
    }

    @Override
    public String toString() {
        return "T " + getId() + " @ " + getPosition();
    }
}