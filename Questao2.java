public class Questao2 {
    public static void main(String[] args) {
        int n;
        System.out.println("Digite a quantidade de números inteiros: ");
        n = Integer.parseInt(System.console().readLine());
        System.out.println(sequenciaInversa(n));

    }

    public static String sequenciaInversa(int n) {
        if(n == 0) {
            return "";
        } else {
            System.out.println("Digite um número inteiro: ");
            int aux = Integer.parseInt(System.console().readLine());
            return sequenciaInversa(n - 1) + " " + aux;
        }
    }
}
