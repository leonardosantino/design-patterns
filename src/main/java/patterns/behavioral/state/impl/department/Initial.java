package patterns.behavioral.state.impl.department;

import patterns.behavioral.state.context.Context;
import patterns.behavioral.state.impl.status.Status;
import patterns.behavioral.state.state.State;

public class Initial implements State {
    private final Status status = Status.CREATED;

    @Override
    public void setStatus(Context context) {
        context.setDepartment(context.getinitialState());
    }

    @Override
    public Status getStatus() {
        return status;
    }
}
