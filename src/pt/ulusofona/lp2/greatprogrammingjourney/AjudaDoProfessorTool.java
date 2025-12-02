package pt.ulusofona.lp2.greatprogrammingjourney;

public class AjudaDoProfessorTool extends Tool {

    public AjudaDoProfessorTool(int position) {
        super(5, position);
    }

    @Override
    public String getName() {
        return "Ajuda Do Professor";
    }

    @Override
    public String getImageName() {
        return "ajuda-professor.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 8;
    }
}