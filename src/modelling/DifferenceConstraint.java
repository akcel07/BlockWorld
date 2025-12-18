package modelling;

import java.util.*;


public class DifferenceConstraint implements Constraint {
    
    private Variable var1,var2;
    public DifferenceConstraint(Variable var1,Variable var2){
        this.var1=var1;
        this.var2=var2;

    }


    @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(this.var1);
        scope.add(this.var2);
        return scope;
    }



    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) throws IllegalArgumentException {
        //on vérifie que toutes les variables du scope sont présentes
        for (Variable v : getScope()) {
            if (!assignment.containsKey(v)) {
                throw new IllegalArgumentException(
                    "Aucune valeur assignée pour la variable : " + v
                );
            }
        }

        //vérifie v1 != v2
        return !assignment.get(this.var1).equals(assignment.get(this.var2));
    }

}







