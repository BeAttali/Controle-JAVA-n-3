import java.util.Scanner;

public class Main
{
    static String[][] secteurs = new String[5][3];
    static String[][] associations = new String[10][3];
    static int nbAssociations;
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choix = 0;
        RemplirTableaux();
        do
        {
            do
            {
                System.out.println("1 : Afficher les associations");
                System.out.println("2 : Budget restant");
                System.out.println("3 : Insérer une nouvelle subvention");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();

            }while(choix < 0 || choix > 3);



            switch(choix)
            {
                case 1 :

                    System.out.println("Nom association\t\tNom secteur\t\tSubvention ");
                    String assoc="";

                    for(int i = 0; i < associations.length-2; i++)
                    {

                        if(associations[i][1].equals("0"))
                        {
                            assoc = "Santé";
                        }else if(associations[i][1].equals("1"))
                        {
                            assoc = "Sport";
                        }else if(associations[i][1].equals("2"))
                        {
                            assoc = "Culture";
                        }else if(associations[i][1].equals("3"))
                        {
                            assoc = "Ecole";
                        }


                        System.out.println(associations[i][0]+"\t\t"+assoc+"\t\t\t"+associations[i][2]);
                    }

                    break;
                case 2 :

                    System.out.println("Budget restant pour chaque secteur");


                    for(int i = 0; i < secteurs.length; i++)
                    {
                        int somme2=0;
                        for(int j = 0; j < associations.length-2; j++)
                        {
                            if(Integer.parseInt(associations[j][1]) == i)
                            {
                                somme2 = Integer.parseInt(secteurs[i][2]) - Integer.parseInt(associations[j][2]) ;
                            }
                        }
                        System.out.println(secteurs[i][1]+" : "+somme2);
                    }




                    break;
                case 3 :

                    System.out.println("Ajouter une subvention :");

                    int nomSecteur;
                    boolean trouve =false;



                    do {

                        System.out.println("Nom secteur : ");
                        nomSecteur = input.nextInt();

                        //On cherhce le num dans le tableau
                        for (int i = 0; i < secteurs.length; i++) {
                            // v2 if(numClient.equals(clients[i][0]))
                            // if(String.valueOf(numeroClient).equals(clients[i][0]))
                            if (nomSecteur == Integer.parseInt(secteurs[i][0])) {
                                trouve = true;
                                break;
                            }
                        }
                        if (trouve) {
                            String reponseFleur = "";



                                int test;
                                trouve = false;

                                System.out.println("Numéro fleurs : ");
                                test = input.nextInt();


                                for (int i = 0; i < associations.length; i++) {
                                    if (test == Integer.parseInt(associations[i][0])) {
                                        trouve = true;
                                        break;
                                    }
                                }

                                if (trouve) {


                                } else {
                                    System.out.println("Le secteur n'existre pas");
                                }




                        } else {
                            System.out.println("Client inexistant");
                        }

                    }while (!trouve);



                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }

    public static void RemplirTableaux()
    {
        secteurs[0][0] = "1";
        secteurs[0][1] = "Santé";
        secteurs[0][2] = "150000";

        secteurs[1][0] = "2";
        secteurs[1][1] = "Sport";
        secteurs[1][2] = "85000";

        secteurs[2][0] = "3";
        secteurs[2][1] = "Culture";
        secteurs[2][2] = "60000";

        secteurs[3][0] = "4";
        secteurs[3][1] = "Ecole";
        secteurs[3][2] = "200000";

        secteurs[4][0] = "5";
        secteurs[4][1] = "Divers";
        secteurs[4][2] = "120000";

        associations[0][0] = "Association n°1";
        associations[0][1] = "0"; // Santé
        associations[0][2] = "20000";

        associations[1][0] = "Association n°2";
        associations[1][1] = "1"; // Sport
        associations[1][2] = "15000";

        associations[2][0] = "Association n°3";
        associations[2][1] = "2"; // Culture
        associations[2][2] = "18000";

        associations[3][0] = "Association n°4";
        associations[3][1] = "3"; // Ecole
        associations[3][2] = "25000";

        associations[4][0] = "Association n°5";
        associations[4][1] = "1"; // Sport
        associations[4][2] = "12000";

        associations[5][0] = "Association n°6";
        associations[5][1] = "0"; // Santé
        associations[5][2] = "30000";

        associations[6][0] = "Association n°7";
        associations[6][1] = "2"; // Culture
        associations[6][2] = "10000";

        associations[7][0] = "Association n°8";
        associations[7][1] = "3"; // Ecole
        associations[7][2] = "22000";

        nbAssociations = 8;
    }
}