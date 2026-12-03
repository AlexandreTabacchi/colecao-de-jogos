package school.sptech;

public class JogoDigital extends Jogo {

    private final String lojaDigital;
    private final Double tamanhoGB;

    public JogoDigital(Integer id, String titulo, Genero genero, String plataforma, Integer anoLancamento, Double preco, String lojaDigital, Double tamanhoGB) {
        super(id, titulo, genero, plataforma, anoLancamento, preco);

        this.lojaDigital = lojaDigital;
        this.tamanhoGB = tamanhoGB;
    }

    public String getLojaDigital() {
        return lojaDigital;
    }

    public Double getTamanhoGB() {
        return tamanhoGB;
    }

    @Override
    public String getTipo() {
        return "DIGITAL";
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Tipo: Digital" +
                " | Loja: " + lojaDigital +
                " | Tamanho: " + tamanhoGB + " GB";
    }
}