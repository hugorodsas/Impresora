public class TestImpresora {
    static void main() {
        //Usamos los metodos que creamos en la otra clase
        Impresora impresora = new Impresora();

        impresora.imprimir(5);
        impresora.imprimir(5.5);
        impresora.imprimir("Hola");
        impresora.imprimir("Hola",5);
    }
}
