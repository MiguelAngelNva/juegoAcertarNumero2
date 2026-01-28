public class Difficulty {
    private String name;
    private int min;
    private int max;

    public Difficulty(String name, int min, int max) {
        if (min >= max) {
            throw new IllegalArgumentException("El minimo debe ser mayor que el maximo");
        }
        this.name = name;
        this.min = min;
        this.max = max;
    }

    public String getName() {
        return name;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public static Difficulty beginner() {
        return new Difficulty("Principiante", 1, 10);
    }

    public static Difficulty advanced() {
        return new Difficulty("Avanzado", 1, 1000);
    }

    public static Difficulty[] all() {
        return new Difficulty[] {
                beginner(),
                advanced()
        };
    }

}
