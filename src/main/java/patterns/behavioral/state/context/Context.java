package patterns.behavioral.state.context;

import patterns.behavioral.state.impl.department.Cancelled;
import patterns.behavioral.state.impl.department.Delivered;
import patterns.behavioral.state.impl.department.Initial;
import patterns.behavioral.state.impl.department.Shipped;
import patterns.behavioral.state.state.State;

public class Context {
    private State state;

    private State initialState;
    private State shippedState;
    private State deliveredState;
    private State cancelledState;

    public Context() {
        initialState = new Initial();
        shippedState = new Shipped();
        deliveredState = new Delivered();
        cancelledState = new Cancelled();
    }

    public void setDepartment(State state) {
        this.state = state;
    }

    public State getDepartment() {
        return state;
    }

    public State getinitialState() {
        return initialState;
    }

    public State getShippedState() {
        return shippedState;
    }

    public State getDeliveredState() {
        return deliveredState;
    }

    public State getFinishedDeliveryState() {
        return deliveredState;
    }

    public State getCancelledState() {
        return cancelledState;
    }
}
