package ru.itis.inf601.lab1_14.MapArray;

import ru.itis.inf601.lab1_14.EmptyMapException;
import ru.itis.inf601.lab1_14.IMap;
import ru.itis.inf601.lab1_14.KeyNotFoundException;

public class MapArrayImpl implements IMap{

    private int[] keys = new int [10];
    private String[] values = new String [10];
    private int size = 0;

    @Override
    public void put(int key, String value) {
        if (size == 0) {
            keys[0] = key;
            values[0] = value;
            size++;
            return;
        }
        if (size == keys.length) {
            int[] newKeys = new int[size * 2];
            String[] newValues = new String[size * 2];

            for (int i = 0; i < size; i++) {
                newKeys[i] = keys[i];
                newValues[i] = values[i];
            }

            keys = newKeys;
            values = newValues;
        }

        keys[size] = key;
        values[size] = value;
        size++;

        }


    @Override
    public String get(int key) throws EmptyMapException, KeyNotFoundException {
        if (size == 0) {
            throw new EmptyMapException("Мапа пуста");
        }
        for (int i = 0; i < size; i++) {
            if (keys[i] == key) {
                return values[i];
            }
        }
        throw new KeyNotFoundException("Ключ не найден");
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String remove(int key) throws EmptyMapException, KeyNotFoundException {
        int tempI = -1;
        String temp = null;

        if (size == 0) {
            throw new EmptyMapException("Мапа пуста");
        }

        for (int i = 0; i < size; i++) {
            if (keys[i] == key) {
                tempI = i;
            }
        }

        if (tempI == -1) {
            throw new KeyNotFoundException("Ключ не найден");
        }

        temp = values[tempI];

        for (int i = tempI; i < size - 1; i++) {
            keys[i] = keys[i+1];
            values[i] = values[i+1];
        }
        size--;
        return temp;
    }

    @Override
    public int[] keys() {
        return keys;
    }
    @Override
    public String[] values() {
        return values;
    }
}
