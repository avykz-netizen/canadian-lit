import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Game {
   private Deck deck;
   private ArrayList<Player> players;
   private Team team1;
   private Team team2;
   private Random random;
   private Scanner scanner;
   private int diff;
   public Game() {
       deck = new Deck();
       players = new ArrayList<Player>();
       scanner = new Scanner(System.in);
       random = new Random();
       createPlayers();
       createTeams();
       dealCards();
   }
   private void createPlayers() {
       System.out.println("         PLAYER SETUP   ");
       System.out.println();
       for (int i = 1; i <= 6; i++) {
           System.out.print("Enter name for Player " + i + ": ");
           String name = scanner.nextLine();
           while (name.trim().isEmpty()) {
               System.out.print(
                   "Name cannot be blank. Enter a name: "
               );
               name = scanner.nextLine();
           }
           players.add(new Player(name));
       }
       System.out.println();
   }
   private void createTeams() {
       team1 = new Team("Team 1");
       team2 = new Team("Team 2");
       team1.addPlayer(players.get(0));
       team1.addPlayer(players.get(1));
       team1.addPlayer(players.get(2));
       team2.addPlayer(players.get(3));
       team2.addPlayer(players.get(4));
       team2.addPlayer(players.get(5));
   }
   private void dealCards() {
       deck.shuffle();
       int cardIndex = 0;
       for (Player player : players) {
           for (int i = 0; i < 9; i++) {
               player.addCard(
                   deck.getCards().get(cardIndex)
               );
               cardIndex++;
           }
       }
   }
   public void play() {
       System.out.println();
       System.out.println("");
       System.out.println("                 FISH");
       System.out.println("");
       System.out.println();
       System.out.println(
           team1.getName() + ": " +
           team1.getPlayers().get(0).getName() + ", " +
           team1.getPlayers().get(1).getName() + ", " +
           team1.getPlayers().get(2).getName()
       );
       System.out.println();
       System.out.println(
           team2.getName() + ": " +
           team2.getPlayers().get(0).getName() + ", " +
           team2.getPlayers().get(1).getName() + ", " +
           team2.getPlayers().get(2).getName()
       );
       System.out.println();
       System.out.println("Choose computer difficulty:");
       System.out.println("1. Easy");
       System.out.println("2. Medium");
       System.out.println("3. Hard");
       int difficulty = getIntegerInput();
       if (difficulty < 1 || difficulty > 3) {
           difficulty = 1;
       }
       int currentPlayer = 0;
       while (team1.getSetsWon() < 5 &&
              team2.getSetsWon() < 5) {
           Player player = players.get(currentPlayer);
           if (player.numberOfCards() == 0) {
               currentPlayer = findNextPlayer(currentPlayer);
               continue;
           }
           System.out.println();
           System.out.println(" ");
           System.out.println(
               "It is " + player.getName() + "'s turn."
           );
           System.out.println(" ");
           boolean continueTurn;
           if (currentPlayer == 0) {
               continueTurn = humanTurn(player);
           } else {
               continueTurn =
                   computerTurn(player, difficulty);
           }
           checkForCompletedSets();
           if (!continueTurn) {
               currentPlayer = findNextPlayer(currentPlayer);
           }
       }
       System.out.println();
       System.out.println();
       System.out.println("             GAME OVER");
       System.out.println("");
       if (team1.getSetsWon() >= 5) {
           System.out.println(team1.getName() + " wins!");
       } else {
           System.out.println(team2.getName() + " wins!");
       }
       System.out.println();
       System.out.println(
           team1.getName() +
           " sets: " +
           team1.getSetsWon()
       );
       System.out.println(
           team2.getName() +
           " sets: " +
           team2.getSetsWon()
       );
   }
  
  
  
   private boolean humanTurn(Player asker) {
       System.out.println();
       asker.printHand();
       System.out.println(
           "Press ? and Enter to see a possible next move."
       );
       System.out.println(
           "Press Enter to continue."
       );
       String command = scanner.nextLine();
       if (command.equals("?")) {
           showNextMove(asker);
           System.out.println();
           System.out.println(
               "Press Enter to continue."
           );
           scanner.nextLine();
       }
 
       System.out.println();
       System.out.println("Choose an opponent:");
       for (int i = 0; i < players.size(); i++) {
           Player player = players.get(i);
           if (!player.sameTeam(asker)
                   && player.numberOfCards() > 0) {
               System.out.println(
                   (i + 1) + " - " +
                   player.getName()
               );
           }
       }
       int opponentChoice = getIntegerInput();
       int opponentIndex = opponentChoice - 1;
       if (opponentIndex < 0 ||
           opponentIndex >= players.size()) {
           System.out.println("Invalid player.");
           return false;
       }
       Player opponent = players.get(opponentIndex);
       if (opponent.sameTeam(asker)) {
           System.out.println(
               "You cannot ask your teammate."
           );
           return false;
       }
       if (opponent.numberOfCards() == 0) {
           System.out.println(
               "That player is out of cards."
           );
           return false;
       }
       System.out.println();
       System.out.println(
           "Enter the exact card you want."
       );
       System.out.println(
           "Example: Queen of Hearts"
       );
       String cardName = scanner.nextLine();
       Card requestedCard =
           deck.findCard(cardName);
       if (requestedCard == null) {
           System.out.println(
               "That card does not exist."
           );
           return false;
       }
       askResult result =
           makeAsk(
               asker,
               opponent,
               requestedCard
           );
       return result == askResult.COMPLETED;
   }
   private void showNextMove(Player player) {
       System.out.println();
       System.out.println("        NEXT MOVE");
       Card possibleCard = null;
       for (Card card : deck.getCards()) {
           if (player.canAskFor(card)) {
               possibleCard = card;
               break;
           }
       }
       if (possibleCard == null) {
           System.out.println(
               "You currently have no legal asks."
           );
           return;
       }
       Player possibleOpponent = null;
       for (Player opponent : players) {
           if (!player.sameTeam(opponent)
                   && opponent.numberOfCards() > 0) {
               possibleOpponent = opponent;
               break;
           }
       }
       if (possibleOpponent == null) {
           System.out.println(
               "There are no opponents available."
           );
           return;
       }
       System.out.println(
           "Possible opponent: " +
           possibleOpponent.getName()
       );
       System.out.println(
           "Possible card: " +
           possibleCard
       );
       System.out.println(
           "This is a LEGAL ask because you already "
           + "have another card from Set "
           + possibleCard.getSet() + "."
       );
       if (possibleOpponent.hasCard(possibleCard)) {
           System.out.println(
               "The opponent currently has this card."
           );
       } else {
           System.out.println(
               "The opponent does not currently have "
               + "this card."
           );
       }
       System.out.println(
           "The program will NOT make this move "
           + "automatically."
       );
   }
   private boolean computerTurn(
           Player asker,
           int difficulty) {
       Player opponent =
           chooseOpponent(asker);
       if (opponent == null) {
           return false;
       }
       Card requestedCard =
           chooseComputerCard(
               asker,
               opponent,
               difficulty
           );
       if (requestedCard == null) {
           return false;
       }
       System.out.println();
       System.out.println(
           asker.getName() +
           " asks " +
           opponent.getName() +
           " for " +
           requestedCard
       );
       askResult result =
           makeAsk(
               asker,
               opponent,
               requestedCard
           );
       return result == askResult.COMPLETED;
   }
   private Player chooseOpponent(Player asker) {
       ArrayList<Player> possible =
           new ArrayList<Player>();
       for (Player player : players) {
           if (!player.sameTeam(asker)
                   && player.numberOfCards() > 0) {
               possible.add(player);
           }
       }
       if (possible.isEmpty()) {
           return null;
       }
       return possible.get(
           random.nextInt(possible.size())
       );
   }
   private Card chooseComputerCard(
           Player asker,
           Player opponent,
           int difficulty) {
       ArrayList<Card> possible =
           new ArrayList<Card>();
       for (Card card : deck.getCards()) {
           if (asker.canAskFor(card)) {
               possible.add(card);
           }
       }
       if (possible.isEmpty()) {
           return null;
       }
       if (difficulty == 1) {
           return possible.get(
               random.nextInt(possible.size())
           );
       }
       if (difficulty == 2) {
           Card bestCard = possible.get(0);
           int bestCount = -1;
           for (Card card : possible) {
               int count =
                   asker.getCardsFromSet(
                       card.getSet()
                   ).size();
               if (count > bestCount) {
                   bestCount = count;
                   bestCard = card;
               }
           }
           return bestCard;
       }
       for (Card card : possible) {
           if (opponent.hasCard(card)) {
               return card;
           }
       }
       return possible.get(
           random.nextInt(possible.size())
       );
   }
   public askResult makeAsk(Player asker, Player opponent, Card requestedCard) {
       if (asker.sameTeam(opponent)) {
           System.out.println("You cannot ask your teammate.");
           pressEnter();
           return askResult.INVALID;
       }
       if (!asker.canAskFor(requestedCard)) {
           System.out.println(
               "Invalid ask! You must already have another " +
               "card from the same set."
           );
           pressEnter();
           return askResult.INVALID;
       }
       System.out.println(
           asker.getName() + " asks " +
           opponent.getName() + " for " +
           requestedCard + "."
       );
       pressEnter();
       if (opponent.hasCard(requestedCard)) {
           opponent.removeCard(requestedCard);
           asker.addCard(requestedCard);
           System.out.println(
               opponent.getName() + " gave " +
               requestedCard + " to " +
               asker.getName() + "."
           );
           pressEnter();
           System.out.println(
               "The asker gets another turn!"
           );
           pressEnter();
           return askResult.COMPLETED;
       }
       // Opponent does not have the card
       System.out.println(
           opponent.getName() +
           " does not have " +
           requestedCard + "."
       );
       pressEnter();
       System.out.println(
           "The turn passes to the next player."
       );
       pressEnter();
       return askResult.UNSUCCESSFUL;
   }
   private boolean teamHasCompleteSet(
           Team team,
           int setNumber) {
       int count = 0;
       for (Player player : team.getPlayers()) {
           count +=
               player.getCardsFromSet(
                   setNumber
               ).size();
       }
       return count == 6;
   }
   private void checkForCompletedSets() {
       for (int set = 1; set <= 9; set++) {
           if (teamHasCompleteSet(team1, set)) {
               team1.winSet();
               removeSetFromGame(set);
               System.out.println();
               System.out.println(
                   team1.getName() +
                   " completed Set " +
                   set + "!"
               );
           }
           else if (teamHasCompleteSet(team2, set)) {
               team2.winSet();
               removeSetFromGame(set);
               System.out.println();
               System.out.println(
                   team2.getName() +
                   " completed Set " +
                   set + "!"
               );
           }
       }
   }
   private void removeSetFromGame(int setNumber) {
       for (Player player : players) {
           ArrayList<Card> setCards =
               player.getCardsFromSet(setNumber);
           for (Card card : setCards) {
               player.removeCard(card);
           }
       }
   }
   private int findNextPlayer(int currentPlayer) {
       int next =
           (currentPlayer + 1) % players.size();
       for (int i = 0; i < players.size(); i++) {
           if (players.get(next).numberOfCards() > 0) {
               return next;
           }
           next =
               (next + 1) % players.size();
       }
       return currentPlayer;
   }
   private int getIntegerInput() {
       while (!scanner.hasNextInt()) {
           System.out.println("Please enter a number.");
           scanner.next();
       }
       int value = scanner.nextInt();
       scanner.nextLine();
       return value;
   }
  
   private void pressEnter() {
       System.out.println();
       System.out.println();
       System.out.println();
       scanner.nextLine();
   }
   public ArrayList<Player> getPlayers() {
       return players;
   }
   public Team getTeam1() {
       return team1;
   }
   public Team getTeam2() {
       return team2;
   }
}




