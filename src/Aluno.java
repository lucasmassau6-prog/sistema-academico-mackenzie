public class Aluno extends Pessoa {

    private String ra;
    private String curso;
    private int anoIngresso;

    public Aluno(String nome, String cpf, String email,
                 String ra, String curso, int anoIngresso) {

        super(nome, cpf, email);

        this.ra = ra;
        this.curso = curso;
        this.anoIngresso = anoIngresso;
    }

    public String getRa() {
        return ra;
    }

    public String getCurso() {
        return curso;
    }

    public int getAnoIngresso() {
        return anoIngresso;
    }

    @Override
    public void exibirInformacoes() {

        System.out.println("=== ALUNO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("E-mail: " + getEmail());
        System.out.println("RA: " + ra);
        System.out.println("Curso: " + curso);
        System.out.println("Ano de ingresso: " + anoIngresso);
    }
}