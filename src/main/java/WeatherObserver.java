package main.java;
import java.util.Observable;
import java.util.Observer;

/**
 * 天气观察者
 */
public class WeatherObserver implements Observer {
    private static final String title = "天气报告";
    private String name;

    @Override
    public void update(Observable o, Object arg) {
        try {
            Mail mail = new Mail();
            mail.sendMail(title, o.toString());

            System.out.println("发送成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
