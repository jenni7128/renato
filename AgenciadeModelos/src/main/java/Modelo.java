public class Modelo {
    private int senha;
    private String nome;
    private String genero;

    public Modelo(int senha, String nome, String genero) {
        this.senha = senha;
        this.nome = nome;
        this.genero = genero;
    }

    public String verificarSala(){
        if (genero.equalsIgnoreCase("Masculino")) {

            if (senha%2 == 0) {
                return "Sala 1" ;
            } else {
                return "Sala 3" ;
            }
        } else {
            if (senha%2 == 0) {
                return "Sala 2" ;
            } else {
                return "Sala 4" ;
            }

        }
    }

}
