import java.util.Scanner;

public class ExercicioEstruturasRep {
    public static void main(String[] args){


    licaoDeCasa();











    }

    public static void licaoDeCasa(){

        Scanner scan = new Scanner(System.in);

        // digitar usuario e numero positivo
        System.out.println("Digite seu nome de usuário: ");
        String nome = scan.nextLine();

        System.out.println("Digite um número inteiro positivo: ");
        int valor1 = scan.nextInt();
        do {
            if (valor1 <= 0) {
                System.out.println("Número inválido, esolha um número inteiro positivo: ");
                valor1 = scan.nextInt();
            }
        }while(valor1 <= 0);

        System.out.println("\n\nMuito bem "+nome+", você escolheu o número "+valor1+".\n");

        // numero crescente
        System.out.println("CONTAGEM CRESCENTE\n");
        for(int x = 0; x <= valor1; x++){
            System.out.println(x);
        }
        System.out.println("");

        // numero descrecscente
        System.out.println("CONTAGEM CRESCENTE\n");
        for(int i = valor1; i >= 0; i--){
            System.out.println(i);
        }
        System.out.println("");

        // exibir nome
        int nCaracteres = nome.length();
        if(nCaracteres > 6){
            for(int k = 0; k <= nCaracteres; k++){
                System.out.println("O nome de usuário é "+nome);
            }
        }else if(nCaracteres >= 0 && nCaracteres <= 6){
            System.out.println("O nome de usuário é "+nome);
        }

        scan.close();
    }
}
