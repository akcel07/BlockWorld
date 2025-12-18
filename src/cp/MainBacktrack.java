package cp;

import java.util.*;
import modelling.*;

public class MainBacktrack {

    public static void main(String[] args) {

        // --- Création des variables ---
        Variable A = new Variable("A", new HashSet<>(Arrays.asList(1, 2)));
        Variable B = new Variable("B", new HashSet<>(Arrays.asList(1, 2)));
        Variable C = new Variable("C", new HashSet<>(Arrays.asList(1, 2)));

        Set<Variable> variables = new HashSet<>(Arrays.asList(A, B, C));

        // --- Création des contraintes ---
        Set<Constraint> constraints = new HashSet<>();
        constraints.add(new DifferenceConstraint(A, B));
        constraints.add(new DifferenceConstraint(B, C));

        // --- Création du solveur ---
        BacktrackSolver solver = new BacktrackSolver(variables, constraints);

        // --- Résolution ---
        Map<Variable, Object> solution = solver.solve();

        // --- Affichage ---
        if (solution != null) {
            System.out.println(" Solution trouvée :");
            for (Variable v : solution.keySet()) {
                System.out.println(v.getName() + "  " + solution.get(v));
            }
        } else {
            System.out.println(" Aucune solution trouvée !");
        }
    }
}
