package blocksworld;

import java.util.*;
import modelling.*;

public class DemoModelling {

    public static void main(String[] args) {

        // Monde avec 5 blocs et 2 piles
        BlocksWorldVariables world = new BlocksWorldVariables(5, 2);

        // ===== Création de 4 configurations simples =====
        List<Map<Variable,Object>> configs = new ArrayList<>();
        configs.add(config(world, new int[]{-1,-2, 1, 0, 3}, new boolean[]{true,true,false,true,false}, new boolean[]{false,false}));
        configs.add(config(world, new int[]{ 2,-2, 4, 1,-1}, new boolean[]{false,true,true,false,true}, new boolean[]{false,false}));
        configs.add(config(world, new int[]{-1, 0, 1,-2, 3}, new boolean[]{true,true,false,true,false}, new boolean[]{false,false}));
        configs.add(config(world, new int[]{-1,-2, 1, 4, 0}, new boolean[]{true,true,false,false,true}, new boolean[]{false,false}));

        // ===== Contraintes régulières =====
        System.out.println("=== Contraintes régulières ===");
        BlocksWorldRegular reg = new BlocksWorldRegular(5, 2);
        test("régulière", reg.getSetConstraint(), configs);

        // ===== Contraintes croissantes =====
        System.out.println("\n=== Contraintes croissantes ===");
        BlocksWorldCroissante croiss = new BlocksWorldCroissante(5, 2);
        test("croissante", croiss.getSetConstraint(), configs);
    }

    // ------------------------------
    // Petite fonction simple de configuration
    // ------------------------------
    private static Map<Variable,Object> config(BlocksWorldVariables world,
                                               int[] on, boolean[] fixed, boolean[] free)
    {
        Map<Variable,Object> map = new HashMap<>();

        for (int i = 0; i < world.getOn().size(); i++)
            map.put(world.getOn().get(i), on[i]);

        for (int i = 0; i < world.getFixed().size(); i++)
            map.put(world.getFixed().get(i), fixed[i]);

        for (int i = 0; i < world.getFree().size(); i++)
            map.put(world.getFree().get(i), free[i]);

        return map;
    }

    private static void printConfig(Map<Variable,Object> config) {
    System.out.println("Configuration :");
    for (Map.Entry<Variable,Object> e : config.entrySet()) {
        System.out.println("  " + e.getKey().getName() + " = " + e.getValue());
    }
}


    // ------------------------------
    // Test des contraintes (simple)
    // ------------------------------
    private static void test(String name,
                            Set<Constraint> cons,
                            List<Map<Variable,Object>> configs)
    {
        for (int i = 0; i < configs.size(); i++) {
            Map<Variable, Object> config = configs.get(i);

            // --- Affichage de la configuration ---
            System.out.println("\n--- Configuration " + (i + 1) + " ---");
            printConfig(config);

            // --- Test des contraintes ---
            boolean ok = true;
            for (Constraint c : cons) {
                if (!c.isSatisfiedBy(config)) {
                    ok = false;
                    break;
                }
            }

            if (ok)
                System.out.println("⇒ Configuration " + (i + 1) + " respecte les contraintes " + name);
            else
                System.out.println("⇒ Configuration " + (i + 1) + " NE respecte PAS les contraintes " + name);
        }
    }

}
