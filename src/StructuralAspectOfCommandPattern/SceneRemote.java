package StructuralAspectOfCommandPattern;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class SceneRemote {
	private final Map<String, RichCommand> slots = new HashMap<>();
	private final Deque<RichCommand> history = new ArrayDeque<>();

	public void setSlot(String name, RichCommand cmd) {
		slots.put(name, cmd);
	}

	public void press(String name) {
		RichCommand cmd = slots.get(name);
		if (cmd == null) {
			System.out.println("No command in slot: " + name);
			return;
		}
		cmd.execute();
		history.push(cmd);
	}

	public void undo() {
		if (history.isEmpty())
			System.out.println("Nothing to undo.");
		else
			history.pop().undo();
	}
}
