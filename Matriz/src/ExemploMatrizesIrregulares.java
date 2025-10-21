public class ExemploMatrizesIrregulares {
    public static void main(String[] args) {
        //Matriz Irregular - cada linha pode ter tamanho diferente

        int[][] matrizIrregular = new int[3][];

        matrizIrregular[0] = new int[4]; //linha 0 tem 4 colunas
        matrizIrregular[1] = new int[2]; //linha 1 tem 2 colunas
        matrizIrregular[2] = new int[3]; //linha 2 tem 3 colunas

        //inicializando com valores

        int[][] jagged = {
                {1, 2, 3, 4},    //4 elementos
                {5, 6},          //2 elementos
                {7, 8, 9}        // 3 elementos
        };
    }
}
