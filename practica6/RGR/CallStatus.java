public enum CallStatus {
    WAITING("В очереди"),
    IN_PROGRESS("Разговор с оператором"),
    COMPLETED("Завершён"),
    DROPPED("Сброшен (превышено время ожидания)");

    private final String description;

    CallStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
