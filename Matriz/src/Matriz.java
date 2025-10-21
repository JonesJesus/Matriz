public class Matriz {
    public static void main(String[] args) {
        int [][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        //com for-each aninhado

        for (int[] linha : matriz){
            for (int elemento : linha) {
                System.out.println(elemento + " ");
            }
            System.out.println();
        }

        //com loops for aninhados

        for (int linha = 0; linha < matriz.length; linha++){
            for (int coluna = 0; coluna < matriz[linha].length; coluna++){
                System.out.println(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }
    }
}
