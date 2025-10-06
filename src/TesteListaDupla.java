class TesteListaDupla {
    public static void main(String[] args) {
        ListaDupla lista = new ListaDupla();

        lista.inserirNoInicio(5);
        lista.inserirNoFinal(15);
        lista.inserirNaPosicao(1, 10);
        lista.exibir();

        lista.removerNoInicio();
        lista.exibir();

        lista.removerNoFinal();
        lista.exibir();

        lista.inserirNoFinal(20);
        lista.inserirNoFinal(25);
        lista.exibir();

        lista.removerNaPosicao(1);
        lista.exibir();

        System.out.println("Tamanho: " + lista.tamanho());
    }
}