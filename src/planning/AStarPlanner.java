package planning;

import modelling.Variable;
import java.util.*;

public class AStarPlanner implements Planner {

    private final Map<Variable, Object> initialState;
    private final Set<Action> actions;
    private final Goal goal;
    private final Heuristic heuristic;

    private boolean countNodes = false;
    private int exploredNodes = 0;

    public AStarPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal, Heuristic heuristic) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.heuristic = heuristic;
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
        Map<Map<Variable, Object>, Action> planMap = new HashMap<>();
        Map<Map<Variable, Object>, Double> gScore = new HashMap<>();
        Map<Map<Variable, Object>, Double> fScore = new HashMap<>();

        PriorityQueue<Map<Variable, Object>> open = new PriorityQueue<>(Comparator.comparingDouble(fScore::get));
        open.add(initialState);
        father.put(initialState, null);
        gScore.put(initialState, 0.0);
        fScore.put(initialState, (double) heuristic.estimate(initialState));

        while (!open.isEmpty()) {
            Map<Variable, Object> current = open.poll();
            if (countNodes) exploredNodes++;

            if (goal.isSatisfiedBy(current)) {
                return reconstructPlan(father, planMap, current);
            }

            for (Action action : actions) {
                if (action.isApplicable(current)) {
                    Map<Variable, Object> next = action.successor(current);
                    double tentativeG = gScore.get(current) + action.getCost();

                    if (tentativeG < gScore.getOrDefault(next, Double.POSITIVE_INFINITY)) {
                        father.put(next, current);
                        planMap.put(next, action);
                        gScore.put(next, tentativeG);
                        fScore.put(next, tentativeG + heuristic.estimate(next));

                        if (open.contains(next)) open.remove(next); // mettre à jour la priorité
                        open.add(next);
                    }
                }
            }
        }

        return null; // aucun plan trouvé
    }

    private List<Action> reconstructPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father,
                                         Map<Map<Variable, Object>, Action> planMap,
                                         Map<Variable, Object> goalState) {
        LinkedList<Action> path = new LinkedList<>();
        Map<Variable, Object> current = goalState;
        while (father.get(current) != null) {
            path.addFirst(planMap.get(current));
            current = father.get(current);
        }
        return path;
    }

    public void activateNodeCount(boolean activate) { this.countNodes = activate; }

    public int getExploredNodeCount() { return exploredNodes; }
}
