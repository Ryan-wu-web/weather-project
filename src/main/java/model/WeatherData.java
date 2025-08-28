package main.java.model;

import java.time.LocalDate;
import java.util.Observable;

public class WeatherData extends Observable {
    // 城市
    private String cityName;
    // 时间
    private String time;
    // 温度
    private String temp;

    // 城市固定了就不变了
    public WeatherData(String cityName) {
        this.cityName = cityName;
    }

    // 打印天气信息
    public String toString() {
        String mailContent = cityName + "，" + LocalDate.now().toString() + " " + time + "，气温：" + temp + "摄氏度。";
        Double tempNum = Double.valueOf(temp);
        if (tempNum <= 20) {
            mailContent += "请注意保暖。";
        } else if (tempNum >= 35) {
            mailContent += "请注意防暑。";
        } else {
            mailContent += "请注意天气变化。";
        }

        return mailContent;
    }

    /**
     * 一个城市的气温在某个时刻发生了变化
     */
    public void changeTemp(String time, String temp) {
        if(time == null || temp == null) {
            // 输入数据为空是有问题的，不处理
            return;
        }

        // 与原数据不同，说明发生了变化
        if(!time.equals(this.time) || !temp.equals(this.temp)) {
            // 标记变化
            super.setChanged();
            this.time = time;
            this.temp = temp;
            // 发出通知
            super.notifyObservers(null);
        }
    }

    public String getCityName() {
        return cityName;
    }

    public String getTime() {
        return time;
    }

    public String getTemp() {
        return temp;
    }
}
