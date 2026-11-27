import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CallCenterService {
    private final List<Call> allCalls = new ArrayList<>();
    private final Queue<Call> waitingQueue = new LinkedList<>();
    private final List<Operator> operators = new ArrayList<>();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public void addOperator(Operator operator) {
        operators.add(operator);
    }

    public void loadCallsFromFile(String filePath) throws CallCenterException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    String[] parts = line.split(",");
                    int id = Integer.parseInt(parts[0].trim());
                    LocalDateTime arrivalTime = LocalDateTime.parse(parts[1].trim(), FORMATTER);
                    int durationSec = Integer.parseInt(parts[2].trim());

                    Call call = new Call(id, arrivalTime, durationSec);
                    allCalls.add(call);
                    waitingQueue.offer(call);
                } catch (Exception e) {
                    System.out.println("[Лог парсера]: Пропущена некорректная строка -> " + line);
                }
            }
        } catch (IOException e) {
            throw new CallCenterException("Не удалось прочитать файл звонков: " + filePath, e);
        }
    }

    public void processQueueBasic() throws CallCenterException {
        if (operators.isEmpty()) {
            throw new CallCenterException("В колл-центре нет ни одного оператора для приёма звонков!");
        }
        int opIndex = 0;
        while (!waitingQueue.isEmpty()) {
            Call nextCall = waitingQueue.poll();
            Operator currentOp = operators.get(opIndex % operators.size());
            currentOp.handleCall(nextCall);
            opIndex++;
        }
    }

    public List<Call> getAllCalls() {
        return allCalls;
    }

    public List<Operator> getOperators() {
        return operators;
    }

    public int getQueueSize() {
        return waitingQueue.size();
    }
}
