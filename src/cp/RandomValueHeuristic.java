package cp;


import java.util.*;

import modelling.Variable;


public class RandomValueHeuristic implements ValueHeuristic {
    private final Random rnd;

    public RandomValueHeuristic(Random rnd) {
        this.rnd = Objects.requireNonNull(rnd);
    }

    @Override
    public List<Object> ordering(Variable var, Set<Object> domain) {
        List<Object> list = new ArrayList<>(domain);
        Collections.shuffle(list, rnd);
        return list;
    }
}

