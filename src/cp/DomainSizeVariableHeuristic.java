package cp;


import java.util.Map;
import java.util.Set;
import modelling.*;


public class DomainSizeVariableHeuristic implements VariableHeuristic {
    private final boolean preferLargest;

    public DomainSizeVariableHeuristic(boolean preferLargest) {
        this.preferLargest = preferLargest;
    }

    @Override
    public Variable best(Set<Variable> vars, Map<Variable, Set<Object>> domains) {
        Variable best = null;
        int bestSize = preferLargest ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Variable v : vars) {
            int size = domains.get(v).size();
            if (best == null || (preferLargest && size > bestSize) || (!preferLargest && size < bestSize)) {
                best = v;
                bestSize = size;
            }
        }
        return best;
    }
}

