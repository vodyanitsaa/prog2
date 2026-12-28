public class Main {
    public static void main(String[] args){
        System.out.println(product(2,3,4));
        System.out.println(product(2, 3));
        System.out.println(product());

    }

    private static int product(int... numbers){
        int szorzat = 1;

        for(int i = 0; i < numbers.length; ++i){
            szorzat *= numbers[i];
        }

        return szorzat;
    }
}
