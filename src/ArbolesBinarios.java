public class ArbolesBinarios{

    static void imprimirArbol(Nodo nodo, int nivel){
        if(nodo != null){
            imprimirArbol(nodo.derecha, nivel + 1);
            for (int i = 0; i < nivel; i++) {
                System.out.print("   ");
            }
            System.out.println(nodo.dato);
            imprimirArbol(nodo.izquierdo, nivel + 1);
        }
    }

    // Recorrido Inorden (Izquierda - Raíz - Derecha)
    static void inorden(Nodo nodo){
        if(nodo != null){
            inorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inorden(nodo.derecha);
        }
    }

    // Recorrido Preorden (Raíz - Izquierda - Derecha)
    static void preorden(Nodo nodo){
        if(nodo != null){
            System.out.print(nodo.dato + " ");
            preorden(nodo.izquierdo);
            preorden(nodo.derecha);
        }
    }

    // Recorrido Postorden (Izquierda - Derecha - Raíz)
    static void postorden(Nodo nodo){
        if(nodo != null){
            postorden(nodo.izquierdo);
            postorden(nodo.derecha);
            System.out.print(nodo.dato + " ");
        }
    }

    public static void main(String[] args) {

        // Árbol vacío
        Nodo arbolVacio = null;

        // Nodo raiz R
        Nodo raiz = new Nodo("R");

        // SubArbol izquierdo primer termino
        raiz.izquierdo = new Nodo("B");
        raiz.derecha = new Nodo("C");

        // Hijos del primer termino
        raiz.izquierdo.izquierdo = new Nodo("D");
        raiz.izquierdo.derecha = new Nodo("E");
        raiz.derecha.izquierdo = new Nodo("F");
        raiz.derecha.derecha = new Nodo("G");

        // Hijos del segundo termino
        raiz.izquierdo.izquierdo.izquierdo = new Nodo("H");
        raiz.izquierdo.izquierdo.derecha = new Nodo("I");
        raiz.izquierdo.derecha.izquierdo = new Nodo("J");
        raiz.izquierdo.derecha.derecha = new Nodo("K");


        raiz.izquierdo.izquierdo.izquierdo.izquierdo = new Nodo("L");
        raiz.izquierdo.izquierdo.izquierdo.derecha = new Nodo("M");


        raiz.izquierdo.izquierdo.izquierdo.izquierdo.izquierdo = new Nodo("N");
        raiz.izquierdo.izquierdo.izquierdo.izquierdo.derecha = new Nodo("O");

        // Mostrar árbol
        System.out.println("ÁRBOL BINARIO:");
        imprimirArbol(raiz, 0);

        // Recorridos
        System.out.println("\n\nInorden:");
        inorden(raiz);

        System.out.println("\n\nPreorden:");
        preorden(raiz);

        System.out.println("\n\nPostorden:");
        postorden(raiz);
    }
}




