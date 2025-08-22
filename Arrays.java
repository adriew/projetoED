public class Arrays{
    public static void main(String[] args) {
        
        // ATIVIDADE 1; INSERIR MEU NOME NA POS. 3 DE UM ARRAY
        String nomes[] = new String[5];
        nomes[2] = "Adriano";

        // ATIVIDADE 2; IMPRIMIR A MAIOR NOTA DE 10 ALUNOS
        double notas[] = {7.75, 5.5, 9, 3.25, 6.5, 9, 4, 2, 10, 6};
        double maior = 0;

        for (int i = 0; i < 10; i++){
            if (notas[i] > maior)
            {
                maior = notas[i]; 
            }
        }
        System.out.println(maior);


        // ATIVIDADE 3; IMPRIMIR VALORES INTEIROS PARES DE UM ARRAY
        int nums[] = {11, 12, 16, 22, 9, 8, 44, 7, 33, 100};
        
        for (int i = 0; i < 10; i++){
          if(nums[i] %2 == 0){
            System.out.println(nums[i]);
          }
        }


        // ATIVIDADE 4; IMPRIMIR IDADES MAIORES QUE 18
        int idade[] = {19, 4, 9, 22, 17, 18, 20, 40, 33, 54};
        for (int i = 0; i < 10; i++){
            if(idade[i] >= 18){
                System.out.println(idade[i]);
            }
        }


        // ATIVIDADE 5; IMPRIMIR A MEDIA DA NOTA DE 4 AVALIAÇÕES
        double media = 0;
        double aval[] = {7.5, 6, 9, 7};
        for (int i = 0; i < 4; i++){
            media += aval[i];

        }
        System.out.println(media/aval.length);
        
        
    }
}
