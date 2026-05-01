public class Candidato extends Pessoa {

    // Dados do candidato
    private int numero;
    private int numeroVotos = 0;
    private String partido;
    private Cargo cargo;

    // Metodo para criar um objeto Candidato
    public Candidato (String nome, int numero, String partido, Cargo cargo) {
        this.nome = nome;
        this.numero = numero;
        this.partido = partido;
        this.cargo = cargo;
    }

    // Metodo para retornar o numero do candidato
    public int getNumero() {
        return numero;
    }

    // Metodo para retornar o partido do candidato
    public String getPartido() {
        return partido;
    }

    // Metodo para o candidato receber um voto
    public void receberVoto() {
        numeroVotos++;
    }

    // Metodo para retornar o numero de votos do candidato
    public int getNumeroVotos() {
        return numeroVotos;
    }
}
