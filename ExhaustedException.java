package exceptions;

public class ExhaustedException extends Exception {
    private static final long serialVersionUID=1L;
    private final String name;
    private final int available;
    private final int required;

    public ExhaustedException(String name, int available, int required) {
        this.name=name;
        this.available=available;
        this.required=required;
    }

    @Override
    public String getMessage() {
        return name+" выбился из сил. Осталось "+available
                +" ед. энергии, а нужно "+required+".";
    }
}
