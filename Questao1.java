public class Questao1 {
    public static void main(String[] args) {
        int x, n;

        System.out.println("Digite um número inteiro: ");
        x = Integer.parseInt(System.console().readLine());
        System.out.println("Digite um número inteiro: ");
        n = Integer.parseInt(System.console().readLine());

        int resultado = potenciaRecursiva(x, n);
        System.out.println(x + " elevado a " + n + " é igual a: " + resultado);
    }

    public static int potenciaRecursiva(int x, int n) {
        if (n == 0) {
            return 1;
        } else {
            return x * potenciaRecursiva(x, n - 1);
        }
    }
}