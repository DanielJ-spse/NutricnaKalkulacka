package ui;

import java.util.Scanner;

public class VstupValidator {
    private final Scanner sc;

    public VstupValidator(Scanner sc) {
        this.sc = sc;
    }

    public String text(String vyzva) {
        System.out.print(vyzva);
        return sc.nextLine().trim();
    }

    /** cele cislo */
    public int celeCislo(String vyzva) {
        return celeCisloVRozsahu(vyzva, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /**cislo v rozsahu min - max vratane */
    public int cisloVRozsahu(String vyzva, int min, int max) {
        return celeCisloVRozsahu(vyzva, min, max);
    }

    private int celeCisloVRozsahu(String vyzva, int min, int max) {
        while (true) {
            try {
                int cislo = Integer.parseInt(text(vyzva));
                if (cislo >= min && cislo <= max) {
                    return cislo;
                }
                System.out.println("Zadaj cislo od " + min + " do " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Zadaj cele cislo.");
            }
        }
    }

    /** prijme aj ciarku namiesto bodky */
    public double desatinneCislo(String vyzva) {
        while (true) {
            try {
                return Double.parseDouble(text(vyzva).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Zadaj cislo.");
            }
        }
    }
}
