package cp;

import java.util.*;

import modelling.*;


public class HeuristicMACSolver extends AbstractSolver {
    private final ArcConsistency ac;
    private final VariableHeuristic varHeuristic;
    private final ValueHeuristic valHeuristic;

    public HeuristicMACSolver(Set<Variable> variables,
                              Set<Constraint> constraints,
                              VariableHeuristic varHeuristic,
                              ValueHeuristic valHeuristic) {
        super(variables, constraints);
        this.ac = new ArcConsistency(constraints);
        this.varHeuristic = varHeuristic;
        this.valHeuristic = valHeuristic;
    }

    @Override
    public Map<Variable, Object> solve() {
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) domains.put(v, new HashSet<>(v.getDomain()));

        if (!ac.ac1(domains)) return null;
        return backtrack(new HashMap<>(), domains);
    }

    private Map<Variable, Object> backtrack(Map<Variable, Object> assignment,
                                            Map<Variable, Set<Object>> domains) {
        if (assignment.size() == variables.size()) return assignment;

        // ensemble des variables non instanciées
        Set<Variable> unassigned = new HashSet<>();
        for (Variable v : variables) if (!assignment.containsKey(v)) unassigned.add(v);

        Variable var = varHeuristic.best(unassigned, domains);
        if (var == null) return null;

        List<Object> values = valHeuristic.ordering(var, domains.get(var));
        for (Object val : values) {
            Map<Variable, Object> newAssign = new HashMap<>(assignment);
            newAssign.put(var, val);

            Map<Variable, Set<Object>> newDomains = deepCopyDomains(domains);
            newDomains.put(var, new HashSet<>(Collections.singleton(val)));

            if (!ac.ac1(newDomains)) continue;
            if (!isConsistent(newAssign)) continue;

            Map<Variable, Object> result = backtrack(newAssign, newDomains);
            if (result != null) return result;
        }
        return null;
    }

    private Map<Variable, Set<Object>> deepCopyDomains(Map<Variable, Set<Object>> domains) {
        Map<Variable, Set<Object>> copy = new HashMap<>();
        for (Map.Entry<Variable, Set<Object>> e : domains.entrySet()) {
            copy.put(e.getKey(), new HashSet<>(e.getValue()));
        }
        return copy;
    }
}
