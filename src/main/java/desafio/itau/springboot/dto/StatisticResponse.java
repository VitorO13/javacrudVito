package desafio.itau.springboot.dto;

import java.util.DoubleSummaryStatistics;

public class StatisticResponse {

    private long count;
    private double sum;
    private double avg;
    private double min;
    private double max;


    public StatisticResponse(DoubleSummaryStatistics stats){
        this.count = stats.getCount();
        this.sum = stats.getSum();
        this.avg = stats.getAverage();
        this.min = stats.getMin();
        this.max = stats.getMax();

    }

    public double getAvg() {
        return avg;
    }

    public double getMax() {
        return max;
    }

    public double getMin() {
        return min;
    }

    public long getCount() {
        return count;
    }

    public double getSum() {
        return sum;
    }
}
