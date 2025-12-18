package blocksworld;

import java.util.*;
import modelling.Variable;
import modelling.BooleanVariable;

public class BlocksWorldVariables {
    private int nbBlocks;
    private int nbPiles;
    private Set<Variable> allVariables; 
    private List<Variable> on; 
    private List<BooleanVariable> fixed; 
    private List<BooleanVariable> free;

   public BlocksWorldVariables(int nbBlocks, int nbPiles) {
        if (nbBlocks <= 0 || nbPiles <= 0) {
            throw new IllegalArgumentException("Nombre de blocs et de piles doivent être > 0");
        }
        this.nbBlocks = nbBlocks;
        this.nbPiles = nbPiles;

        this.on = new ArrayList<>(nbBlocks);
        this.fixed = new ArrayList<>(nbBlocks);
        this.free = new ArrayList<>(nbPiles);
        this.allVariables = new LinkedHashSet<>();

        buildVariables();
    }

    private void buildVariables() {
        // Variables on_b
        for (int b = 0; b < nbBlocks; b++) {
            Set<Object> domainOnB = new LinkedHashSet<>();

            // Piles codées par des entiers négatifs -(p+1) pour p = 0..nbPiles-1
            for (int p = 0; p < nbPiles; p++) {
                domainOnB.add(-(p + 1));
            }

            // Blocs codés par 0..nbBlocks-1 sauf b lui-même
            for (int bPrime = 0; bPrime < nbBlocks; bPrime++) {
                if (bPrime != b) {
                    domainOnB.add(bPrime);
                }
            }

            Variable on_b = new Variable("on_" + b, domainOnB);
            on.add(on_b);
            allVariables.add(on_b);

            // fixed_b : booléen
            BooleanVariable fixed_b = new BooleanVariable("fixed_" + b);
            fixed.add(fixed_b);
            allVariables.add(fixed_b);
        }

        // free_p : booléen pour chaque pile
        for (int p = 0; p < nbPiles; p++) {
            BooleanVariable free_p = new BooleanVariable("free_" + p);
            free.add(free_p);
            allVariables.add(free_p);
        }
    }

    /** Ensemble de toutes les variables (on, fixed, free) */
    public Set<Variable> getAllVariables() {
        return Collections.unmodifiableSet(allVariables);
    }

    /** Accès direct à on_b */
    public List<Variable> getOn() {
        return on;
    }

    /** Accès direct à fixed_b */
    public List<BooleanVariable> getFixed() {
        return fixed;
    }

    /** Accès direct à free_p */
    public  List<BooleanVariable> getFree() {
        return free;
    }

    public int getNbBlocks() {
        return nbBlocks;
    }

    public int getNbPiles() {
        return nbPiles;
    }
}

