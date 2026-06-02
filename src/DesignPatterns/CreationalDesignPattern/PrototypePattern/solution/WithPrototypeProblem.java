package DesignPatterns.CreationalDesignPattern.PrototypePattern.solution;

public class WithPrototypeProblem {

    public static void main(String[] args) {
        GameBoard gameBoard = new GameBoard();
        gameBoard.addPiece(new GamePiece("Red",1));
        gameBoard.addPiece(new GamePiece("Blue",5));
        gameBoard.showBoardState();

        //Checkpoint this stat e
        GameBoard copiedBoard = gameBoard.clone();

        System.out.println("Copied Board : ");
        copiedBoard.showBoardState();
    }
}
