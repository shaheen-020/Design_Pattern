package FacadePattern;

interface Device {
    void on();
    void off();
}

class DVDPlayer  implements Device{
    @Override
    public void on(){
        System.out.println("DVD Player is ON");
    }
    @Override
    public void off(){
        System.out.println("DVD Player is OFF");
    }
    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }

}

class SoundSystem implements Device{
    @Override
    public void on(){
        System.out.println("Sound system is ON");
    }
    @Override
    public void off(){
        System.out.println("Sound system is OFF");
    }
    public void setVolume(int level){
        System.out.println("Sound System level: " + level);
    }
}

class Projector implements Device{
    @Override
    public void on(){
        System.out.println("Projector system is ON");
    }
    @Override
    public void off(){
        System.out.println("Projector system is OFF");
    }
    public void wideScreen(){
        System.out.println("Projector in widescreen mode");
    }
}
public class HomeTheaterFacade {
    private Device dvdPlayer;
    private Device soundSystem;
    private Device projector;

    public HomeTheaterFacade(){
        dvdPlayer = new DVDPlayer();
        soundSystem = new SoundSystem();
        projector = new Projector(); 
        
    }

    public void showDetails(String movie){
        System.out.println("Get ready to watch a movie...");
        dvdPlayer.on();
        soundSystem.on();
        projector.on();
    }
    public void end(){
        dvdPlayer.off();
        soundSystem.off();
        projector.off();

    }
    // main function 

    public static void main(String[] args) {
        HomeTheaterFacade homeTheaterFacade = new HomeTheaterFacade();
        homeTheaterFacade.showDetails("Abador");
        homeTheaterFacade.end();
    }
}
