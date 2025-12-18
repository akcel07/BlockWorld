package modelling;

import java.util.*;

public class Main {

    public static void main(String[] args) {
       
        Set<Object> domainX = new HashSet<>(Set.of(10, 20, 30));
        Set<Object> domainY = new HashSet<>(Set.of(5, 15, 25));

        Variable x = new Variable("x", domainX);
        Variable y = new Variable("y", domainY);
        BooleanVariable r = new BooleanVariable("R");
        BooleanVariable s = new BooleanVariable("S");

        //contraintes
        Constraint diff = new DifferenceConstraint(x, y);
        Constraint unary = new UnaryConstraint(x, Set.of(10, 30));
        Constraint impl = new Implication(r, Set.of(true), s, Set.of(true));

        //instanciations avec valeurs différentes
        Map<Variable, Object> inst1 = Map.of(x, 10, y, 5, r, true, s, true);
        Map<Variable, Object> inst2 = Map.of(x, 20, y, 15, r, false, s, true);
        Map<Variable, Object> inst3 = Map.of(x, 30, y, 25, r, true, s, false);

        List<Constraint> contraintes = List.of(diff, unary, impl);
        List<Map<Variable, Object>> instanciations = List.of(inst2, inst3, inst1);

        //Affichage
        int i = 1;
        for (Map<Variable, Object> inst : instanciations) {
            System.out.print("Instance " + i + " : {");
            inst.forEach((var, val) -> System.out.print(var.getName() + "=" + val + ", "));
            System.out.println("}");
            for (Constraint c : contraintes) {
                try {
                    boolean resultat = c.isSatisfiedBy(inst);
                    System.out.println("  " + c.getClass().getSimpleName() + " → " + resultat);
                } catch (IllegalArgumentException e) {
                    System.out.println("  " + c.getClass().getSimpleName() + " → Erreur : " + e.getMessage());
                }
            }
            System.out.println();
            i++;
        }
    }
}
