import java.util.*;
public class Player {
    private String jerseyNumber;
    private String pId;
    private String name;
    private Set<Sport>sport;

    public Player(String pId, String n, String jN) {
        this.pId = pId;
        this.jerseyNumber = jN;
        this.name = n;
        sport = new HashSet<>();
    }

    String getPlayerId() {return pId;}
    String getJerseyNumber() {return jerseyNumber;}
    String getName() {return name;}
    Set<Sport> getSports(){ return sport;}
    void addSport(Sport sportAdded) {sport.add(sportAdded);}
    
    void displaySport(){
        if(sport.isEmpty()){
            System.out.println("Sport: not stated");
        } else{
            for(Sport s : sport)
                s.displaySport();
        }
    }

    void displayPlayers(){
        displaySport();
        System.out.println("Name: " + name);
        System.out.println("Jersey Number: " + jerseyNumber);
    }
}
