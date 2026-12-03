package school.sptech;

public class JogoFisico extends Jogo {

    private final String tipoMidia;
    private final String estadoConservacao;

    public JogoFisico(Integer id, String titulo, Genero genero,
                      String plataforma, Integer anoLancamento,
                      Double preco, String tipoMidia,
                      String estadoConservacao) {

        super(id, titulo, genero, plataforma, anoLancamento, preco);

        this.tipoMidia = tipoMidia;
        this.estadoConservacao = estadoConservacao;
    }

    public String getTipoMidia() {
        return tipoMidia;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    @Override
    public String getTipo() {
        return "FISICO";
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Tipo: Físico" +
                " | Mídia: " + tipoMidia +
                " | Conservação: " + estadoConservacao;
    }
}