package planning;

import modelling.Variable;
import java.util.*;

public class DFSPlanner implements Planner {

    private final Map<Variable, Object> initialState;
    private final Set<Action> actions;
    private final Goal goal;

    private boolean countNodes = false;
    private int exploredNodes = 0;

    public DFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = new HashMap<>(initialState);
        this.actions = new HashSet<>(actions);
        this.goal = goal;
    }

    @Override
    public Map<Variable, Object> getInitialState() {
        return initialState;
    }

    @Override
    public Set<Action> getActions() {
        return actions;
    }

    @Override
    public Goal getGoal() {
        return goal;
    }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;
        Set<Map<Variable, Object>> visited = new HashSet<>();
        visited.add(initialState);
        return dfs(initialState, visited);
    }

    private List<Action> dfs(Map<Variable, Object> currentState, Set<Map<Variable, Object>> visited) {
        if (countNodes) exploredNodes++;

        if (goal.isSatisfiedBy(currentState)) return new ArrayList<>();

        for (Action action : actions) {
            if (action.isApplicable(currentState)) {
                Map<Variable, Object> nextState = action.successor(currentState);

                if (!visited.contains(nextState)) {
                    visited.add(nextState);
                    List<Action> planRestant = dfs(nextState, visited);

                    if (planRestant != null) {
                        List<Action> plan = new ArrayList<>();
                        plan.add(action);
                        plan.addAll(planRestant);
                        return plan;
                    }
                }
            }
        }
        return null;
    }


    public void activateNodeCount(boolean activate) { 
        this.countNodes = activate;
    }


    public int getExploredNodeCount() { 
        return exploredNodes;
    }
}
