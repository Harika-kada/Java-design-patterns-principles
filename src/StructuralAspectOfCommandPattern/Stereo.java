package StructuralAspectOfCommandPattern;

public class Stereo {
	private boolean playing = false;

	public void play() { playing = true; System.out.println("Stereo	PLAY"); }

	public void stop() { playing = false; System.out.println("Stereo STOP"); }

	public boolean isPlaying() {
		return playing;
	}
}
