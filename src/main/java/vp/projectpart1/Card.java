package vp.projectpart1;

public class Card {

	private int rank;
	private int suit;
	private int index;

	public Card(int rank, int suit, int index) {
		// TODO - implement Card.Card
		this.rank = rank;
                this.suit = suit;
                this.index = index;
	}
        
        @Override
	public String toString() {
		String desc ="r=" + rank+" s="+suit;
		return desc;
	}

        public int getRank(){
            return this.rank;
        }
        
        public int getSuit(){
            return this.suit;
        }
}