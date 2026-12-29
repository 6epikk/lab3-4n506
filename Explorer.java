package characters;

import equipment.Backpack;
import equipment.Jacket;
import equipment.Wearable;
import exceptions.ExhaustedException;
import expedition.route.Place;

import java.util.Objects;

public final class Explorer implements Movable, Restable {
    private final String name;
    private int energy;
    private Place place=Place.TOWER;
    private final Wearable[] gear;
    private boolean lookingBack;

    // Конкретные вещи нужны для подготовки, массив — для общего расчёта.
    private final Jacket jacket=new Jacket();
    private final Backpack backpack;

    public Explorer(String name, int energy, int weightKg) {
        this.name=Objects.requireNonNull(name);
        if (energy<0||energy>100) {
            throw new IllegalArgumentException("Энергия должна быть от 0 до 100");
        }
        this.energy=energy;
        backpack=new Backpack(weightKg);
        gear=new Wearable[] {jacket, backpack};
        for (Wearable item:gear) {
            item.putOn();
        }
    }

    public void prepare(int temperature) {
        backpack.takeOff();
        if (temperature<0) {
            jacket.buttonUp();
        }
        backpack.putOn();
    }

    public int extraCost(int temperature) {
        int total=0;
        for (Wearable item:gear) {
            total+=item.extraCost(temperature);
        }
        return total;
    }

    public void checkEnergy(int cost) throws ExhaustedException {
        if (energy<cost) {
            throw new ExhaustedException(name, energy, cost);
        }
    }

    @Override
    public void moveTo(Place target, int cost) throws ExhaustedException {
        if (!place.canReach(target)) {
            throw new IllegalArgumentException("Недоступный переход из "+place);
        }
        if (cost<=0) {
            throw new IllegalArgumentException("Расход должен быть положительным");
        }
        checkEnergy(cost);
        energy-=cost;
        place=target;
        lookingBack=false;
    }

    @Override
    public void rest(int points) {
        if (points<=0) {
            throw new IllegalArgumentException("Отдых должен восстанавливать силы");
        }
        energy+=Math.min(points, 100-energy);
    }

    public void lookBack() {
        lookingBack=true;
    }

    public boolean isLookingBack() {
        return lookingBack;
    }

    public Place getPlace() {
        return place;
    }

    public int getEnergy() {
        return energy;
    }

    // В этой группе имена уникальны. Усталость не меняет личность.
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Explorer other&&name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name+" ("+energy+" ед. энергии)";
    }
}
