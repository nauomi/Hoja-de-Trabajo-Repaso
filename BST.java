public class BST {

    Nodo raiz;

    public BST() {
        raiz = null;
    }

    public void insertar(String carne) {
        raiz = insertarRec(raiz, carne);
    }

    private Nodo insertarRec(Nodo actual, String carne) {

        if (actual == null) {
            return new Nodo(carne);
        }

        if (carne.compareTo(actual.carne) < 0) {
            actual.izquierda = insertarRec(actual.izquierda, carne);
        } else if (carne.compareTo(actual.carne) > 0) {
            actual.derecha = insertarRec(actual.derecha, carne);
        }

        return actual;
    }

    public void inorder() {
        inorderRec(raiz);
    }

    private void inorderRec(Nodo actual) {

        if (actual != null) {

            inorderRec(actual.izquierda);

            System.out.println(actual.carne);

            inorderRec(actual.derecha);
        }
    }
}