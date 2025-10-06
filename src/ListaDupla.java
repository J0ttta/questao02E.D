class ListaDupla {
    private NoDuplo inicio;
    private NoDuplo fim;
    private int tamanho;

    public ListaDupla() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void inserirNoInicio(int valor) {
        NoDuplo novo = new NoDuplo(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
        tamanho++;
    }

    public void inserirNoFinal(int valor) {
        NoDuplo novo = new NoDuplo(valor);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public void inserirNaPosicao(int pos, int valor) {
        if (pos < 0 || pos > tamanho) {
            System.out.println("Posição inválida!");
            return;
        }
        if (pos == 0) {
            inserirNoInicio(valor);
            return;
        }
        if (pos == tamanho) {
            inserirNoFinal(valor);
            return;
        }
        NoDuplo novo = new NoDuplo(valor);
        NoDuplo atual = inicio;
        for (int i = 0; i < pos; i++) {
            atual = atual.proximo;
        }
        novo.proximo = atual;
        novo.anterior = atual.anterior;
        atual.anterior.proximo = novo;
        atual.anterior = novo;
        tamanho++;
    }

    public void removerNoInicio() {
        if (inicio == null) return;
        inicio = inicio.proximo;
        if (inicio != null) inicio.anterior = null;
        else fim = null;
        tamanho--;
    }

    public void removerNoFinal() {
        if (fim == null) return;
        fim = fim.anterior;
        if (fim != null) fim.proximo = null;
        else inicio = null;
        tamanho--;
    }

    public void removerNaPosicao(int pos) {
        if (pos < 0 || pos >= tamanho) {
            System.out.println("Posição inválida!");
            return;
        }
        if (pos == 0) {
            removerNoInicio();
            return;
        }
        if (pos == tamanho - 1) {
            removerNoFinal();
            return;
        }
        NoDuplo atual = inicio;
        for (int i = 0; i < pos; i++) {
            atual = atual.proximo;
        }
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        tamanho--;
    }

    public int tamanho() {
        return tamanho;
    }

    public void exibir() {
        NoDuplo atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }
}

