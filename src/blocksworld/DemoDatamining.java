package blocksworld;

import java.util.List;
import java.util.Random;
import java.util.Set;

import bwgeneratordemo.Demo;
import modelling.BooleanVariable;
import datamining.*;

public class DemoDatamining {

    public static void main(String[] args) {

        int nbrBlocks = 5;
        int nbrPiles = 5;
        int nbrInstances = 10000;

        float freqMin = 2.0f / 3.0f;
        float confMin = 95.0f / 100.0f;

        // Monde pour générer les variables booléennes
        BooleanBlocksWorld world = new BooleanBlocksWorld(nbrBlocks, nbrPiles);

        // Base de données avec toutes les variables
        BooleanDatabase db = new BooleanDatabase(world.getBooleanVariables());

        Random random = new Random();

        // Génération des instances
        for (int i = 0; i < nbrInstances; i++) {

            // état aléatoire
            List<List<Integer>> etat = Demo.getState(random);
            System.out.println("etat" + etat);

            // conversion → instance booléenne
            Set<BooleanVariable> instance = world.makeInstance(etat);
            System.out.println("instance "+instance);

            // ajout dans la base
            db.add(instance);
        }

        // Extraction Apriori
        Apriori apriori = new Apriori(db);
        Set<Itemset> motifs = apriori.extract(freqMin);

        System.out.println("\n=== MOTIFS FREQUENTS ===");
        for (Itemset m : motifs)
            System.out.println(m);

        // Extraction règles
        BruteForceAssociationRuleMiner miner = new BruteForceAssociationRuleMiner(db);
        Set<AssociationRule> rules = miner.extract(freqMin, confMin);

        System.out.println("\n=== REGLES D'ASSOCIATION ===");
        for (AssociationRule r : rules)
            System.out.println(r);
    }
}
