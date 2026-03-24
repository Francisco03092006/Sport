import java.util.*;
public class Coach {
    private String cId;
    private String name;
    private String position;
    private Set<Sport>sport;

    public Coach(String cId, String name, String position) {
        this.cId = cId;
        this.name = name;
        this.position = position;
        sport = new HashSet<>();
    }
    
    String getCoachId() {return cId;}
    String getPosition() {return position;}
    String getName() {return name;}
    Set<Sport> getSports(){ return sport;}
    void addSport(Sport sportAdded) {sport.add(sportAdded);}

    void displaySport(){
        if(sport.isEmpty()){
            System.out.println("Sport: not stated");
        }else{
            for (Sport s : sport) {
                s.displaySport();
            }
        }
    }
    
    void displayCoach(){
        System.out.println("Name: " + name + " - " + position + " - " + sport);
    }
    
}
