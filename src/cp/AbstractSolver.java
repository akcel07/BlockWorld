package cp;

import modelling.Constraint;
import modelling.Variable;
import java.util.Map;
import java.util.Set;

public abstract class AbstractSolver implements Solver {

    protected final Set<Variable> variables;               
    protected final Set<Constraint> constraints;

    public AbstractSolver(Set<Variable> variables, Set<Constraint> constraints) {
        this.variables = variables;
        this.constraints = constraints;
    }

    // Vérifie la cohérence locale d'une affectation partielle
    public boolean isConsistent(Map<Variable, Object> assignment) {
        for (Constraint c : constraints) {
            Set<Variable> scope = c.getScope();

            //  Vérifie si toutes les variables de la contrainte sont déjà assignées
            if (assignment.keySet().containsAll(scope)) {
                // Si oui, on teste la contrainte
                if (!c.isSatisfiedBy(assignment)) {
                    return false; // incohérente
                }
            }
            //sinon, on ignore cette contrainte pour l’instant
        }
        return true;
    }
}
