    package datamining;

import modelling.BooleanVariable;

import java.util.*;

public class Apriori extends AbstractItemsetMiner{



    /**
     * Constructeur de la classe
     *
     * @param database
     */
    public Apriori(BooleanDatabase database) {
        super(database);
    }

    /**
     * Methode permettant de trouver tous les items singletons dont la frequence est superieure a la frequence minimale
     *
     * @param frequence
     *
     * @return l'ensemble des items singletons dont la frequence est superieure a la frequence minimale
     */
    public Set<Itemset> frequentSingletons(float frequenceMin) {
        Set<Itemset> singletons = new HashSet<>();
        for (BooleanVariable item : database.getItems()) {
            Set<BooleanVariable> singleton = java.util.Collections.singleton(item);
            float f = frequency(singleton);
            if (f >= frequenceMin) {
                singletons.add(new Itemset(singleton, f));
            }
        }
        return singletons;
    }


    /**
     * Methode permettant de trouver un ensemble trié d'items en combinant deux ensembles d'itemes
     *
     * @param ensemble1
     * @param ensemble2
     *
     * @return l'ensemble trié d'items
     */
    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> s1,
                                                    SortedSet<BooleanVariable> s2) {
        if (s1.isEmpty() || s2.isEmpty()) {
            return null;
        }
        if (s1.size() != s2.size()) {
            return null;
        }

        // derniers différents ?
        BooleanVariable last1 = s1.last();
        BooleanVariable last2 = s2.last();
        if (last1.equals(last2)) {
            return null;
        }

        // mêmes k-1 premiers ?
        SortedSet<BooleanVariable> prefix1 = s1.headSet(last1);
        SortedSet<BooleanVariable> prefix2 = s2.headSet(last2);
        if (!prefix1.equals(prefix2)) {
            return null;
        }

        SortedSet<BooleanVariable> union = new TreeSet<>(COMPARATOR);
        union.addAll(s1);
        union.add(last2); // ou last1, ça revient au même conceptuellement
        return union;
    }


    /**
     * Methode permettant de savoir si tous les sous ensembles obtenus en supprimant exactement un element de l'ensemble d'items sont contenu dans la collection d'ensembles d'items
     *
     * @param ensembleItems
     * @param collectionEnsembleItems
     *
     * @return true si tous les sous ensembles obtenus en supprimant exactement un element de l'ensemble d'items sont contenu dans la collection d'ensembles d'items, false sinon
     */
    public static boolean allSubsetsFrequent(Set<BooleanVariable> items,
                                            Collection<SortedSet<BooleanVariable>> prevLevel) {
        for (BooleanVariable removed : items) {
            SortedSet<BooleanVariable> subset = new TreeSet<>(COMPARATOR);
            subset.addAll(items);
            subset.remove(removed);
            if (!prevLevel.contains(subset)) {
                return false;
            }
        }
        return true;
    }


    @Override
public Set<Itemset> extract(float frequenceMin) {
    // niveau 1
    Set<Itemset> singletons = frequentSingletons(frequenceMin);
    Set<Itemset> result = new HashSet<>(singletons);

    // on prépare la liste des ensembles fréquents de niveau courant
    List<SortedSet<BooleanVariable>> currentLevel = new ArrayList<>();
    for (Itemset it : singletons) {
        SortedSet<BooleanVariable> s = new TreeSet<>(COMPARATOR);
        s.addAll(it.getItems());
        currentLevel.add(s);
    }

    // niveaux >= 2
    while (!currentLevel.isEmpty()) {
        List<SortedSet<BooleanVariable>> nextLevel = new ArrayList<>();

        for (int i = 0; i < currentLevel.size(); i++) {
            for (int j = i + 1; j < currentLevel.size(); j++) {

                SortedSet<BooleanVariable> candidate =
                        combine(currentLevel.get(i), currentLevel.get(j));

                if (candidate == null) {
                    continue;
                }

                // prune via antimonotonie
                if (!allSubsetsFrequent(candidate, currentLevel)) {
                    continue;
                }

                float f = frequency(candidate);
                if (f >= frequenceMin) {
                    nextLevel.add(candidate);
                    result.add(new Itemset(candidate, f));
                }
            }
        }

        currentLevel = nextLevel;
    }

    return result;
}

    @Override
    public String toString() {
        return "Apriori{" +
                "database=" + database +
                '}' + "\n";
    }
}
