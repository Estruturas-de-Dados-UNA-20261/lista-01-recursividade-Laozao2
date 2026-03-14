public class Questao4 {
    public static void main(String[] args) {
        int[] vetor;
        int tamanho;
        int max = Integer.MIN_VALUE;

        System.out.println("Digite o tamanho do vetor:");
        tamanho = Integer.parseInt(System.console().readLine());
        vetor = new int[tamanho];

        for(int i = 0; i < vetor.length; i++) {
            System.out.println("Digite um número inteiro:");
            vetor[i] = Integer.parseInt(System.console().readLine());
        }
        System.out.println("O maior elemento do vetor é: " + maiorElemento(vetor, 0, max));

    }

    public static int maiorElemento(int[] vetor, int pos, int max) {
        if(pos == vetor.length) {
            return max;
        } else  {
            if(vetor[pos] > max) {
                max = vetor[pos];
            }
            pos++;
            return maiorElemento(vetor, pos, max);
        }
    }
}
