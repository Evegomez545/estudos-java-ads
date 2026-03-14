package estrutura_de_dados;

public class VetorObject {

    private Object[] elementos;
    private int tamanho;

    public VetorObject (int capacidade) {
        this.elementos = new Object [capacidade];

    }

    public boolean adicionar (Object elemento) {
        this.aumentaCapacidade();
        if (this.tamanho < this.elementos.length) {
            this.elementos[this.tamanho] = elemento;
            this.tamanho++;
            return true;
        }
        return false;

    }

    public boolean adiciona(int posicao, Object elemento) {
        if (!( posicao >= 0 && posicao < tamanho)) {
            throw new RuntimeException("Posição invalida");
        }
        for (int i= tamanho; i>=posicao;i--) {
            this.elementos[i+1] = this.elementos[i];

        }
        this.elementos[posicao] = elemento;
        this.tamanho++;


        return false;

    }

    public int tamanho() {
        return tamanho;

    }

    public Object busca(int posicao){
        if (!(posicao >= 0 && posicao < tamanho)){
            throw new IllegalArgumentException("Posição invalida");
        }
        return this.elementos[posicao];
    }

    public int busca(Object elemento) {
        for ( int i = 0; i<this.tamanho; i++)
            if (this.elementos[i].equals(elemento)) {
                return i;
            }
        return -1;

    }

    public void aumentaCapacidade() {
        if (this.tamanho == this.elementos.length) {

            Object[] elementosNovos = new Object[this.elementos.length * 2];
            for (int i = 0; i < this.elementos.length; i++) {
                elementosNovos[i] = this.elementos[i];

            }
            this.elementos = elementosNovos;
        }

    }
    public void remove(int posicao){
        if (!(posicao >= 0 && posicao < tamanho)) {
            throw new IllegalArgumentException("Posição inválida");

        }
        for ( int i = posicao; i<this.tamanho-1; i++){
            this.elementos[i] = this.elementos[i+1];

        }
        this.tamanho--;



    }



    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");

        for (int i = 0; i < this.tamanho - 1; i++) {
            s.append(this.elementos[i]);
            s.append(", ");

        }
        if (this.tamanho > 0) {
            s.append(this.elementos[this.tamanho - 1]);

        }
        s.append("]");


        return s.toString();

    }

}


