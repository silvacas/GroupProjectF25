package vp.projectpart1;

public class Game {

	private Deck mainDeck;
        private Deck discard;
	private Player[] players;
        private boolean isGoing = true;

	public Game() {
		// TODO - implement Game.Game
                this.players = new Player[4];
                players[0]=new Player("MJ", 0);
                players[1]=new Player("Amena", 0);
                players[2]=new Player("Bob", 0);
                players[3]=new Player("John", 0);
                
                this.discard = new Deck();
                
                this.mainDeck = new Deck();
                this.mainDeck.fillDeck();
                this.mainDeck.shuffle();
                System.out.println("### Game Set");
                	
	}
        
        public void fillHands(){
            int i, j;
            for (i=0;i<4;i++){
                System.out.println("# Fill Hand For:" + players[i].toString());
                for(j=0;j<8;j++){
                    players[i].addCard(this.mainDeck.draw());
                }
            }
        }

	public void startGame() {
            this.fillHands();
            System.out.println("### Now We Can Play!");
            int i =0;
            while (isGoing){
                for (i=0; i<4;i++){
                    System.out.println("# " +players[i].toString()+"'s Turn");
                    players[i].turn(this.mainDeck);
                    if(players[i].checkWon()){
                        isGoing = false;
                    }
                }
                i = 0;
            }
            this.playerWon();
	}

	public void playerWon() {
		System.out.println("GameOver");
	}

}