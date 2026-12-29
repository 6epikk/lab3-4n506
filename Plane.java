package world;

import java.util.Objects;

public final class Plane {
    private boolean visible;
    private final VisibilityProvider view;

    public Plane(VisibilityProvider view) {
        this.view=Objects.requireNonNull(view);
    }

    public boolean updateVisibility(int distance) {
        if (distance<0) {
            throw new IllegalArgumentException("Отрицательное расстояние");
        }
        visible=distance<=view.visibility();
        return visible;
    }

    public boolean isVisible() {
        return visible;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Plane other&&visible==other.visible
                &&view.equals(other.view);
    }

    @Override
    public int hashCode() {
        return Objects.hash(view, visible);
    }

    @Override
    public String toString() {
        return visible?"Самолёт виден":"Самолёт не виден";
    }
}
