package datamining;

import modelling.BooleanVariable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner{

    private final Apriori apriori;

    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
        this.apriori = new Apriori(database);
    }


    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> items) {
        Set<Set<BooleanVariable>> premises = new HashSet<>();
        Set<Set<BooleanVariable>> subsets = subsets(items);

        for (Set<BooleanVariable> subset : subsets) {
            if (!subset.isEmpty() && !subset.equals(items)) {
                premises.add(subset);
            }
        }

        return premises;
    }


        // Méthode utilitaire pour générer tous les sous-ensembles
    private static <T> Set<Set<T>> subsets(Set<T> set) {
        List<T> sousList = new ArrayList<>(set);
        int n = sousList.size();
        Set<Set<T>> result = new HashSet<>();

        for (int i = 0; i < (1 << n); i++) {
            Set<T> subset = new HashSet<>();
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    subset.add(sousList.get(j));
                }
            }
            result.add(subset);
        }

        return result;
    }




    @Override
    public Set<AssociationRule> extract(float frequencyMin, float confidenceMin) {
        Set<AssociationRule> associationRules = new HashSet<>();

        // 1. on récupère tous les itemsets fréquents
        Set<Itemset> frequentItemsets = this.apriori.extract(frequencyMin);

        // 2. pour chaque itemset fréquent, on essaie de faire des règles
        for (Itemset itemset : frequentItemsets) {
            Set<BooleanVariable> items = itemset.getItems();

            // tous les sous-ensembles candidats à être prémisses
            Set<Set<BooleanVariable>> candidatePremises = allCandidatePremises(items);

            // fréquence de l'itemset complet (pour remplir l'objet AssociationRule)
            float itemsetFreq = frequency(items, frequentItemsets);

            for (Set<BooleanVariable> premise : candidatePremises) {
                // conclusion = itemset - premise
                Set<BooleanVariable> conclusion = new HashSet<>(items);
                conclusion.removeAll(premise);

                // calcul de la confiance de (premise -> conclusion)
                float conf = confidence(premise, conclusion, frequentItemsets);

                if (conf >= confidenceMin) {
                    associationRules.add(
                            new AssociationRule(premise, conclusion, itemsetFreq, conf)
                    );
                }
            }
        }
        return associationRules;
    }





    @Override
    public String toString() {
        return "BruteForceAssociationRuleMiner{" +
                "apriori=" + apriori +
                '}';
    }
}
