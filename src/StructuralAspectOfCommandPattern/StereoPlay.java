package StructuralAspectOfCommandPattern;

public class StereoPlay implements RichCommand {
	private final Stereo stereo;
	private boolean prev;

	StereoPlay(Stereo s) {
		this.stereo = s;
	}

	public void execute() {
		prev = stereo.isPlaying();
		stereo.play();
	}

	public void undo() {
		if (!prev)
			stereo.stop();
	}
}
