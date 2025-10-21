public class ExemploLinhaColuna {

    //propriedades importantes
    //matriz.length: Numero de linhas
    //matriz[linha].length: numero de colunas naquela linha
    public static void main(String[] args) {
        int[][] matriz = new int[4][5];
        System.out.println("Linhas: " + matriz.length); //4
        System.out.println("Colunas na linha 0: " + matriz[0].length); //5
    }
}
