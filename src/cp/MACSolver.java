package cp;

import java.util.*;
import modelling.*;

public class MACSolver extends AbstractSolver {
    private final ArcConsistency ac;

    public MACSolver(Set<Variable> variables, Set<Constraint> constraints) {
        super(variables, constraints);
        this.ac = new ArcConsistency(constraints);
    }

    @Override
    public Map<Variable, Object> solve() {
        // initialiser domaines à partir des variables
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) domains.put(v, new HashSet<>(v.getDomain()));

        // appliquer AC1 initial
        if (!ac.ac1(domains)) return null;

        return macBacktrack(new HashMap<>(), domains);
    }

    private Map<Variable, Object> macBacktrack(Map<Variable, Object> assignment,
                                               Map<Variable, Set<Object>> domains) {
        if (assignment.size() == variables.size()) return assignment;

        // choisir la prochaine variable non assignée (simple choix: première libre)
        Variable var = null;
        for (Variable v : variables) if (!assignment.containsKey(v)) { var = v; break; }
        if (var == null) return assignment;

        Set<Object> domainVar = new HashSet<>(domains.get(var));
        for (Object value : domainVar) {
            // préparer nouvelle affectation et nouveaux domaines
            Map<Variable, Object> newAssign = new HashMap<>(assignment);
            newAssign.put(var, value);

            Map<Variable, Set<Object>> newDomains = deepCopyDomains(domains);
            // restreindre domaine de var à {value}
            newDomains.put(var, new HashSet<>(Collections.singleton(value)));

            // appliquer AC1 après l'hypothèse
            if (!ac.ac1(newDomains)) continue; // échec

            // vérifier cohérence locale (facultatif car AC1 a vérifié bcp)
            if (!isConsistent(newAssign)) continue;

            Map<Variable, Object> result = macBacktrack(newAssign, newDomains);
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
