package expedition.route;

public enum Place {
    TOWER, SLOPE, MAZE, TERRACE, HALFWAY, AIRFIELD;


    public boolean canReach(Place target) {
        return switch (this) {
            case TOWER->target==SLOPE;
            case SLOPE->target==MAZE;
            case MAZE->target==TERRACE;
            case TERRACE->target==HALFWAY;
            case HALFWAY->target==AIRFIELD;
            case AIRFIELD->false;
        };
    }
}
