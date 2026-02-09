package pt.ulusofona.lp2.greatprogrammingjourney;

public class ProgramacaoFuncionalTool extends Tool {

    public ProgramacaoFuncionalTool(int position) {
        super(1, position);
    }

    @Override
    public String getName() {
        return "Programação Funcional";
    }

    @Override
    public String getImageName() {
        return "functional.png";
    }

    @Override
    public boolean protectsAgainst(int abyssId) {
        return abyssId == 6 || abyssId == 8;
    }
}