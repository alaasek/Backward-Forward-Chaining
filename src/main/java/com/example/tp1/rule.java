package com.example.tp1; 

import java.util.ArrayList;

public class rule {
    boolean state;
    ArrayList<String> p; // premises
    ArrayList<String> c; // conclusions
    int name;

    // Correct constructor name
    public rule(int i, ArrayList<String> a1, ArrayList<String> a2) {
        name = i;
        state = true;
        p = a1;
        c = a2;
    }
}