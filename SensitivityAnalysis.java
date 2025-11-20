package app;

/**
 * SensitivityAnalysis class for analyzing the impact of parameter changes
 * on t-shirt production optimization and profitability.
 */
public class SensitivityAnalysis {
    private EconomyModel model;
    private final double DEFAULT_SENSITIVITY = 0.10; // 10% default sensitivity

    /**
     * Constructor for SensitivityAnalysis
     * @param model The economy model to analyze
     */
    public SensitivityAnalysis(EconomyModel model) {
        this.model = model;
    }

    /**
     * Analyze the impact of price changes on production and profit
     * @param percentageChange The percentage change to analyze (e.g., 0.1 for 10%)
     * @return Analysis results as a formatted string
     */
    public String analyzePriceImpact(double percentageChange) {
        StringBuilder result = new StringBuilder();
        double originalK = model.getBasePrice();
        
        // Analyze increased price
        double increasedK = originalK * (1 + percentageChange);
        EconomyModel increasedModel = new EconomyModel(
            increasedK,
            model.getDemandCoefficient(),
            model.getFixedCost(),
            model.getVariableCost()
        );
        int increasedOptimal = increasedModel.findOptimalProduction();
        double increasedProfit = increasedModel.calculateProfit(increasedOptimal);
        
        // Analyze decreased price
        double decreasedK = originalK * (1 - percentageChange);
        EconomyModel decreasedModel = new EconomyModel(
            decreasedK,
            model.getDemandCoefficient(),
            model.getFixedCost(),
            model.getVariableCost()
        );
        int decreasedOptimal = decreasedModel.findOptimalProduction();
        double decreasedProfit = decreasedModel.calculateProfit(decreasedOptimal);
        
        // Format results
        result.append(String.format("Price Sensitivity Analysis (±%.0f%%)\n", percentageChange * 100));
        result.append("\nPrice Increase:\n");
        result.append(String.format("New Base Price: £%.2f\n", increasedK));
        result.append(String.format("Optimal Production: %d shirts\n", increasedOptimal));
        result.append(String.format("Expected Profit: £%.2f\n", increasedProfit));
        
        result.append("\nPrice Decrease:\n");
        result.append(String.format("New Base Price: £%.2f\n", decreasedK));
        result.append(String.format("Optimal Production: %d shirts\n", decreasedOptimal));
        result.append(String.format("Expected Profit: £%.2f\n", decreasedProfit));
        
        return result.toString();
    }

    /**
     * Analyze the impact of cost changes on production and profit
     * @param percentageChange The percentage change to analyze (e.g., 0.1 for 10%)
     * @return Analysis results as a formatted string
     */
    public String analyzeCostImpact(double percentageChange) {
        StringBuilder result = new StringBuilder();
        double originalVariableCost = model.getVariableCost();
        
        // Analyze increased cost
        double increasedCost = originalVariableCost * (1 + percentageChange);
        EconomyModel increasedModel = new EconomyModel(
            model.getBasePrice(),
            model.getDemandCoefficient(),
            model.getFixedCost(),
            increasedCost
        );
        int increasedOptimal = increasedModel.findOptimalProduction();
        double increasedProfit = increasedModel.calculateProfit(increasedOptimal);
        
        // Analyze decreased cost
        double decreasedCost = originalVariableCost * (1 - percentageChange);
        EconomyModel decreasedModel = new EconomyModel(
            model.getBasePrice(),
            model.getDemandCoefficient(),
            model.getFixedCost(),
            decreasedCost
        );
        int decreasedOptimal = decreasedModel.findOptimalProduction();
        double decreasedProfit = decreasedModel.calculateProfit(decreasedOptimal);
        
        // Format results
        result.append(String.format("Cost Sensitivity Analysis (±%.0f%%)\n", percentageChange * 100));
        result.append("\nCost Increase:\n");
        result.append(String.format("New Variable Cost: £%.2f per shirt\n", increasedCost));
        result.append(String.format("Optimal Production: %d shirts\n", increasedOptimal));
        result.append(String.format("Expected Profit: £%.2f\n", increasedProfit));
        
        result.append("\nCost Decrease:\n");
        result.append(String.format("New Variable Cost: £%.2f per shirt\n", decreasedCost));
        result.append(String.format("Optimal Production: %d shirts\n", decreasedOptimal));
        result.append(String.format("Expected Profit: £%.2f\n", decreasedProfit));
        
        return result.toString();
    }

    /**
     * Analyze the impact of demand changes on production and profit
     * @param percentageChange The percentage change to analyze (e.g., 0.1 for 10%)
     * @return Analysis results as a formatted string
     */
    public String analyzeDemandImpact(double percentageChange) {
        StringBuilder result = new StringBuilder();
        double originalM = model.getDemandCoefficient();
        
        // Analyze increased demand (decreased coefficient)
        double increasedDemandM = originalM * (1 - percentageChange);
        EconomyModel increasedModel = new EconomyModel(
            model.getBasePrice(),
            increasedDemandM,
            model.getFixedCost(),
            model.getVariableCost()
        );
        int increasedOptimal = increasedModel.findOptimalProduction();
        double increasedProfit = increasedModel.calculateProfit(increasedOptimal);
        
        // Analyze decreased demand (increased coefficient)
        double decreasedDemandM = originalM * (1 + percentageChange);
        EconomyModel decreasedModel = new EconomyModel(
            model.getBasePrice(),
            decreasedDemandM,
            model.getFixedCost(),
            model.getVariableCost()
        );
        int decreasedOptimal = decreasedModel.findOptimalProduction();
        double decreasedProfit = decreasedModel.calculateProfit(decreasedOptimal);
        
        // Format results
        result.append(String.format("Demand Sensitivity Analysis (±%.0f%%)\n", percentageChange * 100));
        result.append("\nDemand Increase:\n");
        result.append(String.format("New Demand Coefficient: %.4f\n", increasedDemandM));
        result.append(String.format("Optimal Production: %d shirts\n", increasedOptimal));
        result.append(String.format("Expected Profit: £%.2f\n", increasedProfit));
        
        result.append("\nDemand Decrease:\n");
        result.append(String.format("New Demand Coefficient: %.4f\n", decreasedDemandM));
        result.append(String.format("Optimal Production: %d shirts\n", decreasedOptimal));
        result.append(String.format("Expected Profit: £%.2f\n", decreasedProfit));
        
        return result.toString();
    }

    /**
     * Perform comprehensive sensitivity analysis on all parameters
     * @param percentageChange The percentage change to analyze (e.g., 0.1 for 10%)
     * @return Complete analysis results as a formatted string
     */
    public String performComprehensiveAnalysis(double percentageChange) {
        StringBuilder result = new StringBuilder();
        result.append("=== Comprehensive Sensitivity Analysis ===\n\n");
        
        result.append(analyzePriceImpact(percentageChange));
        result.append("\n----------------------------------------\n\n");
        result.append(analyzeCostImpact(percentageChange));
        result.append("\n----------------------------------------\n\n");
        result.append(analyzeDemandImpact(percentageChange));
        
        return result.toString();
    }

    /**
     * Get the current model's parameters
     * @return String containing current parameter values
     */
    public String getCurrentParameters() {
        return String.format(
            "Current Parameters:\n" +
            "Base Price: £%.2f\n" +
            "Demand Coefficient: %.4f\n" +
            "Fixed Cost: £%.2f\n" +
            "Variable Cost: £%.2f per shirt",
            model.getBasePrice(),
            model.getDemandCoefficient(),
            model.getFixedCost(),
            model.getVariableCost()
        );
    }
}
