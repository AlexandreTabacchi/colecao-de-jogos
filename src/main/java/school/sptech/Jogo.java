package school.sptech;

public abstract class Jogo {

    private final Integer id;
    private final String titulo;
    private final Genero genero;
    private final String plataforma;
    private final Integer anoLancamento;
    private final Double preco;

    public Jogo(Integer id, String titulo, Genero genero, String plataforma, Integer anoLancamento, Double preco) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.anoLancamento = anoLancamento;
        this.preco = preco;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Genero getGenero() {
        return genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public Double getPreco() {
        return preco;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Jogo{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero=" + genero +
                ", plataforma='" + plataforma + '\'' +
                ", anoLancamento=" + anoLancamento +
                ", preco=" + preco +
                '}';
    }
}