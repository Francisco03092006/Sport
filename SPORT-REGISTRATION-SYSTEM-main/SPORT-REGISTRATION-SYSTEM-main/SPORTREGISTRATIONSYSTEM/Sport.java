public class Sport {
    
    private String sport;

    public Sport(String s) {
        this.sport = s;

    }

    String getSport() { return sport;}

    public void displaySport(){
        System.out.println(sport);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Sport)) return false;

        Sport s = (Sport) obj;
        return sport.equals(s.sport);
    }

    @Override
    public int hashCode(){
        return sport.hashCode();
    }

    
}
