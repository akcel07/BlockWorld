package planning;

import java.util.*;

import modelling.Variable;

public class BasicGoal implements Goal {
      private final Map<Variable, Object> instantiation;

    public BasicGoal(Map<Variable, Object> instantiation) {
        this.instantiation = new HashMap<>(instantiation);
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> state) {
        for (Map.Entry<Variable, Object> entry : instantiation.entrySet()) {
            Variable var = entry.getKey();
            Object expected = entry.getValue();
            if (!state.containsKey(var) || !state.get(var).equals(expected)) {
                return false;
            }
            
        }
        return true;
    }

}
