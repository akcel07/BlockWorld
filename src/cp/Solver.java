package cp;

import modelling.Variable; 
import java .util.*;

public interface Solver{

    Map<Variable,Object> solve();
}