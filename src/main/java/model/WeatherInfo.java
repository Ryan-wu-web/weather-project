package main.java.model;

import java.util.List;

/**
 * 天气详情模型
 */
public class WeatherInfo {

    // 基本信息
    private Location location;

    // 最近几天的天气
    private List<Temperature> daily;

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<Temperature> getDaily() {
        return daily;
    }

    public void setDaily(List<Temperature> daily) {
        this.daily = daily;
    }

}
