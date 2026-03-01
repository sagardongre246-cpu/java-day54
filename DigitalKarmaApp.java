import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

enum ActionType {
    GOOD(10),
    NEUTRAL(0),
    BAD(-8);

    private final int weight;

    ActionType(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}

class Action {
    private ActionType type;
    private LocalDateTime timestamp;

    public Action(ActionType type) {
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    public ActionType getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}

class KarmaEngine {
    private List<Action> actions = new ArrayList<>();
    private double learningFactor = 1.0;

    public void addAction(ActionType type) {
        actions.add(new Action(type));
        adjustLearning(type);
    }

    private void adjustLearning(ActionType type) {
        if (type == ActionType.GOOD) {
            learningFactor += 0.05;
        } else if (type == ActionType.BAD) {
            learningFactor -= 0.03;
        }
        learningFactor = Math.max(0.5, Math.min(2.0, learningFactor));
    }

    public double calculateKarma() {
        double total = 0;

        for (Action action : actions) {
            long hoursOld = ChronoUnit.HOURS.between(action.getTimestamp(), LocalDateTime.now());
            double decay = Math.exp(-0.05 * hoursOld); // Time decay
            total += action.getType().getWeight() * decay;
        }

        return total * learningFactor;
    }

    public String predictTrend() {
        double karma = calculateKarma();

        if (karma > 50)
            return "🔥 Strong Positive Growth Expected";
        else if (karma > 10)
            return "📈 Moderate Positive Trend";
        else if (karma > -10)
            return "⚖ Stable but Sensitive";
        else
            return "⚠ Negative Spiral Risk";
    }

    public String suggestImprovement() {
        double karma = calculateKarma();

        if (karma < 0)
            return "Perform 3 GOOD actions immediately to rebalance.";
        else if (karma < 30)
            return "Increase positive consistency.";
        else
            return "Maintain current behavioral momentum.";
    }
}

public class DigitalKarmaApp {
    public static void main(String[] args) throws InterruptedException {

        KarmaEngine engine = new KarmaEngine();

        engine.addAction(ActionType.GOOD);
        Thread.sleep(1000);
        engine.addAction(ActionType.BAD);
        Thread.sleep(1000);
        engine.addAction(ActionType.GOOD);
        engine.addAction(ActionType.GOOD);

        System.out.println("Current Karma Score: " + engine.calculateKarma());
        System.out.println("Prediction: " + engine.predictTrend());
        System.out.println("Suggestion: " + engine.suggestImprovement());
    }
}