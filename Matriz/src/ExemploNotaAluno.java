public class ExemploNotaAluno {
    public static void main(String[] args) {
        //matriz para armazenar notas de 3 alunos em 4 provas

        double[][] notas = new double[3][4];

        //preenchendo as notas
        //Aluno 0

        notas[0][0] = 7.5; //ALuno 0, Prova 0
        notas[0][1] = 8.0;
        notas[0][2] = 6.5;
        notas[0][3] = 9.0;

        //Aluno 1
        notas[1][0] = 6.0;
        notas[1][1] = 7.5;
        notas[1][2] = 8.5;
        notas[1][3] = 7.0;

        //Aluno 2
        notas[2][0] = 9.0;
        notas[2][1] = 8.5;
        notas[2][2] = 9.5;
        notas[2][3] = 10.0;

        //Exibindo todas as notas
        System.out.println("Notas dos alunos: ");
        for (int aluno = 0; aluno < notas.length; aluno++){
            System.out.println("Aluno " + (aluno + 1) + ": ");
            for (int prova = 0; prova < notas[aluno].length; prova++) {
                System.out.println(notas[aluno][prova] + " ");
            }
            System.out.println();
        }

        //calculando media de cada aluno
        System.out.println("\nMédias: ");
        for (int aluno = 0; aluno < notas.length; aluno++) {
            double soma = 0;
            for (int prova = 0; prova < notas[aluno].length; prova++) {
                soma += notas[aluno][prova];
            }
            double media = soma / notas[aluno].length;
            System.out.printf("Aluno %d: %.2f\n", (aluno + 1), media);
        }
    }
}
