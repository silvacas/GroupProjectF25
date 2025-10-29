package vp.projectpart1;
import java.util.ArrayList;
import java.util.Random;

public class Deck {

	private ArrayList<Card> cards;
	private int numCards;
	private Card topCard;

	public Deck() {
            ArrayList<Card> cs = new ArrayList<Card>();
            this.cards = cs;
            this.numCards = 0;
	}
        
        public void fillDeck(){
            int r, s;
            int i = 0;
            for (s=1;s<5;s++){
                for (r=1;r<14;r++){
                    Card card = new Card(r,s,i);
                    this.cards.add(card);
                    i++;
                }
            }
            if (!this.cards.isEmpty()){
                this.numCards = this.cards.size();
                //System.out.print("Deck No. Cards: "+this.numCards);
            }
        }

	public void shuffle() {
            Random rand = new Random();
            int i, j;
            for(i=0; i<this.cards.size(); i++){
                j = rand.nextInt(i+1);
                Card temp = this.cards.get(i);
                this.cards.set(i, this.cards.get(j));
                this.cards.set(j, temp);
            }
	}
        
        public void discardCard(Card card){
            this.cards.add(card);
            this.topCard = card;
        }

	public Card draw() {
            Card card = this.cards.remove(0);
            this.topCard = this.cards.get(0);
            if (card != null) {
                System.out.println("Draw: "+card.toString());
            }
            return card;
	}
        
        public Card getTopCard(){
            return this.topCard;
        }
        
        public boolean isEmpty(){
            return this.cards.isEmpty();
        }
        
}