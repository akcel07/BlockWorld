package cp;

import java.util.*;
import modelling.*;

public class MainCp {

    public static void main(String[] args) {

        // --- Création des variables ---
        Variable A = new Variable("A", new HashSet<>(Arrays.asList(1, 2, 3)));
        Variable B = new Variable("B", new HashSet<>(Arrays.asList(1, 2, 3)));
        Variable C = new Variable("C", new HashSet<>(Arrays.asList(1, 2, 3)));

        Set<Variable> variables = new HashSet<>(Arrays.asList(A, B, C));

        // --- Création des contraintes ---
        Set<Constraint> constraints = new HashSet<>();
        constraints.add(new DifferenceConstraint(A, B)); // A != B
        constraints.add(new DifferenceConstraint(B, C)); // B != C
        constraints.add(new DifferenceConstraint(A, C)); // A != C

        // --- Test de la Cohérence d'Arc (ArcConsistency) ---
        System.out.println("Test de la Cohérence d'Arc (ArcConsistency) :");
        ArcConsistency ac = new ArcConsistency(constraints);
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) {
            domains.put(v, new HashSet<>(v.getDomain()));
        }
        boolean acResult = ac.ac1(domains);
        System.out.println("Cohérence d'arc appliquée : " + acResult);

        // --- Test du BacktrackSolver ---
        System.out.println("\nTest du BacktrackSolver :");
        BacktrackSolver backtrackSolver = new BacktrackSolver(variables, constraints);
        Map<Variable, Object> backtrackSolution = backtrackSolver.solve();
        afficherSolution(backtrackSolution);

        // --- Test du MACSolver ---
        System.out.println("\nTest du MACSolver :");
        MACSolver macSolver = new MACSolver(variables, constraints);
        Map<Variable, Object> macSolution = macSolver.solve();
        afficherSolution(macSolution);

        // --- Test du HeuristicMACSolver avec heuristiques de variable et de valeur ---
        System.out.println("\nTest du HeuristicMACSolver avec heuristique de variable (NbConstraints) et heuristique de valeur (Random) :");
        VariableHeuristic varHeuristic = new NbConstraintsVariableHeuristic(constraints, true); // Prendre la variable la plus contraignante
        ValueHeuristic valHeuristic = new RandomValueHeuristic(new Random()); // Valeurs aléatoires

        HeuristicMACSolver heuristicMACSolver = new HeuristicMACSolver(variables, constraints, varHeuristic, valHeuristic);
        Map<Variable, Object> heuristicMACSolution = heuristicMACSolver.solve();
        afficherSolution(heuristicMACSolution);

        // --- Test du HeuristicMACSolver avec heuristique de variable (DomainSize) ---
        System.out.println("\nTest du HeuristicMACSolver avec heuristique de variable (DomainSize) et heuristique de valeur (Random) :");
        VariableHeuristic varHeuristicDomainSize = new DomainSizeVariableHeuristic(true); // Préférer la variable avec le plus grand domaine
        HeuristicMACSolver heuristicMACSolverDomainSize = new HeuristicMACSolver(variables, constraints, varHeuristicDomainSize, valHeuristic);
        Map<Variable, Object> heuristicMACDomainSizeSolution = heuristicMACSolverDomainSize.solve();
        afficherSolution(heuristicMACDomainSizeSolution);
    }

    // Méthode pour afficher la solution
    private static void afficherSolution(Map<Variable, Object> solution) {
        if (solution != null) {
            System.out.println("Solution trouvée :");
            for (Variable v : solution.keySet()) {
                System.out.println(v.getName() + " = " + solution.get(v));
            }
        } else {
            System.out.println("Aucune solution trouvée !");
        }
    }
}
