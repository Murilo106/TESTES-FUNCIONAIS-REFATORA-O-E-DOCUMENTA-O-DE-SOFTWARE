
/**
 * Classe responsável por realizar operações matemáticas básicas.
 */
public class calculadora {

    private int resultado = 0;

    /**
     * Realiza o cálculo entre dois números inteiros com base no operador fornecido.
     * 
     * @param a Primeiro operando
     * @param b Segundo operando
     * @param op Operador matemático ("+", "-", "*", "/")
     * @return O resultado da operação
     */
    public int calc(int a, int b, String op) {
        switch (op) {
            case "+":
                resultado = a + b;
                break;
            case "-":
                resultado = a - b;
                break;
            case "*":
                resultado = a * b;
                break;
            case "/":
                if (b != 0) {
                    resultado = a / b;
                } else {
                    System.out.println("Erro: divisão por zero, operação irregular");
                    resultado = 0;
                }
                break;
            default:
                System.out.println("Operação inválida");
                resultado = 0;
                break;
        }

        System.out.println("Resultado = " + resultado);
        return resultado;
    }
}