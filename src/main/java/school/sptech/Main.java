package school.sptech;

public class Main {

    public static void main(String[] args) {

        Jogo jogo1 = new Jogo(
                1,
                "Red Dead Redemption 2",
                Genero.AVENTURA,
                "PC",
                2018,
                149.90
        );

        Jogo jogo2 = new Jogo(
                2,
                "Elden Ring",
                Genero.RPG,
                "PS5",
                2022,
                299.90
        );

        System.out.println("Sistema de Coleção de Jogos");
        System.out.println(jogo1);
        System.out.println(jogo2);
    }
}