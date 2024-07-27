package patterns.behavioral.command.invoker;

import patterns.behavioral.command.command.Command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandInvoker {
    Deque<Command> stack = new ArrayDeque<>();

    public void execute(Command command) {
        command.execute();
        stack.push(command);
    }

    public void undo() {
        if (!stack.isEmpty()) {
            stack.pop().undo();
        }
    }
}
