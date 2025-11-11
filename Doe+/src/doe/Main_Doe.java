package doe;

import java.util.ArrayList;
import java.util.Scanner;

public class Main_Doe {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        
        int com = 0;
        int codigo;

        // TELA INICIAL
        do {
            System.out.println("""
                           
                           =======TELA INICIAL=====
                           1 - LOGIN
                           2 - CADASTRAR
                           3 - SAIR""");
            System.out.print("Comando: ");
            com = scn.nextInt();

            switch (com) {
                case 1:
                    int com2;
                    scn.nextLine();
                    System.out.print("Digite o email: ");
                    String email = scn.nextLine();
                    
                    
                    
                    
                    do {
                        System.out.println("""
                           ==========MENU==========
                           1 - PERFIL
                           2 - FAZER DOACAO
                           3 - ENCERRAR CONTA
                           4 - SAIR""");
                        System.out.print("Comando: ");
                        com2 = scn.nextInt();

                        switch (com2) {
                            case 1:
                                
                                break;
                            case 2:
                                
                                break;
                            case 3:
                                
                                break;
                            case 4:
                                
                                break;
                        }
                    } while (com2 != 4);
                    break;
                case 2:
                    
                    break;
                case 3:

                    break;
            }
        } while (com != 3);

    }
}
