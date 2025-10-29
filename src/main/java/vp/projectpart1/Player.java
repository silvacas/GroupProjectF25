package vp.projectpart1;
import java.util.ArrayList;

public class Player {

    private String name;
    private ArrayList<Card> hand;
    private int score = 0;
    private boolean won = false;

    public Player(String name, int score) {
        this.hand = new ArrayList<Card>();
        this.name = name;
        this.score = score;
    }
    
    public int theScore() {
        return this.score;
    }

    public boolean matchCard(Deck d) {
        Card c;
        int i;
        Card top = d.getTopCard();
        for (i =0; i< this.hand.size(); i++) {
            c = this.hand.get(i);
            if (c.getRank() == top.getRank() || c.getSuit() == top.getSuit()) {   
                hand.remove(c);
                d.discardCard(c);
                System.out.println("Match: "+c.toString()+ ", "+top.toString());
                return true;
            }
        }
        return false;
    }
    
    public void turn(Deck d) {
        boolean found;
        int drawTry = 0;
        found = this.matchCard(d);
        while(found == false && drawTry < 4){
            hand.add(d.draw());
            found = this.matchCard(d);
            drawTry++;
        }
        if(this.hand.size()<= 0){
            this.won = true;
        }
    }
    
    public boolean checkWon(){
        return this.won;
    }
    
    public void addCard(Card c){
        this.hand.add(c);
    }
    
    @Override
    public String toString() {
        return "Player: "+ name;
    }

}