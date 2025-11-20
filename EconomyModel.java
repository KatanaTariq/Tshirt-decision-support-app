package app;

/**
 * EconomyModel class for t-shirt production optimization and analysis
 * This class handles all calculations related to production optimization,
 * break-even analysis, and sensitivity analysis for a t-shirt production business.
 */
public class EconomyModel {
    private double k; // starting price (base price per t-shirt)
    private double m; // price drop per shirt (demand coefficient)
    private double fixedCost;
    private double variableCost;

    /**
     * Constructor for EconomyModel
     * @param k Base price per t-shirt
     * @param m Price drop per shirt (demand coefficient)
     * @param fixedCost Fixed costs of production
     * @param variableCost Variable cost per t-shirt
     */
    public EconomyModel(double k, double m, double fixedCost, double variableCost) {
        this.k = k;
        this.m = m;
        this.fixedCost = fixedCost;
        this.variableCost = variableCost;
    }

    /**
     * Calculate the price per t-shirt at a given production quantity
     * @param x Production quantity
     * @return Price per t-shirt
     */
    public double calculatePrice(int x) {
        return k - m * x;
    }

    /**
     * Calculate total revenue at a given production quantity
     * @param x Production quantity
     * @return Total revenue
     */
    public double calculateRevenue(int x) {
        return calculatePrice(x) * x;
    }

    /**
     * Calculate total cost at a given production quantity
     * @param x Production quantity
     * @return Total cost
     */
    public double calculateCost(int x) {
        return fixedCost + variableCost * x;
    }

    /**
     * Calculate profit at a given production quantity
     * @param x Production quantity
     * @return Profit
     */
    public double calculateProfit(int x) {
        return calculateRevenue(x) - calculateCost(x);
    }

    /**
     * Find the optimal production quantity that maximizes profit
     * @return Optimal production quantity
     */
    public int findOptimalProduction() {
        return Math.max(0, (int) Math.round((k - variableCost) / (2 * m)));
    }

    /**
     * Find break-even points where profit equals zero
     * @return Array of break-even quantities
     */
    public double[] findBreakEvenPoints() {
        double a = -m;
        double b = k - variableCost;
        double c = -fixedCost;
        double discriminant = b * b - 4 * a * c;

        if (discriminant < 0) {
            return new double[0];
        } else if (discriminant == 0) {
            double x = -b / (2 * a);
            return new double[]{x};
        } else {
            double sqrtD = Math.sqrt(discriminant);
            double x1 = (-b + sqrtD) / (2 * a);
            double x2 = (-b - sqrtD) / (2 * a);
            return new double[]{Math.min(x1, x2), Math.max(x1, x2)};
        }
    }

    /**
     * Analyze price sensitivity by calculating profit changes with price variations
     * @param percentage Percentage change to analyze (e.g., 0.1 for 10%)
     * @return Array containing [profit with increased price, profit with decreased price]
     */
    public double[] analyzePriceSensitivity(double percentage) {
        double originalK = k;
        double[] results = new double[2];
        
        // Analyze increased price
        k = originalK * (1 + percentage);
        results[0] = calculateProfit(findOptimalProduction());
        
        // Analyze decreased price
        k = originalK * (1 - percentage);
        results[1] = calculateProfit(findOptimalProduction());
        
        // Reset price
        k = originalK;
        return results;
    }

    /**
     * Analyze cost sensitivity by calculating profit changes with variable cost variations
     * @param percentage Percentage change to analyze (e.g., 0.1 for 10%)
     * @return Array containing [profit with increased cost, profit with decreased cost]
     */
    public double[] analyzeCostSensitivity(double percentage) {
        double originalVariableCost = variableCost;
        double[] results = new double[2];
        
        // Analyze increased cost
        variableCost = originalVariableCost * (1 + percentage);
        results[0] = calculateProfit(findOptimalProduction());
        
        // Analyze decreased cost
        variableCost = originalVariableCost * (1 - percentage);
        results[1] = calculateProfit(findOptimalProduction());
        
        // Reset cost
        variableCost = originalVariableCost;
        return results;
    }

    /**
     * Analyze demand sensitivity by calculating profit changes with demand coefficient variations
     * @param percentage Percentage change to analyze (e.g., 0.1 for 10%)
     * @return Array containing [profit with increased demand, profit with decreased demand]
     */
    public double[] analyzeDemandSensitivity(double percentage) {
        double originalM = m;
        double[] results = new double[2];
        
        // Analyze increased demand (decreased coefficient)
        m = originalM * (1 - percentage);
        results[0] = calculateProfit(findOptimalProduction());
        
        // Analyze decreased demand (increased coefficient)
        m = originalM * (1 + percentage);
        results[1] = calculateProfit(findOptimalProduction());
        
        // Reset demand coefficient
        m = originalM;
        return results;
    }

    /**
     * Get the current base price
     * @return Base price per t-shirt
     */
    public double getBasePrice() {
        return k;
    }

    /**
     * Get the current demand coefficient
     * @return Price drop per shirt
     */
    public double getDemandCoefficient() {
        return m;
    }

    /**
     * Get the current fixed cost
     * @return Fixed cost
     */
    public double getFixedCost() {
        return fixedCost;
    }

    /**
     * Get the current variable cost
     * @return Variable cost per t-shirt
     */
    public double getVariableCost() {
        return variableCost;
    }
}