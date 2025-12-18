package modelling;

import java.util.*;

public class Variable{


private String nom;
private Set<Object> domain;


    public Variable(String nom, Set<Object> domain){
        this.nom= nom;
        this.domain = domain;
    }

    @Override
    public boolean equals(Object obj){
       if (obj == null){

       return false;
       }
       if (!(obj instanceof Variable)){
        return false;
       }
       Variable other = (Variable) obj;
      return Objects.equals(nom, other.nom);
    }
    public String getName(){
        return this.nom;
        
    }
    public Set<Object>  getDomain(){
        return this.domain;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(nom);                     
    }


    @Override
    public String toString() {
        return this.nom;
    }

}