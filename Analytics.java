public class Analytics {
    public long startTime;
    public long endTime;

    public void start() {
        startTime = System.nanoTime();
        endTime = 0;
    }

    public void stop() {
        endTime = System.nanoTime();
    }

    public double getElapsedSeconds() {
        long end = (endTime == 0) ? System.nanoTime() : endTime;
        return (end - startTime) / 1_000_000_000.0;
    }

    // Intentos "ideales" aproximados si el usuario buscara de forma óptima
    public static int idealAttempts(int min, int max) {
        int range = (max - min) + 1;
        if (range <= 1)
            return 1;
        return (int) Math.ceil(Math.log(range) / Math.log(2));
    }

    // Eficiencia: intentos reales / intentos ideales (1.0 = perfecto; >1 = menos
    // eficiente)

    public static double efficiencyRatio(int attempts, int min, int max) {
        int ideal = idealAttempts(min, max);
        return attempts / (double) ideal;
    }

    public static String buildSummary(int attempts, int min, int max, double seconds) {
        int ideal = idealAttempts(min, max);
        double efficiency = efficiencyRatio(attempts, min, max);

        return "\nResumen de desempeño:\n" +
                "- Intentos: " + attempts + "\n" +
                "- Tiempo transcurrido: " + String.format("%.2f", seconds) + " segundos\n" +
                "- Intentos ideales (aprox): " + ideal + "\n" +
                "- Eficiencia (reales/ideales): " + String.format("%.2f", efficiency);
    }

}
