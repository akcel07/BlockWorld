package cp;

import java.util.*;

import modelling.Constraint;
import modelling.Variable;

public class BacktrackSolver extends AbstractSolver{
    
    public BacktrackSolver(Set<Variable> variables, Set<Constraint> constraints) {
            super(variables, constraints);
        }

        @Override
        public Map<Variable, Object> solve() {
            List<Variable> unassigned = new ArrayList<>(variables);
            return backtrack(new HashMap<>(), unassigned);
        }

        private Map<Variable, Object> backtrack(Map<Variable, Object> assignment, List<Variable> unassigned) {
            if (unassigned.isEmpty()) {
                return assignment; // solution complète
            }

            Variable var = unassigned.remove(0); // prendre la première variable non assignée

            for (Object value : var.getDomain()) {
                assignment.put(var, value);

                if (isConsistent(assignment)) {
                    Map<Variable, Object> result = backtrack(new HashMap<>(assignment), new ArrayList<>(unassigned));
                    if (result != null) {
                        return result;
                    }
                }

                assignment.remove(var); // backtrack
            }
            

            return null; // aucun choix possible
        }
    }


