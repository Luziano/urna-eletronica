public class NulosBrancos {

    private int votosNulos = 0;
    private int votosBrancos = 0;

    // Metodo para computar votos nulos
    public void receberVotoNulo() {
        votosNulos++;
    }

    // Metodo para computador votos brancos
    public void receberVotoBranco() {
        votosBrancos++;
    }

    // Retornar a quantidade de votos nulos
    public int getVotosNulos() {
        return votosNulos;
    }

    // Retornar a quantidade de votos brancos
    public int getVotosBrancos() {
        return votosBrancos;
    }

}
