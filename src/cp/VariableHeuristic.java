package cp;

import modelling.*;

import java.util.Map;
import java.util.Set;

public interface VariableHeuristic {
  
    Variable best(Set<Variable> vars, Map<Variable, Set<Object>> domains);
}

