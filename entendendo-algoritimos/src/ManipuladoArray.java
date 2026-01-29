import java.util.Arrays;

public class ManipuladoArray {

    public static boolean buscarRecursivo(int valor, int[] array) {
        if (array == null || array.length == 0) return false;
        return buscar(valor, array, 0, array.length - 1);
    }

    private static boolean buscar(int valor, int[] array, int baixo, int alto) {
        // CONDIÇÃO DE PARADA (valor não encontrado)
        if (baixo > alto) {
            return false;
        }

        int meio = baixo + (alto - baixo) / 2;
        int chute = array[meio];

        if (chute == valor) {
            return true;
        }

        // valor está na metade direita
        if (chute < valor) {
            return buscar(valor, array, meio + 1, alto);
        }

        // valor está na metade esquerda
        return buscar(valor, array, baixo, meio - 1);
    }

    public static boolean procurarValorArray(int valor, int[] array){
        if (array == null || array.length == 0) {
            return false;
        }
        int resposta = pesquisador(valor,array);
        if ( resposta == valor){
            return true;
        }else {
            return false;
        }
    }
    private static int pesquisador(int valor, int[] array){
        // caso base: ficou vazio, não encontrou
        if (array.length == 0) {
            System.out.println("Valor Não Encontrado!!");
            return 0;
        }

        int meio = array.length / 2;
        int chute = array[meio];

        if (chute == valor) {
            System.out.println("Valor Encontrado!!");
            return valor;
        }

        if (valor < chute) {
            // metade esquerda: índices 0 .. meio-1
            int[] metade = new int[meio];
            for (int i = 0; i < meio; i++) {
                metade[i] = array[i];
            }
            System.out.println("Valor pode estar na 1ª metade. Procurando...");
            return pesquisador(valor, metade);

        } else {
            // metade direita: índices meio+1 .. fim
            int[] metade = new int[array.length - meio - 1];
            for (int i = meio + 1, j = 0; i < array.length; i++, j++) {
                metade[j] = array[i];
            }

            System.out.println("Valor pode estar na 2ª metade. Procurando...");
            return pesquisador(valor, metade);
        }
    }

    public static int[] incrementarOrdenadoArray(int valor, int[] array) {
        int[] arrayAux = new int[array.length + 1];
        for(int i = 0;i<array.length;i++) {
            arrayAux[i] = array[i];
        }
        arrayAux[array.length] = valor;
        Arrays.sort(arrayAux);
        return arrayAux;
    }

    public static int[] incrementarArray(int valor, int[] array) {
        int[] arrayAux = new int[array.length + 1];
        for(int i = 0;i<array.length;i++) {
            arrayAux[i] = array[i];
        }
        arrayAux[array.length] = valor;
        return arrayAux;
    }

    public static int[] decrementarArray(int valor, int[] array) {
        int[] arrayAux = new int[array.length - valor];
        for(int i = 0;i<(array.length - valor);i++) {
            arrayAux[i] = array[i];
        }
        return arrayAux;
    }
}
