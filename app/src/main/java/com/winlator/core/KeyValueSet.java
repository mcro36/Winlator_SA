package com.winlator.core;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

public class KeyValueSet implements Iterable<String[]> {
    private final ArrayList<String[]> entries = new ArrayList<>();

    public KeyValueSet(String data) {
        if (data != null && !data.isEmpty()) {
            for (String line : data.split(",")) {
                String[] entry = line.split("=", 2);
                if (entry.length == 2) entries.add(entry);
            }
        }
    }

    @NonNull
    @Override
    public Iterator<String[]> iterator() {
        return entries.iterator();
    }
}
