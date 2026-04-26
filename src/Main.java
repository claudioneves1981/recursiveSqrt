//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println(recursiveSqrt(1, 100));

    }

    public static double recursiveSqrt(double n, int breakNumber){

        if(n < breakNumber){
            n++;
            return Math.sqrt(1 + n * (recursiveSqrt(n, breakNumber)));
        }

        return 0;

    }
}