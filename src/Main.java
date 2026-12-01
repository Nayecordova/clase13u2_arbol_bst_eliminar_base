/**
 * Plantilla base para probar los 3 casos de eliminación y el análisis de balanceo en ArbolBST.
 */
public class Main {
    public static void main(String[] args) {
        ArbolBST arbol = new ArbolBST();
        int[] secuencia = { 50, 30, 70, 20, 40, 60, 80 };
        for (int numero : secuencia) {
            arbol.insertar(numero);
        }

        System.out.println("Inorden inicial: " + String.join(" -> ", arbol.recorridoInorden()));
// ArbolBST no define eliminar(int), así que aquí no se ejecutan pruebas de eliminación.

// TODO C: Crear un segundo ArbolBST con la secuencia ordenada {10, 20, 30, 40, 50}
ArbolBST arbolDegenerado = new ArbolBST();
int[] secuenciaOrdenada = {10, 20, 30, 40, 50};
for (int num : secuenciaOrdenada) {
    arbolDegenerado.insertar(num);
}
System.out.println("Inorden degenerado: " + String.join(" -> ", arbolDegenerado.recorridoInorden()));
System.out.println("Altura degenerado: " + arbolDegenerado.calcularAltura()); // ajusta al nombre de tu método público de altura
System.out.println("FE raíz degenerado: " + arbolDegenerado.calcularFactorEquilibrio(arbolDegenerado.getRaiz())); // ajusta según el getter/acceso a raíz
System.out.println("¿BST degenerado balanceado? " + arbolDegenerado.estaBalanceado());
        System.out.println("Plantilla ArbolBST lista para completar (altura inicial: " + arbol.calcularAltura() + ")");
    }
}
