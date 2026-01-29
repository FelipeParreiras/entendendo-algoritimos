import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] array = new int[] {};
        for(int i = 0; i<10; i++) {
            int valor = 0;
            do {
                valor = random.nextInt(100);
            }while (valor == 0 || ManipuladoArray.procurarValorArray(valor,array));
            array = ManipuladoArray.incrementarOrdenadoArray(valor, array);
        }
        for(int i:array){
            System.out.println(String.format("[%d]", i));
        }
        System.out.println("=========");
    }
}