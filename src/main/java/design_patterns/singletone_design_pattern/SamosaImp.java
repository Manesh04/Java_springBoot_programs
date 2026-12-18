package design_patterns.singletone_design_pattern;

public class SamosaImp {

    private static SamosaImp samosaImp;

    private SamosaImp(){
    }

//    It is used for multi thread environment
//    bcz at a time two threads can do new object
    public static SamosaImp getSamosaImp(){
        if (samosaImp == null){
            synchronized (SamosaImp.class){
                if (samosaImp == null){
                    samosaImp = new SamosaImp();
                }
            }
        }
        return samosaImp;
    }
}
