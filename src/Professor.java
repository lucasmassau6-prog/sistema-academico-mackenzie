public class Professor extends Pessoa implements Trabalhador {

    private String registroProfissional;
    private String titulacao;
    private int limiteHoras;

    public Professor(String nome, String cpf, String email,
                     String registroProfissional,
                     String titulacao,
                     int limiteHoras) {

        super(nome, cpf, email);

        this.registroProfissional = registroProfissional;
        this.titulacao = titulacao;
        this.limiteHoras = limiteHoras;
    }

    public String getRegistroProfissional() {
        return registroProfissional;
    }

    public String getTitulacao() {
        return titulacao;
    }

    public int getLimiteHoras() {
        return limiteHoras;
    }

    @Override
    public void exibirInformacoes() {

        System.out.println("=== PROFESSOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("E-mail: " + getEmail());
        System.out.println("Registro profissional: " + registroProfissional);
        System.out.println("Titulação: " + titulacao);
        System.out.println("Limite de horas: " + limiteHoras);
    }

    @Override
    public void trabalhar() {
        System.out.println(getNome() + " está ministrando aulas.");
    }
}