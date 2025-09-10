package StructuralAspectOfCommandPattern;

public class StereoStop implements RichCommand {
	private final Stereo stereo;
	private boolean prev;

	StereoStop(Stereo s) {
		this.stereo = s;
	}

	public void execute() {
		prev = stereo.isPlaying();
		stereo.stop();
	}

	public void undo() {
		if (prev)
			stereo.play();
	}
}
