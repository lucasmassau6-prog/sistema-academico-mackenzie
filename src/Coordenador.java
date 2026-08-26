public class Coordenador extends Professor {

    private String departamento;

    public Coordenador(String nome, String cpf, String email,
                       String registroProfissional,
                       String titulacao,
                       int limiteHoras,
                       String departamento) {

        super(nome, cpf, email,
              registroProfissional,
              titulacao,
              limiteHoras);

        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public void exibirInformacoes() {

        System.out.println("=== COORDENADOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("E-mail: " + getEmail());
        System.out.println("Registro profissional: " + getRegistroProfissional());
        System.out.println("Titulação: " + getTitulacao());
        System.out.println("Limite de horas: " + getLimiteHoras());
        System.out.println("Departamento: " + departamento);
    }

    @Override
    public void trabalhar() {
        System.out.println(
            getNome() + " está gerenciando o departamento de " + departamento + "."
        );
    }
}