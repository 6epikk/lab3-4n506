package equipment;

import java.util.Objects;

public abstract class Equipment implements Wearable {
    private final String name;
    private boolean worn;

    protected Equipment(String name) {
        this.name=name;
    }

    @Override
    public void putOn() {
        worn=true;
    }

    @Override
    public void takeOff() {
        worn=false;
    }

    public boolean isWorn() {
        return worn;
    }

    @Override
    public abstract int extraCost(int temperature);

    @Override
    public boolean equals(Object obj) {
        if (obj==null||getClass()!=obj.getClass()) return false;
        Equipment other=(Equipment) obj;
        return name.equals(other.name)&&worn==other.worn;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, worn);
    }

    @Override
    public String toString() {
        return name+" (на персонаже: "+worn+")";
    }
}
