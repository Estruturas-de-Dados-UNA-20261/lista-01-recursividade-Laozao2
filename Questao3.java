public class Questao3 {
    public static void main(String[] args) {
        int num;

        System.out.println("Digite um número inteiro:");
        num = Integer.parseInt(System.console().readLine());
        System.out.println("O número " + num + " em binário é: " + converteBinario(num));

    }

    public static int converteBinario(int num) {
        if(num == 1 || num == 0) {
            return num;
        } else {
            return (num % 2) + 10 * converteBinario(num / 2);
        }
    }
}
