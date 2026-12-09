package ejercicio07;

public class Impresora {
    public void imprimir(int numero) {
        System.out.println("Entero: " + numero);
    }

    public void imprimir(double numero) {
        System.out.println("Decimal: " + numero);
    }

    public void imprimir(String texto) {
        System.out.println("Texto: " + texto);
    }

    public void imprimir(String texto, int veces) {
        for (int i = 0; i < veces; i++) {
            System.out.println(texto);
        }
    }

    // String imprimir(int numero) da error: 'imprimir(int)' is already defined.
    // El tipo de retorno no forma parte de la firma, asi que no distingue metodos.
}
