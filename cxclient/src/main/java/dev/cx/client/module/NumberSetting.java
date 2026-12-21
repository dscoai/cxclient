package dev.cx.client.module;

/** A numeric setting. If min=0, max=1, step=1 it behaves as an on/off toggle. */
public class NumberSetting {
    public final String name;
    public final double min, max, step;
    private double value;

    public NumberSetting(String name, double value, double min, double max, double step) {
        this.name = name;
        this.value = value;
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public double get() { return value; }
    public boolean on() { return value >= 0.5; }
    public boolean isToggle() { return min == 0 && max == 1 && step == 1; }

    public void set(double v) {
        value = Math.max(min, Math.min(max, v));
    }

    public void bump(int dir) {
        set(Math.round((value + dir * step) / step) * step);
    }

    public String display() {
        if (isToggle()) return on() ? "ON" : "OFF";
        return String.format("%.2f", value);
    }
}
