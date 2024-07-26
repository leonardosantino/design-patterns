package patterns.behavioral.memento.originator;

import org.junit.jupiter.api.Test;
import patterns.behavioral.memento.caretaker.Caretaker;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OriginatorTest {

    @Test
    void getStateFromMemento() {

        Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        originator.setState("State #1");
        originator.setState("State #2");

        caretaker.add(originator.saveStateToMemento());

        originator.setState("State #3");

        caretaker.add(originator.saveStateToMemento());

        originator.setState("State #4");
        assertEquals("State #4", originator.getState());

        originator.getStateFromMemento(caretaker.get(0));
        assertEquals("State #2", originator.getState());


        originator.getStateFromMemento(caretaker.get(1));
        assertEquals("State #3", originator.getState());
    }
}