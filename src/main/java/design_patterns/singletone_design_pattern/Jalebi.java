package design_patterns.singletone_design_pattern;

public class Jalebi {

//    Eager way of creating singletone object
    private static Jalebi jalebi= new Jalebi();

    public static Jalebi getJalebi(){
        return jalebi;
    }
}
