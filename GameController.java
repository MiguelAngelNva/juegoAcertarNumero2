public class GameController {
    public static void main(String[] args) {

        GameView view = new GameView();
        view.showMessage("NumLogic Explorer - Adivina el número (con dificultad + analítica)");

        while (true) {

            Difficulty difficulty = view.chooseDifficulty();
            int min = difficulty.getMin();
            int max = difficulty.getMax();

            view.showMessage("Nivel seleccionado: " + difficulty.getName());
            view.showMessage("Rango configurado: " + min + " a " + max);

            Game game = new Game(min, max);

            // Analítica: iniciar medición
            Analytics analytics = new Analytics();
            analytics.start();

            view.showMessage("Adivina el número...");

            while (true) {
                int userNumber = view.readIntInRange("Ingrese su número:", min, max);

                String result = game.checkNumber(userNumber);
                view.showMessage(result);

                if (result.startsWith("Correcto!")) {
                    analytics.stop();
                    break;
                }
            }

            int attempts = game.getAttempts();
            double seconds = analytics.getElapsedSeconds();

            view.showMessage(Analytics.buildSummary(attempts, min, max, seconds));

            if (!view.askPlayAgain()) {
                view.showMessage("Gracias por jugar.");
                break;
            }
        }
    }
}
