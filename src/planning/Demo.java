package planning;




import modelling.Variable;
import java.util.*;

public class Demo {
    public static void main(String[] args) {
        //Définition des variables
        Variable pos = new Variable("pos", Set.of("A","B","C","D","E","F"));

        //etat initial et but
        Map<Variable,Object> init = new HashMap<>();
        init.put(pos,"A");

        Map<Variable,Object> goalMap = new HashMap<>();
        goalMap.put(pos,"F");
        Goal goal = new BasicGoal(goalMap);

        //Définition des actions avec différents coûts
        Set<Action> actions = new HashSet<>();
        actions.add(new BasicAction(Map.of(pos,"A"), Map.of(pos,"B"), 1));
        actions.add(new BasicAction(Map.of(pos,"B"), Map.of(pos,"C"), 1));
        actions.add(new BasicAction(Map.of(pos,"C"), Map.of(pos,"F"), 10)); //chemin coûteux
        actions.add(new BasicAction(Map.of(pos,"B"), Map.of(pos,"D"), 2));
        actions.add(new BasicAction(Map.of(pos,"D"), Map.of(pos,"E"), 1));
        actions.add(new BasicAction(Map.of(pos,"E"), Map.of(pos,"F"), 1));

        //Création des planificateurs
        Planner[] planners = {
            new DFSPlanner(init, actions, goal),
            new BFSPlanner(init, actions, goal),
            new DijkstraPlanner(init, actions, goal),
            new AStarPlanner(init, actions, goal, state -> {
                String current = (String) state.get(pos);
                return (float) ('F' - current.charAt(0));
            })
        };
        String[] names = { "DFS", "BFS", "Dijkstra", "A*" };

        //Comparaison
        System.out.println("=== Comparaison des planificateurs ===\n");
        for (int i=0;i<planners.length;i++) {
            Planner p = planners[i];
            if (p instanceof DFSPlanner) ((DFSPlanner)p).activateNodeCount(true);
            if (p instanceof BFSPlanner) ((BFSPlanner)p).activateNodeCount(true);
            if (p instanceof DijkstraPlanner) ((DijkstraPlanner)p).activateNodeCount(true);
            if (p instanceof AStarPlanner) ((AStarPlanner)p).activateNodeCount(true);

            List<Action> plan = p.plan();
            int explored = 0;
            if (p instanceof DFSPlanner) explored = ((DFSPlanner)p).getExploredNodeCount();
            if (p instanceof BFSPlanner) explored = ((BFSPlanner)p).getExploredNodeCount();
            if (p instanceof DijkstraPlanner) explored = ((DijkstraPlanner)p).getExploredNodeCount();
            if (p instanceof AStarPlanner) explored = ((AStarPlanner)p).getExploredNodeCount();

            System.out.println(names[i]+" → Nœuds explorés : "+explored);
            System.out.println("   Plan :");
            if(plan!=null) {
                for(Action a : plan) {
                    System.out.println("      "+a);
                }
            } else {
                System.out.println("      aucun plan");
            }
            System.out.println();
        }
    }
}
