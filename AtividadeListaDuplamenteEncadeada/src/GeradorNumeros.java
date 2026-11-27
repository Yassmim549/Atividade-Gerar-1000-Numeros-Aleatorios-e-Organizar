public class GeradorNumeros {
    public int[] gerarNumeros(){
        int[] vetor = new int[1000];

        for(int i = 0; i < vetor.length; i++){
            vetor[i] = (int) (Math.random() * 19999) - 9999;
        }
        return vetor;
    }

    
public void imprimirVetor(int[] vetor) {
    System.out.println("\n===== VETOR ORIGINAL =====");
    System.out.print("[");
    for (int i = 0; i < vetor.length; i++) {
        System.out.print(vetor[i]);
        // Adiciona vírgula entre os números
        if (i < vetor.length - 1){
            System.out.print(", ");
        }
    }
    System.out.println("]\n");
    }
}
