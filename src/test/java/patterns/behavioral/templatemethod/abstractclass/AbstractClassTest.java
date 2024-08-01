package patterns.behavioral.templatemethod.abstractclass;

import org.junit.jupiter.api.Test;
import patterns.behavioral.templatemethod.impl.SubOne;
import patterns.behavioral.templatemethod.impl.SubTwo;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbstractClassTest {

    @Test
    void execute() {
        var subOne = new SubOne();

        var subOneSteps = subOne.execute();
        assertEquals("Sub one step one", subOneSteps.get(0));
        assertEquals("Sub one step two", subOneSteps.get(1));
        assertEquals("base step three", subOneSteps.get(2));

        var subTwo = new SubTwo();

        var subTwoSteps = subTwo.execute();
        assertEquals("Sub two step one", subTwoSteps.get(0));
        assertEquals("Sub two step two", subTwoSteps.get(1));
        assertEquals("base step three", subTwoSteps.get(2));
    }
}