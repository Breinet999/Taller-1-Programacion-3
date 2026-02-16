public class Manager {
    Node header = null;

    private Node createNode(String value) {
        return new Node(value);
    }
    private Node returnLastNode() {
        Node last = header;

        while (last.sig != null) {
            last = last.sig;
        }
        return last;
    }

    public void addInicio(String value) {
        Node aux = createNode(value);

        if (header == null) {

            header = aux;
        } else {
            aux.sig = header;
            header = aux;
        }

    }

    public void addFinal(String value) {
        Node aux = createNode(value);
        if (header == null) {
            header = aux;
        } else {
            Node last = returnLastNode();
            last.sig = aux;
        }
    }
    
    public void showList() {
        Node aux = header;

        while (aux != null) {
            System.out.println(aux.value+"   "+aux.value.length());
            aux = aux.sig;
        }
    }
}
