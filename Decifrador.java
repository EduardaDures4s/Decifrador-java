public class Decifrador {

    public static void main(String[] args) {

        String frase = "Quero ser programador. Aprendi Java no Devisate. Marilia";

        String limpa = limpar(frase);

        int salto = 3;

        String cifrada = cifrar(limpa, salto);

        System.out.println("Cifrada (salto 3):");
        System.out.println(cifrada);

        System.out.println("\nDecifrada:");
        System.out.println(decifrar(cifrada, salto));
    }

    public static String limpar(String texto) {
        texto = texto.toUpperCase();
        String resultado = "";

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                resultado += c;
            }
        }
        return resultado;
    }

    public static String cifrar(String texto, int salto) {

        int n = texto.length();
        char[] resultado = new char[n];

        int indice = 0;

        for (int i = 0; i < n; i++) {
            resultado[i] = texto.charAt(indice);
            indice = (indice + salto) % n;
        }

        return new String(resultado);
    }

    public static String decifrar(String texto, int salto) {

        int n = texto.length();
        char[] original = new char[n];

        int indice = 0;

        for (int i = 0; i < n; i++) {
            original[indice] = texto.charAt(i);
            indice = (indice + salto) % n;
        }

        return new String(original);
    }
}