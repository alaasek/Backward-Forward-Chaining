package com.example.tp1; 
import javax.swing.*;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.view.mxGraph;
import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * GraphicalChainingUI - Interface graphique moderne pour moteur d'inférence
 */
public class GraphicalChainingUI extends JFrame {

    private JTextField goalField;
    private rule[] rules;
    private ArrayList<String> initialFacts = new ArrayList<>(Arrays.asList("D", "O", "G"));
    private mxGraph graph;
    private Object parent;

    public GraphicalChainingUI() {
        setTitle("Graphical Chaining - Modern Inference Engine");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Barre de contrôle ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topPanel.setBackground(Color.decode("#f0f0f0"));

        JLabel goalLabel = new JLabel("Goal:");
        goalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        topPanel.add(goalLabel);

        goalField = new JTextField("P", 5);
        goalField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topPanel.add(goalField);

        JButton forwardBtn = new JButton("Forward Chaining");
        JButton backwardBtn = new JButton("Backward Chaining");
        forwardBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        backwardBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        topPanel.add(forwardBtn);
        topPanel.add(backwardBtn);

        add(topPanel, BorderLayout.NORTH);

        // --- Graphe ---
        graph = new mxGraph();
        parent = graph.getDefaultParent();
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
        graphComponent.setConnectable(false); // pas d'édition par l'utilisateur
        add(graphComponent, BorderLayout.CENTER);

        // Initialise les règles
        initializeRules();

        // Actions des boutons
        forwardBtn.addActionListener(e -> drawForward());
        backwardBtn.addActionListener(e -> drawBackward());
    }

    /** Initialise la base de règles */
    private void initializeRules() {
        rules = new rule[9];
        rules[0] = new rule(0, new ArrayList<>(Arrays.asList("A","B")), new ArrayList<>(Arrays.asList("F")));
        rules[1] = new rule(1, new ArrayList<>(Arrays.asList("F","H")), new ArrayList<>(Arrays.asList("I")));
        rules[2] = new rule(2, new ArrayList<>(Arrays.asList("D","H","G")), new ArrayList<>(Arrays.asList("A")));
        rules[3] = new rule(3, new ArrayList<>(Arrays.asList("O","G")), new ArrayList<>(Arrays.asList("H")));
        rules[4] = new rule(4, new ArrayList<>(Arrays.asList("E","H")), new ArrayList<>(Arrays.asList("B")));
        rules[5] = new rule(5, new ArrayList<>(Arrays.asList("G","A")), new ArrayList<>(Arrays.asList("B")));
        rules[6] = new rule(6, new ArrayList<>(Arrays.asList("G","H")), new ArrayList<>(Arrays.asList("P")));
        rules[7] = new rule(7, new ArrayList<>(Arrays.asList("G","H")), new ArrayList<>(Arrays.asList("O")));
        rules[8] = new rule(8, new ArrayList<>(Arrays.asList("D","O","G")), new ArrayList<>(Arrays.asList("J")));
    }

    /** Forward Chaining avec layout moderne */
    private void drawForward() {
        graph.getModel().beginUpdate();
        try {
            graph.removeCells(graph.getChildVertices(parent));

            ArrayList<String> knownFacts = new ArrayList<>(initialFacts);

            // Faits initiaux
            Object factNode = graph.insertVertex(parent, null, "Facts: " + knownFacts,
                    0, 0, 160, 40,
                    "shape=ellipse;fillColor=#A3D2CA;fontColor=#056676;fontSize=14;strokeColor=#056676;");

            boolean newFactAdded = true;
            ArrayList<Object> previousNodes = new ArrayList<>();
            previousNodes.add(factNode);

            while (newFactAdded) {
                newFactAdded = false;
                for (rule r : rules) {
                    if (r.state && knownFacts.containsAll(r.p)) {
                        Object ruleNode = graph.insertVertex(parent, null,
                                "R" + r.name + "\n" + r.p + " -> " + r.c,
                                0, 0, 160, 60,
                                "shape=rectangle;rounded=true;fillColor=#FFBC42;fontColor=#663F46;strokeColor=#663F46;");

                        for (Object prev : previousNodes) {
                            graph.insertEdge(parent, null, "",
                                    prev, ruleNode,
                                    "strokeColor=#4A90E2;endArrow=classic;strokeWidth=2;");
                        }

                        previousNodes.clear();
                        previousNodes.add(ruleNode);

                        for (String c : r.c) {
                            if (!knownFacts.contains(c)) {
                                knownFacts.add(c);
                                newFactAdded = true;
                            }
                        }
                        r.state = false;
                    }
                }
            }

            // Goal final
            Object goalNode = graph.insertVertex(parent, null,
                    "Goal: " + goalField.getText(),
                    0, 0, 180, 50,
                    "shape=diamond;fillColor=#FF6B6B;fontColor=#fff;fontSize=16;strokeColor=#FF3E41;");

            for (Object prev : previousNodes) {
                graph.insertEdge(parent, null, "", prev, goalNode,
                        "strokeColor=#4A90E2;endArrow=classic;strokeWidth=2;");
            }

            // Layout automatique vertical
            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            layout.setOrientation(javax.swing.SwingConstants.NORTH);
            layout.execute(parent);

        } finally {
            graph.getModel().endUpdate();
            resetRules();
        }
    }

    /** Backward Chaining avec layout moderne */
    private void drawBackward() {
        graph.getModel().beginUpdate();
        try {
            graph.removeCells(graph.getChildVertices(parent));
            ArrayList<String> knownFacts = new ArrayList<>(initialFacts);

            Object goalNode = graph.insertVertex(parent, null,
                    "Goal: " + goalField.getText(),
                    0, 0, 180, 50,
                    "shape=diamond;fillColor=#FF6B6B;fontColor=#fff;fontSize=16;strokeColor=#FF3E41;");

            chain.chain2(rules, knownFacts, new ArrayList<>(Arrays.asList(goalField.getText())), 0);

            int y = 0;
            for (rule r : rules) {
                if (!r.state) {
                    Object ruleNode = graph.insertVertex(parent, null,
                            "R" + r.name + "\n" + r.p + " -> " + r.c,
                            0, 0, 160, 60,
                            "shape=rectangle;rounded=true;fillColor=#FFBC42;fontColor=#663F46;strokeColor=#663F46;");

                    graph.insertEdge(parent, null, "", ruleNode, goalNode,
                            "strokeColor=#4A90E2;endArrow=classic;strokeWidth=2;");
                    y += 80;
                }
            }

            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            layout.setOrientation(javax.swing.SwingConstants.NORTH);
            layout.execute(parent);

        } finally {
            graph.getModel().endUpdate();
            resetRules();
        }
    }

    /** Réinitialise les règles pour réutilisation */
    private void resetRules() {
        for (rule r : rules) r.state = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GraphicalChainingUI().setVisible(true));
    }
}