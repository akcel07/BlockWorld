package cp;

import java.util.*;
import modelling.*;

public class ArcConsistency {
    private final Set<Constraint> constraints;

    public ArcConsistency(Set<Constraint> constraints) {
        this.constraints = Objects.requireNonNull(constraints);
        for (Constraint c : constraints) {
            int size = c.getScope().size();
            if (size != 1 && size != 2) {
                throw new IllegalArgumentException("Ni unaire ni binaire: " + c);
            }
        }
    }

    // Cohérence de nœud : contraintes unaires
    public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domains) {
        boolean anyEmpty = false;
        for (Constraint c : constraints) {
            if (c.getScope().size() != 1) continue;
            Variable var = c.getScope().iterator().next();
            Set<Object> dom = domains.get(var);
            if (dom == null) continue;

            Set<Object> toRemove = new HashSet<>();
            for (Object v : dom) {
                Map<Variable, Object> assign = new HashMap<>();
                assign.put(var, v);
                if (!c.isSatisfiedBy(assign)) toRemove.add(v);
            }
            dom.removeAll(toRemove);
            if (dom.isEmpty()) anyEmpty = true;
        }
        return !anyEmpty;
    }

    // Revise : supprimer les valeurs de d1 sans support dans d2 pour toutes les contraintes entre v1 et v2
    public boolean revise(Variable v1, Set<Object> d1, Variable v2, Set<Object> d2) {
        boolean removed = false;
        Set<Object> toRemove = new HashSet<>();

        List<Constraint> relevantConstraints = new ArrayList<>();
        for (Constraint c : constraints) {
            if (c.getScope().size() == 2 && c.getScope().contains(v1) && c.getScope().contains(v2)) {
                relevantConstraints.add(c);
            }
        }

        if (!relevantConstraints.isEmpty()) {
            for (Object val1 : new HashSet<>(d1)) {
                boolean hasSupport = false;
                for (Object val2 : d2) {
                    boolean valid = true;
                    for (Constraint c : relevantConstraints) {
                        Map<Variable, Object> assign = new HashMap<>();
                        assign.put(v1, val1);
                        assign.put(v2, val2);
                        if (!c.isSatisfiedBy(assign)) {
                            valid = false;
                            break;
                        }
                    }
                    if (valid) {
                        hasSupport = true;
                        break;
                    }
                }
                if (!hasSupport) toRemove.add(val1);
            }
        }

        if (!toRemove.isEmpty()) {
            d1.removeAll(toRemove);
            removed = true;
        }

        return removed;
    }

    // AC1 : appliquer cohérence de nœud et binaire jusqu'à stabilité
  public boolean ac1(Map<Variable, Set<Object>> domains) {
    List<Variable> variables = new ArrayList<>(domains.keySet());

    // Cohérence de nœud d'abord
    if (!enforceNodeConsistency(domains)) {
        return false;
    }

    boolean change;
    do {
        change = false;

        for (Variable xi : variables) {
            for (Variable xj : variables) {
                if (!xi.equals(xj)) {
                    Set<Object> Di = domains.get(xi);
                    Set<Object> Dj = domains.get(xj);
                    if (Di == null || Dj == null) continue;

                    if (revise(xi, Di, xj, Dj)) {
                        change = true;
                    }
                }
            }
        }
    } while (change);

    // Vérifier qu'aucun domaine n'est vide
    for (Variable x : variables) {
        if (domains.get(x).isEmpty()) {
            return false;
        }
    }

    return true;
}
}
