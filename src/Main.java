public class Main {
    public static void main(String[] args) {

        //IGOR CARBONARI SILVA - RA:262320533

        Patricia arv = new Patricia();

        arv.inserir("bear");
        arv.inserir("Bell");
        arv.inserir("bid");
        arv.inserir("Bull");
        arv.inserir("buy");
        arv.inserir("sell");
        arv.inserir("stock");
        arv.inserir("stop");

        arv.inserir("verde");
        arv.inserir("vermelho");
        arv.inserir("verdura");
        arv.inserir("vestimento");
        arv.inserir("vestes");
        arv.inserir("vestir");

        arv.inserir("galo");
        arv.inserir("gelo");
        arv.inserir("gel");
        arv.inserir("solo");
        arv.inserir("sol");
        arv.inserir("sim");
        arv.inserir("simeao");
        arv.inserir("sistema");
        arv.inserir("sistematico");
        arv.inserir("gelatina");
        arv.inserir("gelatinoso");
        arv.inserir("gas");
        arv.inserir("gasolina");
        arv.inserir("gasoso");

        System.out.printf("Conteudos por nível:\n");
        arv.exibirPorNivel();
        System.out.printf("\nPalavras:\n");
        arv.exibirPalavras();
    }
}