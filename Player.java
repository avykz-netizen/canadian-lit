import java.util.ArrayList;
public class Player {
   private String name;
   private Team team;
   private ArrayList<Card> hand;
   public Player(String name) {
       this.name = name;
       hand = new ArrayList<Card>();
   }
   public String getName() {
       return name;
   }
   public Team getTeam() {
       return team;
   }
   public void setTeam(Team team) {
       this.team = team;
   }
   public ArrayList<Card> getHand() {
       return hand;
   }
   public void addCard(Card card) {
       hand.add(card);
   }
   public void removeCard(Card card) {
       hand.remove(card);
   }
   public boolean hasCard(Card card) {
       return hand.contains(card);
   }
   public int numberOfCards() {
       return hand.size();
   }
   public boolean hasCardFromSet(int setNumber) {
       for (Card card : hand) {
           if (card.getSet() == setNumber) {
               return true;
           }
       }
       return false;
   }
   public ArrayList<Card> getCardsFromSet(int setNumber) {
       ArrayList<Card> result = new ArrayList<Card>();
       for (Card card : hand) {
           if (card.getSet() == setNumber) {
               result.add(card);
           }
       }
       return result;
   }
   public boolean sameTeam(Player other) {
       return this.team == other.getTeam();
   }
   public boolean canAskFor(Card requestedCard) {
       for (Card card : hand) {
           if (card.sameSet(requestedCard)
                   && !card.equals(requestedCard)) {
               return true;
           }
       }
       return false;
   }
   public void printHand() {
       System.out.println(name + "'s cards:");
       for (Card card : hand) {
           System.out.println("  " + card);
       }
       System.out.println();
   }
}


