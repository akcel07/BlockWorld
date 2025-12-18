package modelling;

import java.util.*;

public class Implication implements Constraint {
    private Variable var1,var2;
    private Set<Object> s1,s2;

    public Implication(Variable var1,Set<Object> s1,Variable var2,Set<Object> s2){
        this.var1=var1;
        this.s1=s1;
        this.var2=var2;
        this.s2=s2;
    }

      @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(var1);
        scope.add(var2);
        return scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) throws IllegalArgumentException {
        // Vérifie que toutes les variables du scope sont présentes
        for (Variable v : getScope()) {
            if (!assignment.containsKey(v)) {
                throw new IllegalArgumentException(
                    "Aucune valeur assignée pour la variable : " + v
                );
            }
        }

        Object valeur1 = assignment.get(var1); 
        Object valeur2 = assignment.get(var2); 

        // (v1 ∈ s1) → (v2 ∈ s2)
        if (s1.contains(valeur1)) {
            return s2.contains(valeur2);
        }

        return true; //si var1 ∉ s1, la contrainte est automatiquement satisfaite
    }
}

