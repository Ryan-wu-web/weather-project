package main.java.model;
import java.util.List;

/**
 * 天气模型
 */
public class Weather {

    // 天气详情
    private List<WeatherInfo> results;

    public List<WeatherInfo> getResults() {
        return results;
    }

    public void setResults(List<WeatherInfo> results) {
        this.results = results;
    }
}
