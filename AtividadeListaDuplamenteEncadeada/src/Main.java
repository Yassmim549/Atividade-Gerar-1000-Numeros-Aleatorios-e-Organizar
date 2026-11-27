
public class Main {
    public static void main(String[] args) {
        // 1. Criar o gerador de números
        GeradorNumeros gerador = new GeradorNumeros();

        // 2. Gerar os 1000 números e armazenar no vetor
        int[] vetor = gerador.gerarNumeros();

        // 3. Imprimir o vetor na ordem de geração
        gerador.imprimirVetor(vetor);


        // 4. Criar a lista duplamente encadeada
        ListaDuplamenteEncadeada lista =
                new ListaDuplamenteEncadeada();

        // 5. Criar o objeto responsável pelas operações
        OperacoesLista operacoes = new OperacoesLista();


        // 6. Percorrer o vetor e inserir os números
        // na posição correta da lista
        for (int i = 0; i < vetor.length; i++) {

            operacoes.inserirOrdenado(lista, vetor[i]);
        }


        // 7. Imprimir a lista em ordem crescente
        System.out.println("====Lista Ordem Crescente====");
        operacoes.imprimirCrescente(lista);
        System.out.println("\n");


        System.out.println("====Lista em Ordem Decrescente====");
        operacoes.imprimirDecrescente(lista);


        // 9. Remover todos os números primos
        operacoes.removerPrimos(lista);


        // 10. Imprimir a lista após a remoção
        System.out.println("\n===== LISTA APÓS REMOVER OS PRIMOS =====");
        operacoes.imprimirCrescente(lista);

        System.out.println("\nQuantidade de elementos restantes: "
                + lista.tamanho);
    }
}
