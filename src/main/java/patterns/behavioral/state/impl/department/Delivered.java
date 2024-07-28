package patterns.behavioral.state.impl.department;

import patterns.behavioral.state.context.Context;
import patterns.behavioral.state.impl.status.Status;
import patterns.behavioral.state.state.State;

public class Delivered implements State {
    private final Status status = Status.DELIVERED;

    @Override
    public void setStatus(Context context) {
        context.setDepartment(context.getFinishedDeliveryState());
    }

    @Override
    public Status getStatus() {
        return status;
    }
}
