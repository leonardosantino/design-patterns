package patterns.behavioral.state.state;

import patterns.behavioral.state.context.Context;
import patterns.behavioral.state.impl.status.Status;

public interface State {
    void setStatus(Context context);
    Status getStatus();
}
