public class NoFila {
    private NoPatricia No;
    private NoFila prox;

    public NoFila(NoPatricia No) {
        this.No = No;
        this.prox = null;
    }

    public NoPatricia getNo() {
        return No;
    }
    public void setNo(NoPatricia no) {
        No = no;
    }

    public NoFila getProx() {
        return prox;
    }
    public void setProx(NoFila prox) {
        this.prox = prox;
    }
}