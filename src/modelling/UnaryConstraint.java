package modelling;

import java.util.*;


public class UnaryConstraint implements Constraint {
    private Variable var;
    private Set<Object> s;

    public UnaryConstraint(Variable var, Set<Object> values) {
        this.var = var;
        // On fait une copie pour éviter toute modification externe
        this.s = new HashSet<>(values);
    }

    @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(var);
        return scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) throws IllegalArgumentException {
        // Vérifie que la var est assignée
        if (!assignment.containsKey(var)) {
            throw new IllegalArgumentException(
                "Aucune valeur assignée pour la var : " + var
            );
        }

        Object value = assignment.get(var);

        // Vérifie que la valeur assignée appartient à S
        return s.contains(value);
    }
}
