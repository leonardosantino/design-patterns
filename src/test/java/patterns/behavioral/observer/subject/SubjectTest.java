package patterns.behavioral.observer.subject;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import patterns.behavioral.observer.subscriber.Observer;

import static org.mockito.Mockito.*;

class SubjectTest {

    @Test
    void update() {
        Subject subject = new Subject();

        Observer store = Mockito.mock(Observer.class);
        Observer inventory = Mockito.mock(Observer.class);

        subject.add(store);
        subject.add(inventory);

        subject.setState("Product: Tv Samsung");

        subject.remove(store);

        subject.setState("Product: Tv Sony");

        verify(store,  times(1)).update("Product: Tv Samsung");
        verify(inventory, times(1)).update("Product: Tv Samsung");
        verify(inventory, times(1)).update("Product: Tv Sony");
    }
}