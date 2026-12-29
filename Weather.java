package world;

import java.util.Objects;
import java.util.Random;

public final class Weather implements VisibilityProvider {
    private final int temperature;
    private boolean fog;
    private boolean wind;

    public Weather(int temperature, boolean fog) {
        this.temperature=temperature;
        this.fog=fog;
    }

    public int getTemperature() {
        return temperature;
    }

    public boolean hasFog() {
        return fog;
    }

    public void change(Random random) {
        fog=random.nextBoolean();
        wind=random.nextBoolean();
    }

    @Override
    public int visibility() {
        return fog?250:500;
    }

    public boolean dustRises() {
        return wind;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Weather other&&temperature==other.temperature
                &&fog==other.fog&&wind==other.wind;
    }

    @Override
    public int hashCode() {
        return Objects.hash(temperature, fog, wind);
    }

    @Override
    public String toString() {
        return temperature+" °C, "+(fog?"туман":"ясно")
                +", видимость "+visibility()+" м";
    }
}
