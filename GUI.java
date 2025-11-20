package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * GUI class for T-Shirt Production Optimizer
 * Provides a graphical interface for calculating optimal production,
 * break-even analysis, and sensitivity analysis.
 */
public class GUI extends JFrame {
    // Input fields
    private JTextField kField, mField, fixedField, variableField;
    private JTextField sensitivityField;
    
    // Output labels
    private JLabel resultLabel;
    private JLabel sensitivityResultLabel;
    
    // Sensitivity checkboxes
    private JCheckBox priceCheckBox;
    private JCheckBox costCheckBox;
    private JCheckBox demandCheckBox;
    
    private EconomyModel model;
    private SensitivityAnalysis sensitivityAnalysis;

    public GUI() {
        setTitle("T-Shirt Production Optimizer");
        setupGUI();
    }

    private void setupGUI() {
        // Main vertical panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add all sections
        mainPanel.add(createInputPanel());
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createResultsPanel());
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(createSensitivityPanel());

        // Make the main panel scrollable
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        setContentPane(scrollPane);

        // Set frame properties
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(600, 700));
        pack();
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(500, 600));
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Input Parameters"));
        
        // Starting Price
        panel.add(new JLabel("Starting Price (£):"));
        kField = new JTextField("100");
        panel.add(kField);
        
        // Price Drop
        panel.add(new JLabel("Price Drop per Unit:"));
        mField = new JTextField("0.5");
        panel.add(mField);
        
        // Fixed Cost
        panel.add(new JLabel("Fixed Cost (£):"));
        fixedField = new JTextField("2500");
        panel.add(fixedField);
        
        // Variable Cost
        panel.add(new JLabel("Variable Cost per Unit (£):"));
        variableField = new JTextField("15");
        panel.add(variableField);
        
        return panel;
    }

    private JPanel createResultsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Results"));
        
        // Results display
        resultLabel = new JLabel();
        resultLabel.setVerticalAlignment(SwingConstants.TOP);
        JScrollPane resultScroll = new JScrollPane(resultLabel);
        resultScroll.setPreferredSize(new Dimension(500, 120));
        panel.add(resultScroll);
        
        // Calculate button
        JButton calculateBtn = new JButton("Calculate");
        calculateBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        calculateBtn.addActionListener(e -> calculateResults());
        panel.add(Box.createVerticalStrut(5));
        panel.add(calculateBtn);
        
        return panel;
    }

    private JPanel createSensitivityPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Sensitivity Analysis"));
        
        // Checkbox panel
        JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        priceCheckBox = new JCheckBox("Price");
        costCheckBox = new JCheckBox("Cost");
        demandCheckBox = new JCheckBox("Demand");
        
        checkboxPanel.add(priceCheckBox);
        checkboxPanel.add(costCheckBox);
        checkboxPanel.add(demandCheckBox);
        
        // Sensitivity value input
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("Sensitivity Value (%):"));
        sensitivityField = new JTextField(5);
        sensitivityField.setText("10");
        inputPanel.add(sensitivityField);
        
        // Analyze button
        JButton analyzeBtn = new JButton("Analyze Sensitivity");
        analyzeBtn.addActionListener(e -> performSensitivityAnalysis());
        inputPanel.add(analyzeBtn);
        
        // Results display
        sensitivityResultLabel = new JLabel();
        sensitivityResultLabel.setVerticalAlignment(SwingConstants.TOP);
        JScrollPane sensResultScroll = new JScrollPane(sensitivityResultLabel);
        sensResultScroll.setPreferredSize(new Dimension(500, 220));
        
        // Add to main sensitivity panel
        panel.add(checkboxPanel);
        panel.add(inputPanel);
        panel.add(sensResultScroll);
        
        return panel;
    }

    private void calculateResults() {
        try {
            double k = Double.parseDouble(kField.getText());
            double m = Double.parseDouble(mField.getText());
            double fixed = Double.parseDouble(fixedField.getText());
            double variable = Double.parseDouble(variableField.getText());

            model = new EconomyModel(k, m, fixed, variable);
            sensitivityAnalysis = new SensitivityAnalysis(model);
            
            int optimal = model.findOptimalProduction();
            double profit = model.calculateProfit(optimal);
            double[] breakEven = model.findBreakEvenPoints();

            StringBuilder result = new StringBuilder("<html>");
            result.append("<h3>Production Analysis</h3>");
            result.append("Optimal Production: ").append(optimal).append(" shirts<br>");
            result.append("Maximum Profit: £").append(String.format("%.2f", profit)).append("<br><br>");
            
            result.append("<h3>Break-even Analysis</h3>");
            if (breakEven.length == 0) {
                result.append("No break-even point exists<br>");
            } else if (breakEven.length == 1) {
                result.append("Single break-even point: ").append(String.format("%.0f", breakEven[0])).append(" shirts<br>");
            } else {
                result.append("Break-even points: ").append(String.format("%.0f", breakEven[0]))
                      .append(" and ").append(String.format("%.0f", breakEven[1])).append(" shirts<br>");
            }
            
            // Add price and cost information
            result.append("<br><h3>Current Parameters</h3>");
            result.append("Price at optimal production: £").append(String.format("%.2f", model.calculatePrice(optimal))).append("<br>");
            result.append("Total cost at optimal production: £").append(String.format("%.2f", model.calculateCost(optimal))).append("<br>");
            result.append("</html>");
            
            resultLabel.setText(result.toString());
            
            // Clear previous sensitivity analysis results
            sensitivityResultLabel.setText("");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void performSensitivityAnalysis() {
        if (model == null || sensitivityAnalysis == null) {
            JOptionPane.showMessageDialog(this, "Please calculate results first", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double sensitivityPercent = Double.parseDouble(sensitivityField.getText()) / 100.0;
            StringBuilder result = new StringBuilder("<html>");
            
            if (priceCheckBox.isSelected()) {
                result.append("<h4>Price Sensitivity</h4>");
                result.append(sensitivityAnalysis.analyzePriceImpact(sensitivityPercent).replace("\n", "<br>"));
            }
            
            if (costCheckBox.isSelected()) {
                result.append("<h4>Cost Sensitivity</h4>");
                result.append(sensitivityAnalysis.analyzeCostImpact(sensitivityPercent).replace("\n", "<br>"));
            }
            
            if (demandCheckBox.isSelected()) {
                result.append("<h4>Demand Sensitivity</h4>");
                result.append(sensitivityAnalysis.analyzeDemandImpact(sensitivityPercent).replace("\n", "<br>"));
            }
            
            if (!priceCheckBox.isSelected() && !costCheckBox.isSelected() && !demandCheckBox.isSelected()) {
                result.append("Please select at least one sensitivity factor to analyze.");
            }
            
            result.append("</html>");
            sensitivityResultLabel.setText(result.toString());
            
            // Force the panel to update
            sensitivityResultLabel.revalidate();
            sensitivityResultLabel.repaint();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid sensitivity percentage", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GUI().setVisible(true);
        });
    }
}
