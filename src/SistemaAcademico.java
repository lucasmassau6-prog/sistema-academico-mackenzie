public class SistemaAcademico {

    public static void main(String[] args) {

        Aluno aluno = new Aluno(
                "Lucas Massau",
                "123.456.789-00",
                "lucas@mackenzista.com.br",
                "12600001",
                "Analise e Desenvolvimento de Sistemas",
                2025
        );

        Professor professor = new Professor(
                "Gildasio Silva",
                "987.654.321-00",
                "Gildasio@mackenzie.br",
                "PROF001",
                "Doutor",
                40
        );

        Coordenador coordenador = new Coordenador(
                "Isabelle Souza",
                "111.222.333-44",
                "isabelle@mackenzie.br",
                "PROF002",
                "Doutora",
                40,
                "Administração"
        );

        aluno.exibirInformacoes();

        System.out.println();

        professor.exibirInformacoes();
        professor.trabalhar();

        System.out.println();

        coordenador.exibirInformacoes();
        coordenador.trabalhar();
    }
}