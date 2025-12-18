package planning;

import modelling.Variable;
import java.util.*;

public class DijkstraPlanner implements Planner {

    private final Map<Variable, Object> initialState;
    private final Set<Action> actions;
    private final Goal goal;

    private boolean countNodes = false;
    private int exploredNodes = 0;

    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
    }

    @Override
    public Map<Variable, Object> getInitialState() { return initialState; }

    @Override
    public Set<Action> getActions() { return actions; }

    @Override
    public Goal getGoal() { return goal; }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;

        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Double> distance = new HashMap<>();

        Set<Map<Variable, Object>> open = new HashSet<>();
        open.add(initialState);
        father.put(initialState, null);
        distance.put(initialState, 0.0);

        while (!open.isEmpty()) {
            // Choisir l'état avec la distance minimale
            Map<Variable, Object> current = null;
            double minDist = Double.POSITIVE_INFINITY;
            for (Map<Variable, Object> s : open) {
                double d = distance.getOrDefault(s, Double.POSITIVE_INFINITY);
                if (d < minDist) {
                    minDist = d;
                    current = s;
                }
            }

            if (current == null) break;
            open.remove(current);
            if (countNodes) exploredNodes++;

            if (goal.isSatisfiedBy(current)) {
                return reconstructPlan(father, plan, current);
            }

            for (Action action : actions) {
                if (action.isApplicable(current)) {
                    Map<Variable, Object> next = action.successor(current);
                    double tentativeDist = distance.get(current) + action.getCost();

                    if (tentativeDist < distance.getOrDefault(next, Double.POSITIVE_INFINITY)) {
                        distance.put(next, tentativeDist);
                        father.put(next, current);
                        plan.put(next, action);
                        open.add(next);
                    }
                }
            }
        }
        return null;
    }

    private List<Action> reconstructPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father,
                                         Map<Map<Variable, Object>, Action> plan,
                                         Map<Variable, Object> goalState) {
        LinkedList<Action> path = new LinkedList<>();
        Map<Variable, Object> current = goalState;
        while (father.get(current) != null) {
            path.addFirst(plan.get(current));
            current = father.get(current);
        }
        return path;
    }





    //exercice 11 : gestion des sondes
    public void activateNodeCount(boolean activate) { 
        this.countNodes = activate;
    }
    public int getExploredNodeCount() { 
        return exploredNodes; 
    }
}
