public class Superpoder {
    private String nome;
    private String descricao;
    private int nivelInutilidade;

    public Superpoder() {
    }

    public Superpoder(String nome, String descricao, int nivelInutilidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.nivelInutilidade = nivelInutilidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getNivelInutilidade() {
        return nivelInutilidade;
    }

    public void setNivelInutilidade(int nivelInutilidade) {
        this.nivelInutilidade = nivelInutilidade;
    }
}