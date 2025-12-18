/*package datamining;

import dataminingtests.AbstractAssociationRuleMinerTests;
import dataminingtests.AbstractItemsetMinerTests;
import dataminingtests.AprioriTests;
import dataminingtests.BruteForceAssociationRuleMinerTests;
import dataminingtests.ItemsetMinerTests;
import dataminingtests.AssociationRuleMinerTests;

public class TestDatamining {
    public static void main(String[] args) {

        boolean ok = true;

        // 🔹 1. Tests de base sur les itemsets
        ok = ok && AbstractItemsetMinerTests.testFrequency();
        ok = ok && AprioriTests.testFrequentSingletons();
        ok = ok && AprioriTests.testCombine();
        ok = ok && AprioriTests.testAllSubsetsFrequent();
        ok = ok && AprioriTests.testExtract();

        // 🔹 2. Tests sur les règles d'association
        ok = ok && AbstractAssociationRuleMinerTests.testFrequency();
        ok = ok && AbstractAssociationRuleMinerTests.testConfidence();
        ok = ok && BruteForceAssociationRuleMinerTests.testAllCandidatePremises();
        ok = ok && BruteForceAssociationRuleMinerTests.testExtract();

        // 🔹 3. Tests personnalisés avec tes implémentations
        //      (remplace Apriori / BruteForceAssociationRuleMiner par tes classes si besoin)
        ok = ok && new ItemsetMinerTests(
                database -> new Apriori(database)
        ).testExtract();

        ok = ok && new AssociationRuleMinerTests(
                database -> new BruteForceAssociationRuleMiner(database)
        ).testExtract();

        // 🔹 Résultat final
        System.out.println(ok ? " All tests OK" : " At least one test KO");
    }
}
*/