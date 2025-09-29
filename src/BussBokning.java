import java.util.Scanner;

public class BussBokning {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        int[] platser = new int[20];

        boolean körProgram = true;

        while (körProgram) {
            
            System.out.println("\n--- Bussbokningssystem ---");
            System.out.println("1. Boka plats");
            System.out.println("2. Visa antal lediga platser");
            System.out.println("3. Beräkna vinst");
            System.out.println("4. Hitta bokning");
            System.out.println("5. Ta bort bokning");
            System.out.println("6. Boka fönsterplats");
            System.out.println("7. Avsluta program");
            System.out.print("Välj ett alternativ: ");

            int val = input.nextInt();

            switch (val) {
                case 1: 
                    System.out.print("Ange födelsedatum (ÅÅÅÅMMDD): ");
                    int födelsedatum = input.nextInt();

                    boolean bokad = false;
                    for (int i = 0; i < platser.length; i++) {
                        if (platser[i] == 0) { 
                            platser[i] = födelsedatum;
                            System.out.println("Plats " + (i + 1) + " är nu bokad.");
                            bokad = true;
                            break;
                        }
                    }
                    if (!bokad) {
                        System.out.println("Tyvärr, bussen är fullbokad!");
                    }
                    break;

                case 2: 
                    int lediga = 0;
                    for (int plats : platser) {
                        if (plats == 0) {
                            lediga++;
                        }
                    }
                    System.out.println("Antal lediga platser: " + lediga);
                    break;

                case 3:
                    int antalBokade = 0;
                    double vinst = 0.0;

                    for (int plats : platser) {
                        if (plats != 0) {
                            antalBokade++;
                            int föddÅr = plats / 10000; 
                            int ålder = 2025 - föddÅr; 
                            if (ålder < 18) {
                                vinst += 149.90;
                            } else {
                                vinst += 299.90;
                            }
                        }
                    }
                    System.out.println("Antal bokade platser: " + antalBokade);
                    System.out.println("Total vinst: " + vinst + " kr");
                    break;

                case 4:
                    System.out.print("Ange födelsedatum (ÅÅÅÅMMDD) att söka efter: ");
                    int sökDatum = input.nextInt();
                    boolean hittad = false;

                    for (int i = 0; i < platser.length; i++) {
                        if (platser[i] == sökDatum) {
                            System.out.println("Bokning hittad på plats " + (i + 1));
                            hittad = true;
                            break;
                        }
                    }
                    if (!hittad) {
                        System.out.println("Ingen bokning hittad för detta födelsedatum.");
                    }
                    break;

                case 5:
                    System.out.print("Ange födelsedatum (ÅÅÅÅMMDD) för att ta bort bokning: ");
                    int taBortDatum = input.nextInt();
                    boolean borttagen = false;

                    for (int i = 0; i < platser.length; i++) {
                        if (platser[i] == taBortDatum) {
                            platser[i] = 0; 
                            System.out.println("Bokning på plats " + (i + 1) + " har tagits bort.");
                            borttagen = true;
                            break;
                        }
                    }
                    if (!borttagen) {
                        System.out.println("Ingen bokning hittad för detta födelsedatum.");
                    }
                    break;

                case 6: 
                    System.out.print("Ange födelsedatum (ÅÅÅÅMMDD): ");
                    int fönsterDatum = input.nextInt();
                    boolean bokadFönster = false;

                    
                    for (int i = 0; i < platser.length; i++) {
                        int platsNummer = i + 1;
                        
                        if ((platsNummer % 4 == 1 || platsNummer % 4 == 0) && platser[i] == 0) {
                            platser[i] = fönsterDatum;
                            System.out.println("Fönsterplats " + platsNummer + " är nu bokad.");
                            bokadFönster = true;
                            break;
                        }
                    }
                    if (!bokadFönster) {
                        System.out.println("Tyvärr, inga fönsterplatser är lediga!");
                    }
                    break;

                case 7: 
                    System.out.println("Avslutar programmet...");
                    körProgram = false;
                    break;

                default:
                    System.out.println("Felaktigt val, försök igen.");
            }
        }

        input.close();
    }
}
