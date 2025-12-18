package planning;
import java.util.Map;
import modelling.*;


public interface Goal {
    boolean isSatisfiedBy(Map<Variable,Object> etat);
}
