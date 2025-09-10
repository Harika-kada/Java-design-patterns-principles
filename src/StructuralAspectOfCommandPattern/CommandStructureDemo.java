package StructuralAspectOfCommandPattern;

import java.util.Arrays;

public class CommandStructureDemo {
	public static void main(String[] args) {
		Fan fan = new Fan();
		Stereo stereo = new Stereo();
		RichCommand partyOn = new MacroCommand(Arrays.asList(new FanHigh(fan), new StereoPlay(stereo)));
		RichCommand partyOff = new MacroCommand(Arrays.asList(new StereoStop(stereo), new FanOff(fan)));
		SceneRemote remote = new SceneRemote();
		
		remote.setSlot("Party ON", partyOn);
		remote.setSlot("Party OFF", partyOff);
		remote.press("Party ON");
		remote.undo(); // undo macro (reverses each)
		remote.press("Party OFF");
		remote.undo();
	}
}
