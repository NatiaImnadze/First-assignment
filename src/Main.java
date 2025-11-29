public class Main {
    static void main() {
        // პირველი საკითხი
        int i = 1;
        while(i <= 10){
            System.out.println("3 * " + i + "= " + (3*i));
            i++;
        }

        // მეორე საკითხი
        String text = "Software testing";
        if(text.length() % 2 == 0 ) {
            System.out.println("ლუწი");
        }
        else {
            System.out.println("კენტი");
        }

        // მესამე საკითხი
        int[] array = {5, 10, 15, 20, 25, 30, 35, 40};
        for(int j = 0; j < array.length; j++){
            if(j == 5){
                continue;
            }
            System.out.println(array[j]);
        }



    }
}