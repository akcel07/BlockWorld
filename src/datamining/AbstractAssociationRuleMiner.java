package datamining;

import modelling.BooleanVariable;

import java.util.HashSet;
import java.util.Set;

public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner {

    protected BooleanDatabase database;

    public AbstractAssociationRuleMiner(BooleanDatabase database) {
        this.database = database;
    }

    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }

    public static float frequency(Set<BooleanVariable> items, Set<Itemset> itemsets) {
        for (Itemset itemset : itemsets) {
            if (itemset.getItems().equals(items)) {
                return itemset.getFrequency();
            }
        }
        throw new IllegalArgumentException("L'ensemble d'items n'apparait pas dans l'ensemble d'itemsets");
    }

    public static float confidence(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion, Set<Itemset> itemsets) {
        Set<BooleanVariable> union = new HashSet<>(premise);
        union.addAll(conclusion);
        return frequency(union, itemsets) / frequency(premise, itemsets);
    }
}
