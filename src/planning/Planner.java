package planning;

import java.util.*;
import modelling.*;

/**
 * Interface commune à tous les planificateurs (BFS, DFS, A*, Dijkstra...).
 */
public interface Planner {

    /**
     * Calcule un plan (liste d'actions) pour atteindre le but à partir de l'état initial.
     * @return une liste d'actions représentant le plan, ou null si aucun plan n'est trouvé.
     */
    List<Action> plan();

    /**
     * Retourne l'état initial du planificateur.
     */
    Map<Variable, Object> getInitialState();

    /**
     * Retourne l'ensemble des actions disponibles.
     */
    Set<Action> getActions();

    /**
     * Retourne le but du planificateur.
     */
    Goal getGoal();

    /**
     * Active ou désactive le comptage des nœuds explorés (utile pour les statistiques).
     */
    void activateNodeCount(boolean activate);

    /**
     * Retourne le nombre de nœuds explorés après le dernier appel à plan().
     */
    int getExploredNodeCount();
}
