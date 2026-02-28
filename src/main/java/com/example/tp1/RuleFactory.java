package com.example.tp1;

import java.util.ArrayList;
import java.util.Arrays;

public class RuleFactory {

    public static rule[] getRules() {

        rule[] bdr = new rule[9];

        bdr[0] = new rule(0,
                new ArrayList<>(Arrays.asList("A", "B")),
                new ArrayList<>(Arrays.asList("F")));

        bdr[1] = new rule(1,
                new ArrayList<>(Arrays.asList("F", "H")),
                new ArrayList<>(Arrays.asList("I")));

        bdr[2] = new rule(2,
                new ArrayList<>(Arrays.asList("D", "H", "G")),
                new ArrayList<>(Arrays.asList("A")));

        bdr[3] = new rule(3,
                new ArrayList<>(Arrays.asList("O", "G")),
                new ArrayList<>(Arrays.asList("H")));

        bdr[4] = new rule(4,
                new ArrayList<>(Arrays.asList("E", "H")),
                new ArrayList<>(Arrays.asList("B")));

        bdr[5] = new rule(5,
                new ArrayList<>(Arrays.asList("G", "A")),
                new ArrayList<>(Arrays.asList("B")));

        bdr[6] = new rule(6,
                new ArrayList<>(Arrays.asList("G", "H")),
                new ArrayList<>(Arrays.asList("P")));

        bdr[7] = new rule(7,
                new ArrayList<>(Arrays.asList("G", "H")),
                new ArrayList<>(Arrays.asList("O")));

        bdr[8] = new rule(8,
                new ArrayList<>(Arrays.asList("D", "O", "G")),
                new ArrayList<>(Arrays.asList("J")));

        return bdr;
    }
}