public class Validator {
    public static Integer parseIntSafe(String raw) {
        if (raw == null)
            return null;

        raw = raw.trim();
        if (raw.isEmpty())
            return null;

        if (!raw.matches("\\d+"))
            return null;

        return Integer.parseInt(raw);
    }
}
