public class Card {
   private String name;
   private int set;
   public Card(String name, int set) {
       this.name = name;
       this.set = set;
   }
   public String getName() {
       return name;
   }
   public int getSet() {
       return set;
   }
   public boolean sameSet(Card other) {
       return this.set == other.set;
   }
   @Override
   public boolean equals(Object obj) {
       if (this == obj) {
           return true;
       }
       if (!(obj instanceof Card)) {
           return false;
       }
       Card other = (Card) obj;
       return this.name.equals(other.name);
   }
   @Override
   public int hashCode() {
       return name.hashCode();
   }
   @Override
   public String toString() {
       return name;
   }
}
