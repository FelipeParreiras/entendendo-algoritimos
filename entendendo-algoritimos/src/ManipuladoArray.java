public class ManipuladoArray {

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
