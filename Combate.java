import java.util.Scanner;

public class Combate {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("Digite os dados do primeiro campeao: ");
    System.out.print("Nome: ");
    String nome1=sc.nextLine();
    System.out.print("Vida inicial: ");
    int vida1=sc.nextInt();
    System.out.print("Ataque: ");
    int ataque1=sc.nextInt();
    System.out.print("Armadura: ");
    int armadura1=sc.nextInt();
    sc.nextLine();

    System.out.println("");
    System.out.println("Digite os dados do segundo campeao: ");
    System.out.print("Nome: ");
    String nome2=sc.nextLine();
    System.out.print("Vida inicial: ");
    int vida2=sc.nextInt();
    System.out.print("Ataque: ");
    int ataque2=sc.nextInt();
    System.out.print("Armadura: ");
    int armadura2=sc.nextInt();
    sc.nextLine();

    Champion campeao1;
    Champion campeao2;
    campeao1 = new Champion(nome1, vida1, ataque1, armadura1);
    campeao2 = new Champion(nome2, vida2, ataque2, armadura2);

    System.out.println("");
    System.out.print("Quantos turnos voce deseja executar? ");
    int turnos = sc.nextInt();

    int i;
    for(i=0;i<turnos;i++){

        campeao1.takeDamage(campeao2);
        campeao2.takeDamage(campeao1);

        System.out.println("");
        System.out.printf("Resultado do turno %d:\n", i+1);
        System.out.println(campeao1.status());
        System.out.println(campeao2.status());

        if(campeao1.getLife()==0 || campeao2.getLife()==0){
            break;
        }

    }
    
    System.out.println("");
    System.out.println("FIM DO COMBATE");
                        
        sc.close();

    }
}
