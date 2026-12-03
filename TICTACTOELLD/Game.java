package TICTACTOELLD;

public class Game {
    private Board board;
    private Player[] players;
    private int currPlayer;
    private boolean gameOver;

    public Game(Player p1, Player p2){
        board = new Board();
        players = new Player[2];
        players[0] = p1;
        players[1] = p2;
        currPlayer=0;
        gameOver=false;
    }
    public void playMove(int row,int col){
        if(gameOver){
            System.out.println("game over");
            return;
        }
        Player player = players[currPlayer];
        boolean valid = board.makeMove(row,col,player.getSymbol());
        if(!valid){
            System.out.println("Invalid move");
            return;
        }
        board.display();
        if(board.hasWon(player.getSymbol())){
            System.out.println(player.getName()+" wins!!!");
            gameOver=true;
            return;
        }
        if(board.isFull()){
            System.out.println("Its a draw");
            gameOver=true;
            return;
        }
        currPlayer = (currPlayer + 1) % 2;
    }
}
