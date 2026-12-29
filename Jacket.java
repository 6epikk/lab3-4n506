package equipment;

import java.util.Objects;

public final class Jacket extends Equipment {
    private boolean buttoned;

    public Jacket() {
        super("Куртка");
    }

    public void buttonUp() {
        buttoned=true;
    }

    @Override
    public int extraCost(int temperature) {
        if (temperature>=0) return 0;
        int cold=temperature<=-20?4:2;
        if (isWorn()&&buttoned) return cold/2;
        return cold;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj)&&buttoned==((Jacket) obj).buttoned;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), buttoned);
    }

    @Override
    public String toString() {
        return super.toString()+", застёгнута: "+buttoned;
    }
}
