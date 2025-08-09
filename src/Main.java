
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        String estado1;
        char codigo_carta1;
        String nome_cidade1;
        int populacao1;
        float area1 ;
        float pib1 ;
        int nro_pontos_turisticos1;
        float super_poder1;
        float densidade_pupulacional1;
        float pib_per_capita1 ;
        float inverso_densidade_populacional1 ;

        //------------------------------------------------//

        String estado2;
        char codigo_carta2;
        String nome_cidade2;
        int populacao2 =0;
        float area2 = 0;
        float pib2 = 0;
        int nro_pontos_turisticos2 = 0;
        float super_poder2 = 0;
        float densidade_pupulacional2 = 0;
        float pib_per_capita2 = 0;
        float inverso_densidade_populacional2 = 0;
        //------------------------------------------------//


        Scanner input = new Scanner(System.in);
        //------------------------------------------------//

        //Carta 1: Pede as informações da carta

        System.out.println("Digite o Estado");
        estado1 = input.nextLine();


        System.out.println("Digite o codigo da carta");
        codigo_carta1 = input.nextLine().charAt(0);

        System.out.println("Digite o nome da cidade");
        nome_cidade1 = input.nextLine();


        System.out.println("Digite a populacao");
        populacao1 = input.nextInt();

        System.out.println("Digite a area");
        area1 = input.nextFloat();

        System.out.println("Digite o PIB");
        pib1 = input.nextFloat();

        System.out.println("Digite o numero de pontos turisticos");
        nro_pontos_turisticos1 = input.nextInt();
        input.nextLine();

        //Calcular densidade populacional carta 1

        densidade_pupulacional1 = populacao1 / area1;

        //Calcular PIB PER CAPITA
        pib_per_capita1 = pib1 / populacao1;

        //Calcular inverso da densidade populacional
        inverso_densidade_populacional1 = area1/populacao1;

        //Calcular super poder
        super_poder1= populacao1+ area1+ pib1+ nro_pontos_turisticos1+ densidade_pupulacional1+ pib_per_capita1+ inverso_densidade_populacional1;


        //------------------------------------------------//

        //Exibe as informações passadas

        System.out.println("Carta 1!");
        System.out.println("Meu estado é: " + estado1);
        System.out.println("Meu codigo da carta é: " + codigo_carta1);
        System.out.println("Meu nome da cidade é: " + nome_cidade1);
        System.out.println("Minha populacao é: " + populacao1);
        System.out.println("Minha area é: " + (area1));
        System.out.println("Meu PIB é: " + (pib1));
        System.out.println("Meu numero de pontos turisticos é: " + nro_pontos_turisticos1);
        System.out.println("A densidade populacional é: " + densidade_pupulacional1);
        System.out.println("O PIB per capita é: " + pib_per_capita1);
        System.out.println("O inverso da densidade populacional é: " + inverso_densidade_populacional1);
        System.out.println("O super poder é: " + super_poder1);
        //pular linha
        System.out.println();
        //------------------------------------------------//

        //Carta 2: Pede as informações da segunda carta

        System.out.println("Digite o Estado");
        estado2 = input.nextLine();

        System.out.println("Digite o codigo da carta");
        codigo_carta2 = input.nextLine().charAt(0);

        System.out.println("Digite o nome da cidade");
        nome_cidade2 = input.nextLine();

        System.out.println("Digite a populacao");
        populacao2 = input.nextInt();

        System.out.println("Digite a area");
        area2 = input.nextFloat();

        System.out.println("Digite o PIB");
        pib2 = input.nextFloat();

        System.out.println("Digite o numero de pontos turisticos");
        nro_pontos_turisticos2 = input.nextInt();
        input.nextLine();

        densidade_pupulacional2 = populacao2/area1;

        //------------------------------------------------//

        //Exibe as informações passadas



        System.out.println("Carta 2!");
        System.out.println("Meu estado é: " + estado2);
        System.out.println("Meu codigo da carta é: " + codigo_carta2);
        System.out.println("Meu nome da cidade é: " + nome_cidade2);
        System.out.println("Minha populacao é: " + populacao2);
        System.out.println("Minha area é: " + (area2));
        System.out.println("Meu PIB é: " + (pib2));
        System.out.println("Meu numero de pontos turisticos é: " + nro_pontos_turisticos2);
        System.out.println("A densidade populacional é: " + densidade_pupulacional2);


    }

}
