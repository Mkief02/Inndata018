package POO;

import java.util.ArrayList;
import java.util.List;

public class GenericClass <T>{

    List<T> GenericContainer = new ArrayList<>();

    public void addElement(T element){
        GenericContainer.add(element);
    }

    public List<T> getElements(){
        return GenericContainer;
    }


}
