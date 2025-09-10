package StructuralAspectOfCommandPattern;

import java.util.List;
import java.util.ListIterator;

public class MacroCommand implements RichCommand {
	private final List<RichCommand> commands;

	public MacroCommand(List<RichCommand> commands) {
		this.commands = commands;
	}

	public void execute() {
		for (RichCommand c : commands)
			c.execute();
	}

	public void undo() {
		// undo in reverse order for correctness
		ListIterator<RichCommand> it = commands.listIterator(commands.size());
		while (it.hasPrevious())
			it.previous().undo();
	}
}
