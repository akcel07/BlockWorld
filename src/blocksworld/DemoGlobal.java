package blocksworld;

import java.util.*;
import modelling.*;
import cp.*;
import bwui.*;
import bwmodel.*;
import javax.swing.JFrame;

public class DemoGlobal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ======================================================
        // 0) Saisie du nombre de blocs et de piles
        // ======================================================
        System.out.println("=== CONFIGURATION DU MONDE ===");

        System.out.print("Entrez le nombre de blocs : ");
        int nbrBlocks = sc.nextInt();

        System.out.print("Entrez le nombre de piles : ");
        int nbrPiles = sc.nextInt();

        System.out.println("\nMonde choisi : " + nbrBlocks + " blocs, " + nbrPiles + " piles.\n");

        // ======================================================
        // Choix du mode
        // ======================================================
        System.out.println("=== CHOIX DU MODE ===");
        System.out.println("1 - Base (normal)");
        System.out.println("2 - Croissant");
        System.out.println("3 - Régulier");
        System.out.println("4 - Croissant + Régulier");
        System.out.print("> ");

        int mode = sc.nextInt();

        // ======================================================
        // 1) Monde de base
        // ======================================================
        BlocksWorldVariables worldBase = new BlocksWorldVariables(nbrBlocks, nbrPiles);

        BlocksWorldConstraints baseConstraints =
                new BlocksWorldConstraints(nbrBlocks, nbrPiles);
        Set<Constraint> contraintes = new HashSet<>(baseConstraints.getSetConstraint());

        BlocksWorldVariables worldFinal = worldBase;

        // ======================================================
        // 2) Ajout des couches selon le choix
        // ======================================================
        BlocksWorldCroissante croissanteWorld = null;
        BlocksWorldRegular regulierWorld = null;

        switch (mode) {

            case 1:
                System.out.println(">> Mode BASE choisi");
                break;

            case 2:
                System.out.println(">> Mode CROISSANT choisi");
                croissanteWorld = new BlocksWorldCroissante(nbrBlocks, nbrPiles);
                contraintes.addAll(croissanteWorld.getConstraintCroissante());
                worldFinal = croissanteWorld;
                break;

            case 3:
                System.out.println(">> Mode RÉGULIER choisi");
                regulierWorld = new BlocksWorldRegular(nbrBlocks, nbrPiles);
                contraintes.addAll(regulierWorld.getConstraintReguliere());
                worldFinal = regulierWorld;
                break;

            case 4:
                System.out.println(">> Mode MIXTE (Croissant + Régulier)");
                croissanteWorld = new BlocksWorldCroissante(nbrBlocks, nbrPiles);
                regulierWorld = new BlocksWorldRegular(nbrBlocks, nbrPiles);
                contraintes.addAll(croissanteWorld.getConstraintCroissante());
                contraintes.addAll(regulierWorld.getConstraintReguliere());
                worldFinal = croissanteWorld;
                break;

            default:
                System.out.println("Choix invalide.");
                return;
        }

        // ======================================================
        // 3) Variables du monde FINAL
        // ======================================================
        Set<Variable> vars = new HashSet<>(worldFinal.getOn());

        // ======================================================
        // 4) Choix du solveur
        // ======================================================
        System.out.println("\n=== CHOIX DU SOLVEUR ===");
        System.out.println("1 - Backtrack");
        System.out.println("2 - MAC");
        System.out.println("3 - MAC (NbConstraints)");
        System.out.println("4 - MAC (DomainSize)");
        System.out.print("> ");

        int choixSol = sc.nextInt();

        Random alea = new Random();
        ValueHeuristic randVal = new RandomValueHeuristic(alea);

        VariableHeuristic hNb = new NbConstraintsVariableHeuristic(contraintes, false);
        VariableHeuristic hDom = new DomainSizeVariableHeuristic(false);

        Solver solver = switch (choixSol) {
            case 2 -> new MACSolver(vars, contraintes);
            case 3 -> new HeuristicMACSolver(vars, contraintes, hNb, randVal);
            case 4 -> new HeuristicMACSolver(vars, contraintes, hDom, randVal);
            default -> new BacktrackSolver(vars, contraintes);
        };

        // ======================================================
        // 5) Résolution
        // ======================================================
        long start = System.currentTimeMillis();
        Map<Variable, Object> solution = solver.solve();
        long end = System.currentTimeMillis();

        if (solution == null) {
            System.out.println("Aucune solution trouvée.");
            return;
        }

        System.out.println("\n== SOLUTION ==");
        solution.forEach((v,a)-> System.out.println(v.getName()+" = "+a));
        System.out.println("Temps : " + (end-start) + " ms");

        // ======================================================
        // 6) Visualisation graphique
        // ======================================================
        BWIntegerGUI gui = new BWIntegerGUI(nbrBlocks);
        BWState<Integer> state = DemoPlanning.makeBWState(nbrBlocks, worldFinal, solution);

        JFrame frame = new JFrame("Visualisation");
        frame.add(gui.getComponent(state));
        frame.setSize(600,400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }
}
