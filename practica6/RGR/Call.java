import java.time.LocalDateTime;

public class Call {
    private final int id;
    private final LocalDateTime arrivalTime; //часовой пояс добавить?
    private final int durationSec; //duration
    private CallStatus status;
    private int waitTimeSec;
    private Operator assignedOperator;

    public Call(int id, LocalDateTime arrivalTime, int durationSec) {
        if (durationSec <= 0) {
            throw new IllegalArgumentException("Длительность звонка должна быть положительной!");
        }
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.durationSec = durationSec;
        this.status = CallStatus.WAITING;
        this.waitTimeSec = 0;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public int getDurationSec() {
        return durationSec;
    }

    public CallStatus getStatus() {
        return status;
    }

    public void setStatus(CallStatus status) {
        this.status = status;
    }

    public int getWaitTimeSec() {
        return waitTimeSec;
    }

    public void setWaitTimeSec(int waitTimeSec) {
        this.waitTimeSec = waitTimeSec;
    }

    public Operator getAssignedOperator() {
        return assignedOperator;
    }

    public void setAssignedOperator(Operator assignedOperator) {
        this.assignedOperator = assignedOperator;
    }

    @Override
    public String toString() {
        String opName = (assignedOperator != null) ? assignedOperator.getName() : "не назначен";
        return String.format("Call{id=%d, duration=%d сек, status='%s', operator='%s'}",
                id, durationSec, status.getDescription(), opName);
    }
}
