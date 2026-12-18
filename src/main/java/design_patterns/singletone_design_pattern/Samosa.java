package design_patterns.singletone_design_pattern;

public class Samosa {

    private static Samosa samosa;

    private Samosa(){
    }


//    Lazy way to creating singletone object
    public static Samosa getSamosa(){
//      Object of this class
        if (samosa == null){
             samosa = new Samosa();
        }
        return samosa;
    }

}
