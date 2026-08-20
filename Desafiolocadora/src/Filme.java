public class Filme {

    protected String nome;
    protected String genero;
    protected int ano;

    public Filme(String nome, String genero, int ano){
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
    }

    public String getNome(){return nome;}
    public String getGenero(){return genero;}
    public int getAno(){return ano;}
}
