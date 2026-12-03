package TICTACTOELLD;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Alice", Symbol.X);
        Player p2 = new Player("Bob", Symbol.O);

        Game game = new Game(p1, p2);

        game.playMove(0, 0);
        game.playMove(1, 0);

        game.playMove(0, 1);
        game.playMove(1, 1);

        game.playMove(0, 2);
    }
}
