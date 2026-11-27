public class OperacoesLista {
    // INSERIR NÚMERO EM ORDEM CRESCENTE
    public void inserirOrdenado(ListaDuplamenteEncadeada lista, int valor) {
        No novoNo = new No(valor);
        // Caso a lista esteja vazia
        if (lista.inicio == null) {
            lista.inicio = novoNo;
            lista.fim = novoNo;
        }
        // Caso o número seja menor ou igual ao primeiro
        else if (valor <= lista.inicio.valor) {
            novoNo.proximo = lista.inicio;
            lista.inicio.anterior = novoNo;
            lista.inicio = novoNo;
        } else {
            No atual = lista.inicio;

            // Procura a posição correta
            while (atual != null && atual.valor <= valor) {
                atual = atual.proximo;
            }
            // Caso seja maior que todos os elementos
            if (atual == null) {
                novoNo.anterior = lista.fim;
                lista.fim.proximo = novoNo;
                lista.fim = novoNo;
            }
            // Caso seja inserido no meio da lista
            else {
                novoNo.proximo = atual;
                novoNo.anterior = atual.anterior;
                atual.anterior.proximo = novoNo;
                atual.anterior = novoNo;
            }
        }
        lista.tamanho++;
    }


    // IMPRIMIR EM ORDEM CRESCENTE
    public void imprimirCrescente(ListaDuplamenteEncadeada lista) {
        No atual = lista.inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
    }


    // IMPRIMIR EM ORDEM DECRESCENTE
    public void imprimirDecrescente(ListaDuplamenteEncadeada lista) {
        No atual = lista.fim;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.anterior;
        }
        System.out.println();
    }


    // VERIFICAR SE UM NÚMERO É PRIMO
    public boolean ehPrimo(int numero) {
        if (numero < 2) {
            return false;
        }
        for (int i = 2; i <= numero / i; i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }


    // REMOVER TODOS OS NÚMEROS PRIMOS
    public void removerPrimos(ListaDuplamenteEncadeada lista) {
        No atual = lista.inicio;
        while (atual != null) {
            // Guarda o próximo nó antes de remover o atual
            No proximo = atual.proximo;

            if (ehPrimo(atual.valor)) {
                // Caso seja o primeiro nó
                if (atual.anterior == null) {
                    lista.inicio = atual.proximo;
                } else {
                    atual.anterior.proximo = atual.proximo;
                }
                // Caso seja o último nó
                if (atual.proximo == null) {
                    lista.fim = atual.anterior;
                } else {
                    atual.proximo.anterior = atual.anterior;
                }
                lista.tamanho--;
            }
            atual = proximo;
        }
        // Garante que a lista fique vazia corretamente
        if (lista.inicio == null) {
            lista.fim = null;
        }
    }
}
