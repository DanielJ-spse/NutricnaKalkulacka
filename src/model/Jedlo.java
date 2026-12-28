package model;

/*
 * Jedna potravina z katalógu, standard preset hodnoty je 100 g.
 */

public record Jedlo(
        String nazov,
        String kategoria,
        double kcal,
        double bielkoviny,
        double tuky,
        double uhlohydraty,
        double vlaknina,
        double cukry,
        double sol
) {
}
