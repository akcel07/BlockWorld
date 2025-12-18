package blocksworld;
/**
 * classe qui permet de construire l'ensemble des actions utilisé dans le monde de blocks
 */

import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import modelling.Variable;
import planning.Action;
import planning.BasicAction;

public class BlocksAction {

    private final int nbrBlocks;
    private final int nbrPiles;
    private final BlocksWorldVariables world;
    private final Set<Action> lesActions;



    public BlocksAction(int nbrBlocks, int nbrPiles, BlocksWorldVariables world) {
        this.nbrBlocks = nbrBlocks;
        this.nbrPiles = nbrPiles;
        this.world = world;
        this.lesActions = new HashSet<>();
        genererActions();
    }


    private Variable on(int b) {
        return world.getOn().get(b);
    }

    private Variable fixed(int b) {
        return world.getFixed().get(b);
    }

    private Variable free(int p) {
        return world.getFree().get(p);
    }

    /**
     * Génère les 4 types d’actions demandées dans l’énoncé.
     *
     * 1. b (sur b') -> b (sur b'')
     * 2. b (sur b') -> b (sur pile p)
     * 3. b (sur pile p et seul) -> b (sur b')
     * 4. b (sur pile p et seul) -> b (sur pile p')
     */
    private void genererActions() {

        // === 1. déplacer b du dessus de b' vers le dessus de b'' ===
        for (int b = 0; b < nbrBlocks; b++) {
            for (int bPrime = 0; bPrime < nbrBlocks; bPrime++) {
                if (bPrime == b) continue;
                for (int bSec = 0; bSec < nbrBlocks; bSec++) {
                    if (bSec == b || bSec == bPrime) continue;

                    Map<Variable, Object> p = new HashMap<>();
                    Map<Variable, Object> e = new HashMap<>();

                    // Préconditions :
                    //  - b est sur b'
                    //  - b est déplaçable
                    //  - la destination b'' est libre
                    p.put(on(b), bPrime);
                    p.put(fixed(b), false);
                    p.put(fixed(bSec), false);

                    // Effets :
                    //  - b est maintenant sur b''
                    //  - b' devient libre
                    //  - b'' devient occupé
                    e.put(on(b), bSec);
                    e.put(fixed(bPrime), false);
                    e.put(fixed(bSec), true);

                    lesActions.add(new BasicAction(p, e, 1));
                }
            }
        }

        // === 2. déplacer b du dessus de b' vers une pile vide p ===
        for (int b = 0; b < nbrBlocks; b++) {
            for (int bPrime = 0; bPrime < nbrBlocks; bPrime++) {
                if (bPrime == b) continue;
                for (int pPile = 0; pPile < nbrPiles; pPile++) {
                    int codePile = -(pPile + 1); // on_b = -p indique pile p

                    Map<Variable, Object> p = new HashMap<>();
                    Map<Variable, Object> e = new HashMap<>();

                    // Préconditions :
                    //  - b est sur b'
                    //  - b est déplaçable
                    //  - la pile p est vide
                    p.put(on(b), bPrime);
                    p.put(fixed(b), false);
                    p.put(free(pPile), true);

                    // Effets :
                    //  - b est maintenant sur la pile p
                    //  - b' devient libre
                    //  - la pile p devient occupée
                    e.put(on(b), codePile);
                    e.put(fixed(bPrime), false);
                    e.put(free(pPile), false);

                    lesActions.add(new BasicAction(p, e, 1));
                }
            }
        }

        // === 3. déplacer b du dessous d’une pile p vers le dessus de b' ===
        //
        // "du dessous d'une pile p" + contraintes :
        //  - on_b = -p         (b est dans la pile p)
        //  - fixed_b = false   (personne au-dessus de b => pile = {b} seulement)
        for (int b = 0; b < nbrBlocks; b++) {
            for (int pPile = 0; pPile < nbrPiles; pPile++) {
                int codePile = -(pPile + 1);
                for (int bPrime = 0; bPrime < nbrBlocks; bPrime++) {
                    if (bPrime == b) continue;

                    Map<Variable, Object> p = new HashMap<>();
                    Map<Variable, Object> e = new HashMap<>();

                    // Préconditions :
                    //  - b est dans la pile p
                    //  - b est déplaçable (seul dans la pile)
                    //  - b' est libre
                    p.put(on(b), codePile);
                    p.put(fixed(b), false);
                    p.put(fixed(bPrime), false);

                    // Effets :
                    //  - b est maintenant sur b'
                    //  - la pile p devient vide
                    //  - b' devient occupé
                    e.put(on(b), bPrime);
                    e.put(free(pPile), true);
                    e.put(fixed(bPrime), true);

                    lesActions.add(new BasicAction(p, e, 1));
                }
            }
        }

        // === 4. déplacer b du dessous d’une pile p vers une pile vide p' ===
        for (int b = 0; b < nbrBlocks; b++) {
            for (int pSource = 0; pSource < nbrPiles; pSource++) {
                int codeSource = -(pSource + 1);

                for (int pDest = 0; pDest < nbrPiles; pDest++) {
                    if (pDest == pSource) continue;
                    int codeDest = -(pDest + 1);

                    Map<Variable, Object> p = new HashMap<>();
                    Map<Variable, Object> e = new HashMap<>();

                    // Préconditions :
                    //  - b est dans la pile pSource
                    //  - b est déplaçable (seul dans la pile)
                    //  - la pile pDest est vide
                    p.put(on(b), codeSource);
                    p.put(fixed(b), false);
                    p.put(free(pDest), true);

                    // Effets :
                    //  - b est maintenant dans la pile pDest
                    //  - la pile pSource devient vide
                    //  - la pile pDest devient occupée
                    e.put(on(b), codeDest);
                    e.put(free(pSource), true);
                    e.put(free(pDest), false);

                    lesActions.add(new BasicAction(p, e, 1));
                }
            }
        }
    }

    public Set<Action> getEnsembleDesActions() {
        return lesActions;
    }

    public int getNbrBlocks() {
        return nbrBlocks;
    }

    public int getNbrPiles() {
        return nbrPiles;
    }
}
