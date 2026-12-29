package characters;

import exceptions.ExhaustedException;
import expedition.route.Place;

public interface    Movable {
    void moveTo(Place target, int cost) throws ExhaustedException;
}
