package expedition.route;


public record Stage(Place target, int minutes, int difficulty, int distanceToPlane) {
    public Stage {
        if (target==null||minutes<=0||difficulty<=0||distanceToPlane<0) {
            throw new IllegalArgumentException("Неверные параметры участка");
        }
    }
}
