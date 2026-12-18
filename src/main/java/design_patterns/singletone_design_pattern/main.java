package design_patterns.singletone_design_pattern;

public class main {

    public static void main(String[] args) {

        Samosa samosa1 = Samosa.getSamosa();
        System.out.println(samosa1.hashCode());

        Samosa samos2 = Samosa.getSamosa();
        System.out.println(samos2.hashCode());

//        Eager way of calling singletone object
        Jalebi jalebi1 = Jalebi.getJalebi();
        Jalebi jalebi2 = Jalebi.getJalebi();

        System.out.println(jalebi1.hashCode());
        System.out.println(jalebi2.hashCode());

    }
}
