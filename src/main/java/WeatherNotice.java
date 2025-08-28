package main.java;

import com.alibaba.fastjson.JSON;
import main.java.model.Weather;
import main.java.model.WeatherData;

public class WeatherNotice {

    public static void main(String[] args) {
        WeatherPicker wp = new WeatherPicker();
        String content = wp.pick();
        Weather weather = JSON.parseObject(content, Weather.class);
        String cityName = weather.getResults().get(0).getLocation().getName();
        String low = weather.getResults().get(0).getDaily().get(0).getLow();
        String high = weather.getResults().get(0).getDaily().get(0).getHigh();
        String temp = low + "-" + high;
        String time = weather.getResults().get(0).getDaily().get(0).getDate();

        // 在天气变化后发邮件的观察者
        WeatherObserver w1 = new WeatherObserver();
        w1.setName("天气邮件观察者");

        // 城市天气数据
        WeatherData weatherData = new WeatherData("六盘水");
        // 添加观察者
        weatherData.addObserver(w1);

        // 气温变化
        weatherData.changeTemp(time, temp);
    }
}