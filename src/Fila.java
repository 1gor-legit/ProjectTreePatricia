public class Fila {
    private NoFila ini, fim;

    public Fila() {
        ini = fim = null;
    }

    public void enQueue(NoPatricia no) {
        NoFila novo = new NoFila(no);
        if(isEmpty())
            ini = fim = novo;
        else{
            fim.setProx(novo);
            fim = novo;
        }
    }

    public NoPatricia deQueue() {
        if(isEmpty())
            return null;

        NoFila aux = ini;
        ini = ini.getProx();
        return aux.getNo();
    }

    public int getTam(){
        NoFila aux = ini;
        int tam = 0;
        while(aux != null){
            tam++;
            aux = aux.getProx();
        }
        return tam;
    }

    public boolean isEmpty() {
        return ini == null;
    }
}