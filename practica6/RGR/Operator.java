public class Operator {
    private final int operatorId;
    private final String name;
    private boolean isBusy;
    private int handledCallsCount;

    public Operator(int operatorId, String name) {
        this.operatorId = operatorId;
        this.name = name;
        this.isBusy = false;
        this.handledCallsCount = 0;
    }

    public int getOperatorId() {
        return operatorId;
    }

    public String getName() {
        return name;
    }

    public boolean isBusy() {
        return isBusy;
    }

    public void setBusy(boolean busy) {
        isBusy = busy;
    }

    public int getHandledCallsCount() {
        return handledCallsCount;
    }

    //подготовка к многопоточности
    public void handleCall(Call call) {
        this.isBusy = true;
        call.setAssignedOperator(this);
        call.setStatus(CallStatus.IN_PROGRESS);
        
        
        call.setStatus(CallStatus.COMPLETED);
        this.handledCallsCount++;
        this.isBusy = false;
    }

    @Override
    public String toString() {
        return String.format("Operator{id=%d, name='%s', busy=%b, handled=%d}",
                operatorId, name, isBusy, handledCallsCount);
    }
}
