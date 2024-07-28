package patterns.behavioral.state.context;

import org.junit.jupiter.api.Test;
import patterns.behavioral.state.impl.status.Status;

import static org.junit.jupiter.api.Assertions.*;

class ContextTest {

    @Test
    void execute() {
        Context context = new Context();

        context.setDepartment(context.getinitialState());
        assertEquals(Status.CREATED, context.getDepartment().getStatus());

        context.setDepartment(context.getShippedState());
        assertEquals(Status.SHIPPED, context.getDepartment().getStatus());

        context.setDepartment(context.getDeliveredState());
        assertEquals(Status.DELIVERED, context.getDepartment().getStatus());

        context.setDepartment(context.getCancelledState());
        assertEquals(Status.CANCELLED, context.getDepartment().getStatus());
    }
}