package ejercicio07;

public class TestImpresora {
    public static void main(String[] args){
        Impresora imp = new Impresora();

        imp.imprimir(10);
        imp.imprimir(7.5);
        imp.imprimir("Hola");

        imp.imprimir("Mensaje repetido", 3);
    }
}
