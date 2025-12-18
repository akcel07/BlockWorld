package planning;

import modelling.Variable;
import java.util.*;

public class BFSPlanner implements Planner {

    private final Map<Variable, Object> initialState;
    private final Set<Action> actions;
    private final Goal goal;

    private boolean countNodes = false;
    private int exploredNodes = 0;

    public BFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = new HashMap<>(initialState);
        this.actions = new HashSet<>(actions);
        this.goal = goal;
    }

    @Override
    public Map<Variable, Object> getInitialState() { 
        return initialState;
     }

    @Override
    public Set<Action> getActions() { return actions; }

    @Override
    public Goal getGoal() { return goal; }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;

        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();
        Queue<Map<Variable, Object>> open = new LinkedList<>();

        open.add(initialState);
        closed.add(initialState);
        father.put(initialState, null);

        if (goal.isSatisfiedBy(initialState)) return new ArrayList<>();

        while (!open.isEmpty()) {
            Map<Variable, Object> currentState = open.poll();
            if (countNodes) exploredNodes++;

            for (Action action : actions) {
                if (action.isApplicable(currentState)) {
                    Map<Variable, Object> nextState = action.successor(currentState);

                    if (!closed.contains(nextState) && !open.contains(nextState)) {
                        father.put(nextState, currentState);
                        plan.put(nextState, action);

                        if (goal.isSatisfiedBy(nextState)) {
                            return reconstructPlan(father, plan, nextState);
                        }

                        open.add(nextState);
                        closed.add(nextState);
                    }
                }
            }
        }
        return null;
    }

    private List<Action> reconstructPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father,
                                         Map<Map<Variable, Object>, Action> plan,
                                         Map<Variable, Object> goalState) {
        LinkedList<Action> bfsPlan = new LinkedList<>();
        Map<Variable, Object> current = goalState;
        while (father.get(current) != null) {
            bfsPlan.addFirst(plan.get(current));
            current = father.get(current);
        }
        return bfsPlan;
    }


    public void activateNodeCount(boolean activate) { 
        this.countNodes = activate;
    }


    public int getExploredNodeCount() { 
        return exploredNodes;
    }
}
