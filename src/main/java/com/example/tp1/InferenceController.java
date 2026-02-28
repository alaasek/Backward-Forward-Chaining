package com.example.tp1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api")
public class InferenceController {

  @PostMapping("/forward")
public Map<String,Object> forward(@RequestBody Map<String,Object> request) {

    String goal = (String) request.get("goal");
    List<String> facts = (List<String>) request.get("facts");

    System.out.println("API called with goal: " + goal);
    System.out.println("Facts: " + facts);

    ArrayList<String> initialFacts = new ArrayList<>(facts);
    rule[] rules = RuleFactory.getRules();

    Map<String,Object> graph =
        GraphDataExporter.exportForward(rules, initialFacts, goal);

    System.out.println("Graph sent to frontend: " + graph); // 🔥 IMPORTANT

    return graph;
}
}