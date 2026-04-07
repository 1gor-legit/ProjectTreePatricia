public class Patricia {
    private NoPatricia raiz;
    public Patricia() {raiz = null;}

    public void inserir(String palavra){
        int pos;
        NoPatricia auxTree, auxPai;
        boolean inseriu;

        palavra = palavra.toLowerCase(); //Passa para minúsculo

        if(raiz == null)
            raiz = new NoPatricia();

        pos = palavra.charAt(0) - 'a'; //Acha posição para inserir a palavra em relação à sua primeira letra

        if(raiz.getvLig(pos) == null)
            raiz.setvLig(pos,new NoPatricia(palavra, true));
        else{
            auxTree = raiz.getvLig(pos);
            inseriu = false;
            while(!inseriu){

                int cont = 0;
                int min = Math.min(auxTree.getPalavra().length(), palavra.length()); //Pega o menor entre os dois
                while(cont < min && palavra.charAt(cont) == auxTree.getPalavra().charAt(cont)) //Incrementa em cont até as letras divergirem ou até cont ser igual ou maior que min
                    cont++;

                boolean chaveMaior = (cont < auxTree.getPalavra().length());
                boolean palavraMaior = (cont < palavra.length());

                if(chaveMaior && palavraMaior){ //CASO 1: ambas ainda têm resto
                    String prefixo = auxTree.getPalavra().substring(0, cont); //Pega prefixo comum entre as duas palavras
                    NoPatricia noPrefixo = new NoPatricia(prefixo,false); //Cria nó para o prefixo

                    String restoPrefixo = auxTree.getPalavra().substring(cont); //Pega o resto do prefixo
                    auxTree.setPalavra(restoPrefixo); //Set palavra de auxTree para o resto do prefixo
                    noPrefixo.setvLig(restoPrefixo.charAt(0) - 'a', auxTree); //Faz o noPrefixo na posição da letra correta apontar para o auxTree

                    String restoPalavra = palavra.substring(cont); //Pega o resto da palavra que vai inserir
                    NoPatricia noPalavra = new NoPatricia(restoPalavra,true); //Cria nó para o resto da palavra que vai inserir
                    noPrefixo.setvLig(restoPalavra.charAt(0) - 'a', noPalavra); //Faz o noPrefixo na posição da letra correta apontar para o noPalavra

                    //Por exemplo, já tinha na árvore a palavra "caminhar" e eu quero inserir "caminhando", nesse caso noPrefixo vai apontar para "ar" e para "ando"

                    auxPai = procurarPai(auxTree);
                    if(auxPai == null)
                        raiz.setvLig(pos, noPrefixo);
                    else
                        auxPai.setvLig(pos, noPrefixo);
                    inseriu = true;
                }
                else if(!chaveMaior && palavraMaior){ //CASO 2: palavra atual é prefixo exato de palavra a ser inserida
                    palavra = palavra.substring(cont); //Retira o prefixo da palavra a ser inserida
                    pos = palavra.charAt(0) - 'a'; //Acha pos para inserir
                    if(auxTree.getvLig(pos) == null){
                        auxTree.setvLig(pos, new NoPatricia(palavra, true)); //Se a pos a ser inserida for null, insere palavra (o resto dela) e set true
                        inseriu = true;
                    }
                    else{ //Anda com auxTree para a vLig(pos) e roda while novamente
                        auxTree = auxTree.getvLig(pos);
                        inseriu = false;
                    }
                }
                else if(chaveMaior && !palavraMaior){ //CASO 3: palavra a ser inserida é prefixo exato de palavra atual
                    NoPatricia noIntermedio = new NoPatricia(palavra, true);

                    String restoAntigo = auxTree.getPalavra().substring(cont); //restoAntigo recebe o resto da palavra que já estava na árvore
                    auxTree.setPalavra(restoAntigo); //Set palavra de auxTree com o restoAntigo
                    int posAntigo = restoAntigo.charAt(0) - 'a'; //Acha posição para inserir em vLig de noIntermedio
                    noIntermedio.setvLig(posAntigo, auxTree); //Faz noIntermedio apontar para auxTree na posição posAntigo

                    auxPai = procurarPai(auxTree); //Acha pai de auxTree
                    auxPai.setvLig(pos, noIntermedio); //Faz vLig de pai na pos "pos" apontar para noIntermedio

                    inseriu = true;
                }
                else //CASO 4: palavra já existe na árvore
                    inseriu = true;
            }
        }
    }

    private NoPatricia procurarPai(NoPatricia filho){
        if(raiz == null || filho == null || filho == raiz)
            return null;
        return procurarPai(raiz, filho);
    }
    private NoPatricia procurarPai(NoPatricia atual, NoPatricia filho){
        for(int i = 0; i < 26; i++){
            NoPatricia candidato = atual.getvLig(i);
            if(candidato == filho)
                return atual;
            if(candidato != null){
                NoPatricia resultado = procurarPai(candidato, filho);
                if(resultado != null)
                    return resultado;
            }
        }
        return null;
    }

    public void exibirPorNivel() {
        Fila fila = new Fila();
        int nivel = 0;

        for(int i = 0; i < 26; i++){
            NoPatricia filho = raiz.getvLig(i);
            if(filho != null)
                fila.enQueue(filho);
        }
        while(!fila.isEmpty()){
            int tamanhoNivel=fila.getTam();
            System.out.printf("Nível %d: ", nivel);

            for(int i = 0; i < tamanhoNivel; i++){
                NoPatricia atual = fila.deQueue();
                System.out.printf("(" + atual.getPalavra() + " - " + atual.isFlag() + ")");
                for(int j=0; j<26; j++){
                    NoPatricia filho = atual.getvLig(j);
                    if(filho != null)
                        fila.enQueue(filho);
                }
            }
            System.out.println();
            nivel++;
        }
    }

    private void exibirPalavras(NoPatricia no, String palavra) {
        palavra = palavra.concat(no.getPalavra());

        if(no.isFlag())
            System.out.println(palavra);
        for(int i = 0; i < 26; i++) {
            if (no.getvLig(i) != null)
                exibirPalavras(no.getvLig(i), palavra);
        }
    }
    public void exibirPalavras() {
        for(int i = 0; i < 26; i++){
            if(raiz.getvLig(i) != null)
                exibirPalavras(raiz.getvLig(i), "");
        }
    }
}