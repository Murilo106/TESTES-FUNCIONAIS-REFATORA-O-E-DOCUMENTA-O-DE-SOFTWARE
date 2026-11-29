public class Calculadora {
    private int resultado = 0;

    public int calc(int a, int b, String op) {
        if (op.equals("+")) {
            resultado = a + b;
        } else if (op.equals("-")) {
            resultado = a - b;
        } else if (op.equals("*")) {
            resultado = a * b;
        } else if (op.equals("/")) {
            if (b != 0) {
                resultado = a / b;
            } else {
                System.out.println("Erro: divisão por zero.");
                resultado = 0;
            }
        } else {
            System.out.println("Erro: Operação inválida.");
            resultado = 0;
        }
        System.out.println("Resultado = " + resultado);
        return resultado;
    }
}