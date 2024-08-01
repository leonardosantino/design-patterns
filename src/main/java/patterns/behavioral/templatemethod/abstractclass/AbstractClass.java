package patterns.behavioral.templatemethod.abstractclass;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractClass {
    protected final List<String> steps = new ArrayList<>();

    public final List<String> execute() {
        stepOne();
        stepTwo();
        stepThree();

        return steps;
    }

    protected abstract void stepOne();
    protected abstract void stepTwo();

    private void stepThree() {
        steps.add("base step three");
    }
}
