import java.util.Arrays;
import java.util.Random;

public class Rand10{
    public static void main(String[] args){
        int[] r10 = new int[10];
        for(int pos = 0; pos < r10.length; pos++){
            r10[pos] = -1;
        }

        Random rnd = new Random(2627);
        int rn = -1;
        for(int pos = 0; pos < r10.length; pos++){
            boolean existe = true;
            while(existe){
                existe = false;
                rn = rnd.nextInt(10);
                for(int n : r10){
                    if(n == rn){
                        existe = true;
                        break;
                    }
                }
            }
            r10[pos] = rn;
        }

        System.out.println(Arrays.toString(r10));
    }
}
