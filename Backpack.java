package equipment;

import java.util.Objects;

public final class Backpack extends Equipment {
    private final int weightKg;

    public Backpack(int weightKg) {
        super("Рюкзак");
        if (weightKg<0) {
            throw new IllegalArgumentException("Масса не может быть отрицательной");
        }
        this.weightKg=weightKg;
    }

    @Override
    public int extraCost(int temperature) {

        return isWorn()?weightKg/4:0;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj)&&weightKg==((Backpack) obj).weightKg;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weightKg);
    }

    @Override
    public String toString() {
        return super.toString()+", "+weightKg+" кг";
    }
}
