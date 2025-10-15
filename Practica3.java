    import java.util.InputMismatchException;
    import java.util.Scanner;

public class Practica3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Declarem totes les variables que utilitzarem amb el menú

        String nomcomplert;
        int edat;
        double pes;
        double alçada;

        //Li donem un valor nul a tots aquests valors per poder-ho utilitzar després a tots els "case"

        nomcomplert = null;
        edat = 0;
        pes = 0;
        alçada = 0;

        while (true) {
            

            int opcio;
            System.out.println("-----MENÚ D'INICI-----");
            System.out.println("1. Introdueix dades");
            System.out.println("2. Modificar dades");
            System.out.println("3. Visualitzar dades");
            System.out.println("4. Sortir");
            opcio = sc.nextInt();
            sc.nextLine();
            

        //Fem el menú d'inici


            switch (opcio) {
                
                case 1: //Introduir dades
                boolean intent;
                    System.out.println("Introdueix el nom complert");
                    nomcomplert = sc.nextLine();
                        if (nomcomplert.isEmpty()) { 
                            System.out.println("Error: El nom no pot quedar buit");
                        }
                        //Aquest patró l'utilitzo per forçar que si a la variable "string" del nom hi posen únicament números, salti error
                        else if (nomcomplert.matches("\\d+")) {
                            System.out.println("Error: el nom no pot contenir únicament números");}

                    try { 
                        System.out.println("Introdueixi l'edat");
                        edat = sc.nextInt();
                        if (edat>120) {
                            System.out.println("Error: L'edat ha de ser un enter positiu ≤ 120");
                        }
                    } catch (InputMismatchException e) { System.out.println("Error, format invàlid");
                        sc.nextLine();
                        continue;
                    }

                    try {
                        System.out.println("Introdueix el pes (Kg)");
                        pes = sc.nextDouble();
                        if (pes>400) { 
                            System.out.println("Error: El pes ha de ser un decimal positiu raonable");} 
                        
                    } catch (InputMismatchException e) { System.out.println("Error, format invàlid");
                        sc.nextLine();
                        continue;
                    }
                    
                    try {
                        System.out.println("Introdueix l'alçada (m)");
                        alçada = sc.nextDouble();
                            if (alçada<0.5 && alçada>2.5 ) {
                                System.out.println("Error: L'alçada ha de ser un decimal positiu entre 0.5 i 2.5 metres");
                            }
                            
                            else {
                                System.out.println("Dades registrades correctament!");
                            }
                        
                    } catch (InputMismatchException e) { System.out.println("Error, format invàlid");
                        sc.nextLine();
                        continue;
                    }
                    
                break;
                    
                case 2: //Visualitzar les dades

                    System.out.println("Visualització de dades:");
                    System.out.println("Nom: " + nomcomplert);
                    System.out.println("Edat: " + edat);
                    System.out.println("Pes: " + pes);
                    System.out.println("Alçada : " + alçada);
                    System.out.println();

                    //Li demanem a l'usuari si vol modificar alguna dada en concret

                        int opciomodificar;

                        System.out.println("Vols modificar alguna dada?");
                        System.out.println("5. Nom");
                        System.out.println("6. Edat");
                        System.out.println("7. Pes");
                        System.out.println("8. Alçada");
                        System.out.println("9. No vull modificar res");
                        opciomodificar = sc.nextInt();
                    
                    //Fem un menú nou per decidir quina dada es vol modificar

                        switch (opciomodificar) {

                            case 5 :
                                sc.nextLine();
                                System.out.println("Introdueix el nom nou:");
                                nomcomplert = sc.nextLine();

                                break;
                            case 6:
                                    try {
                                        System.out.println("Introdueix l'edat nova:");
                                        edat = sc.nextInt();
                                        
                                    }catch (InputMismatchException e) {System.out.println("Error, format invàlid");
                                        sc.nextLine();
                                        continue;
                                    }
                                break;
                            case 7: 
                                    try {
                                        System.out.println("Introdueix el pes nou (Kg):");
                                        pes = sc.nextDouble();
                                        
                                    } catch (InputMismatchException e) { System.out.println("Error, format invàlid");
                                        sc.nextLine();
                                        continue;
                                    }
                                break;
                            case 8:
                                    try { 
                                        System.out.println("Introdueix l'alçada nova (m)");
                                        alçada = sc.nextDouble();
                                        
                                    } catch (InputMismatchException e) { System.out.println("Error, format invàlid");
                                        sc.nextLine();
                                        continue;
                                    }
                                break;
                            case 9: 
                                System.out.println("Tornant al menú inicial");
                                break;
                            }
                break;

                case 3: //Visualitzem les dades i calculem paràmetres

                    //Introduim variables

                    double imc;
                    int freqmax;
                    double aiguadiaria;
                    int anyaprox;

                    //Introduim valors

                    imc = (pes/(alçada * alçada));
                    freqmax = (220 - edat);
                    aiguadiaria = ((35 * pes) / 1000);
                    anyaprox = (2025 - edat);

                        System.out.println("Nom: " + nomcomplert);
                        sc.nextLine();

                        System.out.println("IMC (Índex de massa corporal): " + imc);
                            if (imc < 18.5) { System.out.println("El teu IMC equival a pes baix.");}
                            else if (imc > 18.5 && imc < 24.9) { System.out.println("El teu IMC equival a pes normal.");}
                            else if (imc > 25 && imc < 29.9 ) {System.out.println("El teu IMC equival a sobrepès.");}
                            else System.out.println("El teu pes equival a obesitat.");
                        sc.nextLine();

                        System.out.println("Freqüència cardíaca màxima estimada: " + freqmax);
                        System.out.println("La freqüència cardíaca objectiu està entre " + (0.5 * (220 - edat)) + " i " + (0.85 * (220 - edat)));
                        sc.nextLine();

                        System.out.println("L'aigua diària recomanada és de " + aiguadiaria + " litres");
                        sc.nextLine();
                        
                        System.out.println("L'any de naixement aproximat és el " + anyaprox);
                        sc.nextLine();
                break;

                case 4: //Tanquem el menú

                    System.out.println("El menú s'ha tancat correctament!");
                    sc.nextLine();
                    sc.close();
                break;
                    }
        }
    }
}
