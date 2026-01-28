import java.util.Scanner;

public class GameView {
    private Scanner scanner = new Scanner(System.in);

    public void showMessage(String message) {
        System.out.println(message);
    }

    public String readLine(String prompt) {
        showMessage(prompt);
        return scanner.nextLine();
    }

    public int readInt(String prompt) {
        while (true) {
            String raw = readLine(prompt);
            Integer value = Validator.parseIntSafe(raw);

            if (value != null) {
                return value;
            }
            showMessage("Error. Ingrese solo números.");
        }
    }

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            showMessage("Debe estar dentro del rango " + min + " a " + max + ".");
        }
    }

    public boolean askPlayAgain() {
        while (true) {
            String answer = readLine("¿Desea jugar de nuevo? (S/N)").trim().toUpperCase();

            if (answer.equals("S") || answer.equals("SI"))
                return true;
            if (answer.equals("N") || answer.equals("NO"))
                return false;

            showMessage("Opción inválida. Responda S o N.");
        }
    }

    public Difficulty chooseDifficulty() {
        Difficulty[] levels = Difficulty.all();

        showMessage("Seleccione un nivel de dificultad:");
        for (int i = 0; i < levels.length; i++) {
            Difficulty d = levels[i];
            showMessage((i + 1) + ") " + d.getName() + " (" + d.getMin() + " - " + d.getMax() + ")");
        }

        while (true) {
            int option = readInt("Opción (1-" + levels.length + "):");

            if (option >= 1 && option <= levels.length) {
                return levels[option - 1];
            }

            showMessage("Opción inválida. Intente de nuevo.");
        }
    }

}