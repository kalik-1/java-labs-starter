package edu.course.lab06;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Repository<ID, T extends Identifiable<ID>> {
    final LinkedHashMap<ID, T> repo = new LinkedHashMap<ID, T>();

    public T getById(ID key) {
        return repo.get(key);
    }  
    
    public ArrayList<T> getAll() {
        return new ArrayList<T>(repo.values());
    }

    public void save(T value) {
        repo.put(value.getId(), value);
    }

    public void delete(ID key) {
        repo.remove(key);
    }
}
