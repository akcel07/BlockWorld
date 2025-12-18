package blocksworld;

import java.util.*;
import javax.swing.JFrame;

import modelling.Variable;
import planning.*;
import bwmodel.*;
import bwui.*;

public class DemoPlanning {

    /** Conversion état (instanciation) -> BWState pour l'affichage graphique */
    public static BWState<Integer> makeBWState(int nbBlocks,
                                             BlocksWorldVariables world,
                                             Map<Variable, Object> etat) {
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(nbBlocks);

        for (int b = 0; b < nbBlocks; b++) {
            Variable on_b = world.getOn().get(b);
            Object val = etat.get(on_b);
            if (val instanceof Integer) {
                int v = (Integer) val;
                if (v >= 0 && v < nbBlocks) {
                    builder.setOn(b, v); // b est sur le bloc v
                }
            }
        }
        return builder.getState();
    }

    /** État INITIAL complexe (celui que tu viens de tester) */
    public static Map<Variable, Object> etatInitial(BlocksWorldVariables w) {

        Map<Variable, Object> s = new HashMap<>();

        // ====== on_* ======
        // p1 : b1 sur b3
        s.put(w.getOn().get(3), -1); // b3 sur pile 1
        s.put(w.getOn().get(1), 3);  // b1 sur b3

        // p2 : b0 sur b4
        s.put(w.getOn().get(4), -2); // b4 sur pile 2
        s.put(w.getOn().get(0), 4);  // b0 sur b4

        // p3 : b2 seul
        s.put(w.getOn().get(2), -3); // b2 sur pile 3

        // ====== fixed_* ======
        // b3 a b1 dessus, b4 a b0 dessus
        s.put(w.getFixed().get(0), false); // b0 : personne dessus
        s.put(w.getFixed().get(1), false); // b1 : personne dessus
        s.put(w.getFixed().get(2), false); // b2 : personne dessus
        s.put(w.getFixed().get(3), true);  // b3 a b1 au-dessus
        s.put(w.getFixed().get(4), true);  // b4 a b0 au-dessus

        // ====== free_* ======
        // free_0 -> pile 1, free_1 -> pile 2, free_2 -> pile 3
        s.put(w.getFree().get(0), false); // pile 1 occupée
        s.put(w.getFree().get(1), false); // pile 2 occupée
        s.put(w.getFree().get(2), false); // pile 3 occupée

        return s;
    }

    /** État BUT : tour complète b4..b0 sur pile 2 */
    public static Map<Variable, Object> etatBut(BlocksWorldVariables w) {

        Map<Variable, Object> g = new HashMap<>();

        // Tour b4 -> b3 -> b2 -> b1 -> b0 -> pile 2
        g.put(w.getOn().get(0), -2); // b0 sur pile 2
        g.put(w.getOn().get(1), 0);  // b1 sur b0
        g.put(w.getOn().get(2), 1);  // b2 sur b1
        g.put(w.getOn().get(3), 2);  // b3 sur b2
        g.put(w.getOn().get(4), 3);  // b4 sur b3

        // On ne contraint pas fixed_* / free_* dans le but
        return g;
    }

    public static void main(String[] args) {

        int nbBlocks = 5;
        int nbPiles  = 3;

        // Monde & actions
        BlocksWorldVariables world = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksAction generator = new BlocksAction(nbBlocks, nbPiles, world);
        Set<Action> actions = generator.getEnsembleDesActions();

        // États initial & but
        Map<Variable, Object> initial = etatInitial(world);
        Map<Variable, Object> objectif = etatBut(world);
        Goal goal = new BasicGoal(objectif);

        System.out.println("=== ÉTAT INITIAL ===");
        for (Variable v : world.getOn()) {
            System.out.println(v.getName() + " = " + initial.get(v));
        }

        System.out.println("\n=== BUT ===");
        for (Variable v : world.getOn()) {
            System.out.println(v.getName() + " = " + objectif.get(v));
        }

        System.out.println("\nNombre d'actions générées : " + actions.size());

        // ============================================================
        // 1) BFS
        // ============================================================
        System.out.println("\n=== PLANIFICATION BFS ===");
        BFSPlanner bfs = new BFSPlanner(initial, actions, goal);
        bfs.activateNodeCount(true);
        long t0 = System.currentTimeMillis();
        List<Action> planBFS = bfs.plan();
        long t1 = System.currentTimeMillis();

        if (planBFS == null) {
            System.out.println("❌ Aucun plan BFS");
        } else {
            System.out.println("✅ Plan BFS (" + planBFS.size() + " actions) :");
            for (Action a : planBFS) System.out.println(a);
        }
        System.out.println("Nœuds explorés BFS : " + bfs.getExploredNodeCount());
        System.out.println("Temps BFS : " + (t1 - t0) + " ms");

        // ============================================================
        // 2) DFS
        // ============================================================
        System.out.println("\n=== PLANIFICATION DFS ===");
        DFSPlanner dfs = new DFSPlanner(initial, actions, goal);
        dfs.activateNodeCount(true);
        long t2 = System.currentTimeMillis();
        List<Action> planDFS = dfs.plan();
        long t3 = System.currentTimeMillis();

        if (planDFS == null) {
            System.out.println("❌ Aucun plan DFS");
        } else {
            System.out.println("✅ Plan DFS (" + planDFS.size() + " actions) :");
            for (Action a : planDFS) System.out.println(a);
        }
        System.out.println("Nœuds explorés DFS : " + dfs.getExploredNodeCount());
        System.out.println("Temps DFS : " + (t3 - t2) + " ms");

        // ============================================================
        // 3) Dijkstra
        // ============================================================
        System.out.println("\n=== PLANIFICATION DIJKSTRA ===");
        DijkstraPlanner dijk = new DijkstraPlanner(initial, actions, goal);
        dijk.activateNodeCount(true);
        long t4 = System.currentTimeMillis();
        List<Action> planDijk = dijk.plan();
        long t5 = System.currentTimeMillis();

        if (planDijk == null) {
            System.out.println("❌ Aucun plan Dijkstra");
        } else {
            System.out.println("✅ Plan Dijkstra (" + planDijk.size() + " actions) :");
            for (Action a : planDijk) System.out.println(a);
        }
        System.out.println("Nœuds explorés Dijkstra : " + dijk.getExploredNodeCount());
        System.out.println("Temps Dijkstra : " + (t5 - t4) + " ms");

        // ============================================================
        // 4) A*
        // ============================================================
        System.out.println("\n=== PLANIFICATION A* ===");
        BlocksHeuristic h = new BlocksHeuristic(objectif);
        AStarPlanner astar = new AStarPlanner(initial, actions, goal, h);
        astar.activateNodeCount(true);
        long t6 = System.currentTimeMillis();
        List<Action> planA = astar.plan();
        long t7 = System.currentTimeMillis();

        if (planA == null) {
            System.out.println("❌ Aucun plan A*");
        } else {
            System.out.println("✅ Plan A* (" + planA.size() + " actions) :");
            for (Action a : planA) System.out.println(a);
        }
        System.out.println("Nœuds explorés A* : " + astar.getExploredNodeCount());
        System.out.println("Temps A* : " + (t7 - t6) + " ms");

        // ============================================================
        // 5) Visualisation graphique du plan BFS (si trouvé)
        // ============================================================
        if (planBFS != null && !planBFS.isEmpty()) {
            BWIntegerGUI gui = new BWIntegerGUI(nbBlocks);
            BWState<Integer> s0 = makeBWState(nbBlocks, world, initial);
            BWComponent<Integer> comp = gui.getComponent(s0);

            JFrame f = new JFrame("BlocksWorld – Plan BFS");
            f.add(comp);
            f.setSize(600, 400);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);

            Map<Variable, Object> courant = new HashMap<>(initial);
            for (Action a : planBFS) {
                try { Thread.sleep(700); } catch (Exception e) {}
                courant = a.successor(courant);
                comp.setState(makeBWState(nbBlocks, world, courant));
            }
        }
    }
}
