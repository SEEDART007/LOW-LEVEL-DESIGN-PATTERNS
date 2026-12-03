package TICTACTOELLD;

public class Board {
    private Symbol[][] grid;
    private final int SIZE = 3;
    public Board(){
        grid = new Symbol[SIZE][SIZE];

        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
                grid[i][j]=Symbol.EMPTY;
            }
        }
    }
    public boolean makeMove(int row,int col,Symbol symbol){
        if(row<0 || row>=SIZE || col<0 || col >= SIZE){
            return false;
        }
        if(grid[row][col]!=Symbol.EMPTY){
            return false;
        }
        grid[row][col]=symbol;
        return true;
    }
    public boolean hasWon(Symbol symbol){
        for(int i=0;i<SIZE;i++){
            if(grid[i][0]==symbol&&grid[i][1]==symbol&&grid[i][2]==symbol){
                return true;
            }
        }
        for(int i=0;i<SIZE;i++){
            if(grid[0][i]==symbol&&grid[1][i]==symbol&&grid[2][i]==symbol){
                return true;
            }
        }
        if(grid[0][0]==symbol&&grid[1][1]==symbol&&grid[2][2]==symbol){
            return true;
        }

        if(grid[0][2]==symbol&&grid[1][1]==symbol&&grid[2][0]==symbol){
            return true;
        }

        return false;

    }
    public boolean isFull(){
        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
                if(grid[i][j]==Symbol.EMPTY){
                    return false;
                }
            }
        }
        return true;
    }
    public void display(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
