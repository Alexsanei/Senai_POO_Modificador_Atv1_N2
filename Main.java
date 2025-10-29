public class Main {
    public static void main(String[] args) {
        Livro lv1 = new Livro("Harry Potter", 100);
        Livro lv2 = new Livro("Senhor dos Aneis", 200);

        lv1.exibirInfo();

        System.out.println();

        lv2.exibirInfo();
    }
}
