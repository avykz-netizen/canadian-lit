import java.util.ArrayList;
public class Team {
   private String name;
   private ArrayList<Player> players;
   private int setsWon;
   public Team(String name) {
       this.name = name;
       players = new ArrayList<Player>();
       setsWon = 0;
   }
   public String getName() {
       return name;
   }
   public ArrayList<Player> getPlayers() {
       return players;
   }
   public void addPlayer(Player player) {
       players.add(player);
       player.setTeam(this);
   }
   public int getSetsWon() {
       return setsWon;
   }
   public void winSet() {
       setsWon++;
   }
   public void printTeam() {
       System.out.println(name + ":");
       for (Player player : players) {
           System.out.println("  " + player.getName());
       }
       System.out.println();
   }
