import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] array = new int[] {2, 6};
        int valor = random.nextInt(100);
        array = ManipuladoArray.incrementarArray(valor,array);
        for(int i:array){
            System.out.println(String.format("[%d]", i));
        }
        System.out.println("=========");
        array = ManipuladoArray.decrementarArray(2, array);
        for(int i:array){
            System.out.println(String.format("[%d]", i));
        }
    }
}