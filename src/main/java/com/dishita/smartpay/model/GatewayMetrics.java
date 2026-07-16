package com.dishita.smartpay.model;

public class GatewayMetrics {

    private final String gatewayName;

    private int totalRequests;

    private int successfulRequests;

    private int failedRequests;

    private long totalLatency;

    private boolean healthy = true;

    public GatewayMetrics(String gatewayName) {
        this.gatewayName = gatewayName;
    }

    public void recordSuccess(long latency) {
        totalRequests++;
        successfulRequests++;
        totalLatency += latency;
    }

    public void recordFailure(long latency) {
        totalRequests++;
        failedRequests++;
        totalLatency += latency;
    }

    public String getGatewayName() {
        return gatewayName;
    }

    public int getTotalRequests() {
        return totalRequests;
    }

    public int getSuccessfulRequests() {
        return successfulRequests;
    }

    public int getFailedRequests() {
        return failedRequests;
    }

    public double getSuccessRate() {

        if(totalRequests==0)
            return 100;

        return (successfulRequests*100.0)/totalRequests;
    }

    public double getAverageLatency() {

        if(totalRequests==0)
            return 0;

        return (double) totalLatency/totalRequests;
    }

    public boolean isHealthy() {
        return healthy;
    }

    public void setHealthy(boolean healthy) {
        this.healthy = healthy;
    }
}