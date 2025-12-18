package cp;

import java.util.*;
import modelling.*;

public class NbConstraintsVariableHeuristic implements VariableHeuristic {
    private final Set<Constraint> constraints;
    private final boolean preferMost; // true = prefer variables in most constraints

    public NbConstraintsVariableHeuristic(Set<Constraint> constraints, boolean preferMost) {
        this.constraints = Objects.requireNonNull(constraints);
        this.preferMost = preferMost;
    }

    @Override
    public Variable best(Set<Variable> vars, Map<Variable, Set<Object>> domains) {
        Variable best = null;
        int bestScore = preferMost ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Variable v : vars) {
            int count = 0;
            for (Constraint c : constraints) {
                if (c.getScope().contains(v)) count++;
            }
            if (best == null || (preferMost && count > bestScore) || (!preferMost && count < bestScore)) {
                best = v;
                bestScore = count;
            }
        }
        return best;
    }
}