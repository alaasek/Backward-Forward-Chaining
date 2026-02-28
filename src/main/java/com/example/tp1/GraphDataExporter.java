package com.example.tp1;

import java.util.*;

public class GraphDataExporter {

    public static Map<String,Object> exportForward(rule[] rules,
                                                   ArrayList<String> initialFacts,
                                                   String goal) {

        List<Map<String,Object>> links = new ArrayList<>();
        List<Map<String,Object>> nodes = new ArrayList<>();

        Set<String> knownFacts = new HashSet<>(initialFacts);

        // Node initial facts
        nodes.add(Map.of("id", "Facts", "label", "Facts: " + knownFacts));

        String previousNode = "Facts";

        for (rule r : rules) {

            if (knownFacts.containsAll(r.p)) {

                String ruleId = "R" + r.name;

                nodes.add(Map.of(
                        "id", ruleId,
                        "label", ruleId + " " + r.p + " -> " + r.c
                ));

                links.add(Map.of(
                        "source", previousNode,
                        "target", ruleId
                ));

                for (String c : r.c) {
                    knownFacts.add(c);
                }

                previousNode = ruleId;
            }
        }

        nodes.add(Map.of("id", "Goal", "label", "Goal: " + goal));

        links.add(Map.of(
                "source", previousNode,
                "target", "Goal"
        ));

        Map<String,Object> result = new HashMap<>();
        result.put("nodes", nodes);
        result.put("links", links);

        return result;
    }
}