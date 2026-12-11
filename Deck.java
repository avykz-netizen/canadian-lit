import java.util.ArrayList;
import java.util.Collections;
public class Deck {
   private ArrayList<Card> cards;
   public Deck() {
       cards = new ArrayList<Card>();
       createCards();
   }
   private void createCards() {
       // Set 1 - High Hearts
       cards.add(new Card("Nine of Hearts", 1));
       cards.add(new Card("Ten of Hearts", 1));
       cards.add(new Card("Jack of Hearts", 1));
       cards.add(new Card("Queen of Hearts", 1));
       cards.add(new Card("King of Hearts", 1));
       cards.add(new Card("Ace of Hearts", 1));
       // Set 2 - High Diamonds
       cards.add(new Card("Nine of Diamonds", 2));
       cards.add(new Card("Ten of Diamonds", 2));
       cards.add(new Card("Jack of Diamonds", 2));
       cards.add(new Card("Queen of Diamonds", 2));
       cards.add(new Card("King of Diamonds", 2));
       cards.add(new Card("Ace of Diamonds", 2));
       // Set 3 - High Clubs
       cards.add(new Card("Nine of Clubs", 3));
       cards.add(new Card("Ten of Clubs", 3));
       cards.add(new Card("Jack of Clubs", 3));
       cards.add(new Card("Queen of Clubs", 3));
       cards.add(new Card("King of Clubs", 3));
       cards.add(new Card("Ace of Clubs", 3));
       // Set 4 - High Spades
       cards.add(new Card("Nine of Spades", 4));
       cards.add(new Card("Ten of Spades", 4));
       cards.add(new Card("Jack of Spades", 4));
       cards.add(new Card("Queen of Spades", 4));
       cards.add(new Card("King of Spades", 4));
       cards.add(new Card("Ace of Spades", 4));
       // Set 5 - Low Hearts
       cards.add(new Card("Two of Hearts", 5));
       cards.add(new Card("Three of Hearts", 5));
       cards.add(new Card("Four of Hearts", 5));
       cards.add(new Card("Five of Hearts", 5));
       cards.add(new Card("Six of Hearts", 5));
       cards.add(new Card("Seven of Hearts", 5));
       // Set 6 - Low Diamonds
       cards.add(new Card("Two of Diamonds", 6));
       cards.add(new Card("Three of Diamonds", 6));
       cards.add(new Card("Four of Diamonds", 6));
       cards.add(new Card("Five of Diamonds", 6));
       cards.add(new Card("Six of Diamonds", 6));
       cards.add(new Card("Seven of Diamonds", 6));
       // Set 7 - Low Clubs
       cards.add(new Card("Two of Clubs", 7));
       cards.add(new Card("Three of Clubs", 7));
       cards.add(new Card("Four of Clubs", 7));
       cards.add(new Card("Five of Clubs", 7));
       cards.add(new Card("Six of Clubs", 7));
       cards.add(new Card("Seven of Clubs", 7));
       // Set 8 - Low Spades
       cards.add(new Card("Two of Spades", 8));
       cards.add(new Card("Three of Spades", 8));
       cards.add(new Card("Four of Spades", 8));
       cards.add(new Card("Five of Spades", 8));
       cards.add(new Card("Six of Spades", 8));
       cards.add(new Card("Seven of Spades", 8));
       // Set 9 - Eights and Jokers
       cards.add(new Card("Eight of Hearts", 9));
       cards.add(new Card("Eight of Diamonds", 9));
       cards.add(new Card("Eight of Clubs", 9));
       cards.add(new Card("Eight of Spades", 9));
       cards.add(new Card("Red Joker", 9));
       cards.add(new Card("Black Joker", 9));
   }
   public ArrayList<Card> getCards() {
       return cards;
   }
   public int size() {
       return cards.size();
   }
   public void shuffle() {
       Collections.shuffle(cards);
   }
   public boolean isValidDeck() {
       if (cards.size() != 54) {
           return false;
       }
       for (int set = 1; set <= 9; set++) {
           if (cardsInSet(set) != 6) {
               return false;
           }
       }
       return !hasDuplicates();
   }
   public boolean hasDuplicates() {
       for (int i = 0; i < cards.size(); i++) {
           for (int j = i + 1; j < cards.size(); j++) {
               if (cards.get(i).equals(cards.get(j))) {
                   return true;
               }
           }
       }
       return false;
   }
   public int cardsInSet(int setNumber) {
       int count = 0;
       for (Card card : cards) {
           if (card.getSet() == setNumber) {
               count++;
           }
       }
       return count;
   }
   public Card findCard(String cardName) {
       for (Card card : cards) {
           if (card.getName().equalsIgnoreCase(cardName)) {
               return card;
           }
       }
       return null;
   }
   public void printSet(int setNumber) {
   	
       System.out.println("Set " + setNumber + ":");
       for (Card card : cards) {
           if (card.getSet() == setNumber) {
               System.out.println("  " + card);
           }
       }
       System.out.println();
   }
   public void printDeck() {
       for (Card card : cards) {
           System.out.println(card);
       }
   }
}
