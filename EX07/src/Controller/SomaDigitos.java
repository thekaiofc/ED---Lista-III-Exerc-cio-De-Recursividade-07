package Controller;

public class SomaDigitos {

    // Construtor
    public SomaDigitos() {
        super();
    }

    public int somaDigitos(int n) {

        /*
         * CONDIÇÃO DE PARADA:
         * Quando o número for menor que 10,
         * significa que há apenas um dígito.
         */
        if (n < 10) {
            return n;
        }

        /*
         * A soma dos dígitos de n é igual ao:
         * último dígito (n % 10)
         * +
         * soma dos dígitos do número sem o último dígito (n / 10).
         * soma(n) = (n % 10) + soma(n / 10)
         */
        return (n % 10) + somaDigitos(n / 10);
    }
}