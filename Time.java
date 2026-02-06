package Forme;

public class Time {

    private int hour;
    private int minute;
    private int second;

    public Time(int h, int m, int s) {
        hour = h;
        minute = m;
        second = s;
    }

    public String toUniversal() {
        return two(hour) + ":" + two(minute) + ":" + two(second);
    }

    public String toStandard() {
        int h = hour;
        String period = "AM";

        if (h >= 12) period = "PM";
        if (h > 12) h = h - 12;
        if (h == 0) h = 12;

        return two(h) + ":" + two(minute) + ":" + two(second) + " " + period;
    }

    public void add(Time t) {
        second = second + t.second;
        minute = minute + t.minute;
        hour = hour + t.hour;

        if (second >= 60) {
            second = second - 60;
            minute++;
        }

        if (minute >= 60) {
            minute = minute - 60;
            hour++;
        }

        if (hour >= 24) {
            hour = hour - 24;
        }
    }

    private String two(int n) {
        if (n < 10) return "0" + n;
        return "" + n;
    }

    public static void main(String[] args) {
        Time t1 = new Time(15, 5, 6);
        System.out.println(t1.toUniversal()); 
        System.out.println(t1.toStandard());  

        Time t2 = new Time(4, 24, 33);
        t1.add(t2);

        System.out.println(t1.toUniversal()); 
    }
}
