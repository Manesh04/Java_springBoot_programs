package clover_infotech;

import java.util.HashMap;
import java.util.Map;

public class Test {

    public static void main(String[] args) {

        StringBuffer stringBuffer =  new StringBuffer("This is India");
        System.out.println(stringBuffer.append(" and i love it"));


        HashMap<Integer, String> map = new HashMap<>();
        map.put(1,"india");
        map.put(2,"china");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey()+" "+entry.getValue());
        }

    }
}
