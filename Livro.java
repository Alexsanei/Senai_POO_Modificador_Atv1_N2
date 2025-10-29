public class Livro{
    public String titulo;
    private String autor;
    protected int paginas;

    public Livro(String titulo,int paginas){
        this.titulo = titulo;
        this.paginas = paginas;
    }
    public void exibirInfo(){
            System.out.println("Titulo do livro: " + titulo + "\nQuantidade de páginas: " + paginas);
    }
}