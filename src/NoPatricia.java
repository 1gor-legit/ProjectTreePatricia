public class NoPatricia {

    private String palavra;
    private boolean flag;
    private NoPatricia vLig[];

    public NoPatricia(){
        palavra = "";
        flag = false;
        vLig = new NoPatricia[26];
    }

    public NoPatricia(String palavra, boolean flag){
        this.palavra = palavra;
        this.flag = flag;
        vLig = new NoPatricia[26];
    }

    public String getPalavra() {
        return palavra;
    }
    public void setPalavra(String palavra) {
        this.palavra = palavra;
    }

    public boolean isFlag() {
        return flag;
    }
    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public NoPatricia getvLig(int pos) {
        return vLig[pos];
    }
    public void setvLig(int pos, NoPatricia no) {
        this.vLig[pos] = no;
    }
}