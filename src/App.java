public class App {
    public static void main(String[] args) throws Exception {
        int[] num = Arrays.creaArrayAleatorio(12, 69, 0);
        int[] cuadrado = Arrays.potenciaArray(num, 2);
        int[] cubo = Arrays.potenciaArray(num, 3);

        System.out.println("""
                n   |   n2    |    n3
                _____________________
                    """);
        for (int i = 0; i < num.length; i++) {
            System.out.printf("%4d|%9d|%6d%n", num[i], cuadrado[i], cubo[i]);
        }
    }
}
