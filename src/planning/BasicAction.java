package planning;

import java.util.*;
import modelling.*;

public class BasicAction implements Action  {
    
    public Map<Variable, Object> precondition;
    public Map<Variable, Object> effet;
    public int cost;




    public BasicAction(Map<Variable, Object> precondition, Map<Variable, Object> effet, int cost) {
        this.precondition = precondition;
        this.effet = effet;
        this.cost = cost;
    }


      @Override
    public boolean isApplicable(Map<Variable, Object> etat) {
        for (Map.Entry<Variable, Object> entry : precondition.entrySet()) {
            Variable var = entry.getKey();
            Object value = entry.getValue();
            if (!etat.containsKey(var) || !etat.get(var).equals(value)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Map<Variable, Object> successor(Map<Variable, Object> etat) {
        if (!isApplicable(etat)) {
            throw new IllegalStateException("Action ne faisable");
        }
        // Créer une copie de létat
        
        Map<Variable, Object> newEtat = new HashMap<>(etat);


        // Appliquer leffet

        for (Map.Entry<Variable, Object> entry : effet.entrySet()) {
            newEtat.put(entry.getKey(), entry.getValue());
        }
        return newEtat;
    }

    @Override
    public int getCost() {
        return this.cost;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("{");
        boolean first = true;
        for (Map.Entry<Variable, Object> entry : precondition.entrySet()) {
            if (!first) sb.append(", ");
            sb.append(entry.getKey().getName()).append(":").append(entry.getValue());
            first = false;
        }
        sb.append("} -> {");

        first = true;
        for (Map.Entry<Variable, Object> entry : effet.entrySet()) {
            if (!first) sb.append(", ");
            sb.append(entry.getKey().getName()).append(":").append(entry.getValue());
            first = false;
        }
        sb.append("} (coût=").append(cost).append(")");

        return sb.toString();
    }

}




