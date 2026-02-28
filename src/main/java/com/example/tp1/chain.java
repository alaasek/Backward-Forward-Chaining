package com.example.tp1; 

import java.util.ArrayList;
import java.util.Arrays;

public class chain {

    // function reste
    public static ArrayList<String> reste(ArrayList<String> a) {
        ArrayList<String> r = new ArrayList<String>();
        for (int i = 1; i < a.size(); i++) {
            r.add(a.get(i));
        }
        return r;
    }

    // backward chaining function
    public static boolean chain2(rule[] bdr, ArrayList<String> bdp,
                             ArrayList<String> goals, int level) {

    if (goals.isEmpty())
        return true;

    String goal = goals.get(0);

    for (int i = 0; i < level; i++)
        System.out.print("   ");
    System.out.println("Trying to prove: " + goal);

    if (bdp.contains(goal)) {
        for (int i = 0; i < level; i++)
            System.out.print("   ");
        System.out.println(goal + " already known.");
        return chain2(bdr, bdp, reste(goals), level);
    }

    for (rule r : bdr) {

        if (r.c.contains(goal)) {

            for (int i = 0; i < level; i++)
                System.out.print("   ");
            System.out.println("Using rule R" + r.name + " " + r.p + " -> " + r.c);

            if (chain2(bdr, bdp, r.p, level + 1)) {
                bdp.add(goal);
                return chain2(bdr, bdp, reste(goals), level);
            }
        }
    }

    return false;
}


    // ---------------- SMART FORWARD CHAINING ----------------
public static boolean forwardChain(rule[] bdr, ArrayList<String> BDP, String goal) {

    boolean added = true;

    while (added) {
        added = false;

        for (int i = 0; i < bdr.length; i++) {

            rule r = bdr[i];

            if (r.state && BDP.containsAll(r.p)) {

                System.out.println("Applying rule: R" + r.name +
                        "  " + r.p + " -> " + r.c);

                for (String conclusion : r.c) {

                    if (!BDP.contains(conclusion)) {
                        BDP.add(conclusion);
                        added = true;

                        // 🔥 STOP IMMEDIATELY IF GOAL FOUND
                        if (conclusion.equals(goal)) {
                            System.out.println("Goal " + goal + " reached!");
                            return true;
                        }
                    }
                }

                r.state = false;
            }
        }
    }

    return BDP.contains(goal);
}

    public static void main(String[] args) {

        // create rule base
        rule[] bdr = new rule[9];

        ArrayList<String> p = new ArrayList<>(Arrays.asList("A", "B"));
        ArrayList<String> c = new ArrayList<>(Arrays.asList("F"));
        bdr[0] = new rule(0, p, c);

        p = new ArrayList<>(Arrays.asList("F", "H"));
        c = new ArrayList<>(Arrays.asList("I"));
        bdr[1] = new rule(1, p, c);

        p = new ArrayList<>(Arrays.asList("D", "H", "G"));
        c = new ArrayList<>(Arrays.asList("A"));
        bdr[2] = new rule(2, p, c);

        p = new ArrayList<>(Arrays.asList("O", "G"));
        c = new ArrayList<>(Arrays.asList("H"));
        bdr[3] = new rule(3, p, c);

        p = new ArrayList<>(Arrays.asList("E", "H"));
        c = new ArrayList<>(Arrays.asList("B"));
        bdr[4] = new rule(4, p, c);

        p = new ArrayList<>(Arrays.asList("G", "A"));
        c = new ArrayList<>(Arrays.asList("B"));
        bdr[5] = new rule(5, p, c);

        p = new ArrayList<>(Arrays.asList("G", "H"));
        c = new ArrayList<>(Arrays.asList("P"));
        bdr[6] = new rule(6, p, c);

        p = new ArrayList<>(Arrays.asList("G", "H"));
        c = new ArrayList<>(Arrays.asList("O"));
        bdr[7] = new rule(7, p, c);

        p = new ArrayList<>(Arrays.asList("D", "O", "G"));
        c = new ArrayList<>(Arrays.asList("J"));
        bdr[8] = new rule(8, p, c);

        // final goal
        ArrayList<String> fp = new ArrayList<String>(Arrays.asList("I"));

        // Separate fact bases
        ArrayList<String> BDP_forward = new ArrayList<>(Arrays.asList("D","O","G"));
        ArrayList<String> BDP_backward = new ArrayList<>(Arrays.asList("D","O","G"));

        System.out.println("===== FORWARD CHAINING =====");
        boolean testForward = forwardChain(bdr, BDP_forward, "I");
        System.out.println("Forward Result: " + testForward);
        System.out.println("Final BDP: " + BDP_forward);

        // Reset rule states
        for (rule r : bdr)
            r.state = true;

        System.out.println("\n===== BACKWARD CHAINING =====");
        boolean testBackward = chain2(bdr, BDP_backward, fp, 0);
        System.out.println("Backward Result: " + testBackward);
        System.out.println("Final BDP: " + BDP_backward);
    }
}