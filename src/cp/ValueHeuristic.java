package cp;

import modelling.*;

import java.util.List;
import java.util.Set;

public interface ValueHeuristic {
    /**
     * Retourne une liste ordonnée des valeurs du domaine (meilleure en premier).
     */
    List<Object> ordering(Variable var, Set<Object> domain);
}
