package POO.EjercicioBodega;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Bodega<E> {

    private List<E> genericContainer = new ArrayList<>();

    public void addElement(E element){
        genericContainer.add(element);
    }

    public List<E> getElements(){
        return genericContainer;
    }

    public boolean removeElement(E element){
        return genericContainer.remove(element);
    }

    // Método útil y genérico: elimina según un predicado
    public boolean removeIf(Predicate<E> predicate){
        return genericContainer.removeIf(predicate);
    }


}
