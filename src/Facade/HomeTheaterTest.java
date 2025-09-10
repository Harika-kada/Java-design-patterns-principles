package Facade;

public class HomeTheaterTest {

	public static void main(String[] args) {

		// Create subsystem components
		DvdPlayer dvdPlayer = new DvdPlayer();
		Projector projector = new Projector();
		SoundSystem soundSystem = new SoundSystem();
		Lights lights = new Lights();
		
		// Create the facade
		HomeTheaterFacade homeTheater = new HomeTheaterFacade(dvdPlayer, projector, soundSystem, lights);
		
		// Use the simplified interface
		homeTheater.watchMovie("The Matrix");
		System.out.println("\nMovie is over...\n");
		
		homeTheater.endMovie();

	}

}
