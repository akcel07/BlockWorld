package planning;

import java.util.Map;
import modelling.*;

public interface Action {

    boolean isApplicable(Map<Variable, Object> etat);


    Map<Variable, Object> successor(Map<Variable, Object> etat);


    int getCost();
}
