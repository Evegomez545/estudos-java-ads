package projeto_livro;

public class Livro implements Publicacao{

    private String título;
    private String autor;
    private int totPaginas;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leitor;



    // especiais



    public String detalhes() {
        return "Livro {" +
                "título = '" + título + '\'' + ",\n" +
                "autor = '" + autor + '\'' + ",\n" +
                "totPaginas = " + totPaginas + ",\n" +
                "pagAtual = " + pagAtual +
                " aberto = " + aberto +
                "  leitor = " + leitor.getName() +
                "\n idade = " + leitor.getIdade() +
                " sexo = " + leitor.getSexo() +
                " }";
    }

    public Livro(String título, String autor, int totPaginas, int pagAtual, boolean aberto, Pessoa leitor) {
        this.título = título;
        this.autor = autor;
        this.totPaginas = totPaginas;
        this.pagAtual = 0;
        this.aberto = false;
        this.leitor = leitor;
    }

    public String getTítulo() {
        return título;
    }

    public void setTítulo(String título) {
        this.título = título;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getTotPaginas() {
        return totPaginas;
    }

    public void setTotPaginas(int totPaginas) {
        this.totPaginas = totPaginas;
    }


    public Pessoa getLeitor() {
        return leitor;
    }

    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }

    @Override
    public void abrir() {
        this.aberto = true;

    }

    @Override
    public void fechar() {
        this.aberto = false;

    }


    @Override
    public void folhear(int p) {
        if (p > this.totPaginas ) {
            this.pagAtual = 0;
        } else {
            this.pagAtual = p;

        }


    }

    @Override
    public void avancarPag() {
        this.pagAtual++;

    }

    @Override
    public void voltarPag() {
        this.pagAtual--;

    }
}
