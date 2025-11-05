class AliceException extends RuntimeException {

    private final String aliceAdvice;
    private final int annoyanceLevel;

    public AliceException(String message) {
        super(message);
        this.aliceAdvice = "Обратись к родителям за помощью!";
        this.annoyanceLevel = 5;
    }

    public AliceException(String message, String aliceAdvice, int annoyanceLevel) {
        super(message);
        this.aliceAdvice = aliceAdvice;
        this.annoyanceLevel = annoyanceLevel;
    }

    public String getAliceAdvice() {
        return aliceAdvice;
    }

    public int getAnnoyanceLevel() {
        return annoyanceLevel;
    }

    public String getFormattedMessage() {
        return "Внимание: " + super.getMessage() +
                " Совет: " + aliceAdvice +
                " Уровень раздраженности: " + annoyanceLevel + "/10";
    }
}

public class TestAliceException {
    public static void main(String[] args) {
        try {
            throw new AliceException("Алиса взяла твой телефон без разрешения!",
                    "Установи пароль!", 9);
        } catch (AliceException e) {
            System.out.println(e.getFormattedMessage());
        }
    }
}