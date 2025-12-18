package blocksworld;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import modelling.BooleanVariable;

public class BooleanBlocksWorld extends BlocksWorldVariables {

    private Set<BooleanVariable> booleanVariables;

    public BooleanBlocksWorld(int nbrBlocks, int nbrPiles) {
        super(nbrBlocks, nbrPiles);
        this.booleanVariables = new HashSet<>();

        // Génération des variables on(b,b')
        for (int i = 0; i < nbrBlocks; i++) {
            for (int j = 0; j < nbrBlocks; j++) {
                if (i != j) {
                    BooleanVariable on = new BooleanVariable("on" + i + "," + j);
                    this.booleanVariables.add(on);
                }
            }

            // Variables on-table(b,p)
            for (int p = 0; p < nbrPiles; p++) {
                BooleanVariable onTable = new BooleanVariable("on-table" + i + "," + p);
                this.booleanVariables.add(onTable);
            }
        }

        // Ajout des variables fixed(b) et free(p) héritées de BlocksWorld
        this.booleanVariables.addAll(getFixed());
        this.booleanVariables.addAll(getFree());
    }

    /**
     * Retourne l'ensemble de toutes les variables booléennes définies pour ce monde.
     */
    public Set<BooleanVariable> getBooleanVariables() {
        return this.booleanVariables;
    }

    public int getNumBlocks() {
        return super.getNbBlocks();
    }

    public int getNumPiles() {
        return super.getNbPiles();
    }

    /**
     * Convertit un état (liste de piles) en un ensemble de variables booléennes vraies.
     * Cette méthode applique la propositionnalisation décrite dans l'énoncé.
     */
    public Set<BooleanVariable> makeInstance(List<List<Integer>> state) {
        Set<BooleanVariable> instance = new HashSet<>();

        for (int pile = 0; pile < state.size(); pile++) {
            List<Integer> pileBlocks = state.get(pile);

            // Pile vide → free(p) = true
            if (pileBlocks.isEmpty()) {
                instance.add(new BooleanVariable("free_" + pile));
                continue;
            }

            // Bloc du bas → on-table(b,p)
            int bottom = pileBlocks.get(0);
            instance.add(new BooleanVariable("on-table" + bottom + "," + pile));

            // Pour chaque bloc de la pile sauf le dernier
            for (int i = 0; i < pileBlocks.size() - 1; i++) {
                int support = pileBlocks.get(i);         // bloc en dessous
                int above = pileBlocks.get(i + 1);       // bloc au-dessus

                // on(above, support)
                instance.add(new BooleanVariable("on" + above + "," + support));

                // fixed(support) = true (il a un bloc au-dessus)
                instance.add(new BooleanVariable("fixed_" + support));
            }
        }

        return instance;
    }
}
