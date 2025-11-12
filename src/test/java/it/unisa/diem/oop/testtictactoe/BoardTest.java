/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.testtictactoe;
import it.unisa.diem.oop.tictactoe.*;
import static it.unisa.diem.oop.tictactoe.Board.CELL_NONE;
import static it.unisa.diem.oop.tictactoe.Board.CELL_X;
import static it.unisa.diem.oop.tictactoe.Board.SIZE;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author 177748
 */
public class BoardTest {
    
  private Board board;   //= new Board();
    
    @BeforeEach
    public void setUp() {
        //System.out.println("<<< setUp eseguito");
        board=new Board();
    }
    
    /*public void setBoard(Board board){
         this.board = board;
    }*/
    /*public BoardTest(Board board){
       this.board = board;
    }*/
    
    @Test
    public void testConstructor() {
        //setUp();//this.setBoard(new Board());
        //board = new Board();
        for(int i=0; i<Board.SIZE; i++)
            assertEquals(Board.CELL_NONE, board.getCellContent(i));
        assertEquals(Board.CELL_X, board.getNextMark());
    }
    
    @Test
    public void testCopyConstructor() {
        //setUp();
        //board = new Board();
        board.applyMove(0);
        board.applyMove(1);
        board.applyMove(4);
        Board copy=new Board(board);
        for(int i=0; i<Board.SIZE; i++){
            assertEquals(board.getCellContent(i),copy.getCellContent(i));
        }
        assertEquals(board.getNextMark(), copy.getNextMark());
    }

    @Test
    public void testGetNextMark() {
        //setUp();
        //board = new Board();
        board.applyMove(0);
        board.applyMove(1);
        board.applyMove(4);
        
        assertEquals(Board.CELL_O, board.getNextMark());
        
        board.applyMove(8);
        assertEquals(Board.CELL_X, board.getNextMark());        
    }
    
    @Test
    public void testGetCellContent() {
        //setUp();
        //board = new Board();
        board.applyMove(0);
        board.applyMove(1);
        board.applyMove(4);
        
        assertEquals(Board.CELL_X, 
                board.getCellContent(0));
        assertEquals(Board.CELL_O, 
                board.getCellContent(1));
        assertEquals(Board.CELL_NONE, 
                board.getCellContent(2));
        assertEquals(Board.CELL_NONE, 
                board.getCellContent(3));
        assertEquals(Board.CELL_X, 
                board.getCellContent(4));
        for(int i=5; i<Board.SIZE; i++)
            assertEquals(Board.CELL_NONE, 
                board.getCellContent(i));
    }
    
    @Test
    public void testIsValidMove() {
        //setUp();
        //board = new Board();
        board.applyMove(0);
        board.applyMove(4);
        assertTrue(board.isValidMove(2));
        assertFalse(board.isValidMove(4));
    }
    
    @Test
    public void testIsEnded1() {
        //setUp();
        //board = new Board();
        board.applyMove(0);
        board.applyMove(4);
        assertFalse(board.isEnded());
    }
    
    @Test
    public void testIsEnded2() {
        //setUp();
        //board = new Board();
        board.applyMove(0);
        board.applyMove(1);
        board.applyMove(2);
        board.applyMove(4);
        board.applyMove(3);
        board.applyMove(6);
        board.applyMove(5);
        board.applyMove(8);
        board.applyMove(7);
        assertTrue(board.isEnded());
        assertEquals(Board.CELL_NONE, 
                board.getWinner());
    }
    
    @Test
    public void testIsEnded3() {
        //setUp();
        //board = new Board();
        board.applyMove(2);
        board.applyMove(0);
        board.applyMove(6);
        board.applyMove(8);
        board.applyMove(4);

        assertTrue(board.isEnded());
        assertEquals(Board.CELL_X, 
                board.getWinner());
    }

    @Test
    public void testIsEnded4() {
        //setUp();
        //board = new Board ();
        board.applyMove(2);
        board.applyMove(0);
        board.applyMove(7);
        board.applyMove(6);
        board.applyMove(1);
        board.applyMove(3);

        assertTrue(board.isEnded());
        assertEquals(Board.CELL_O, 
                board.getWinner());
    }

    @Test
    public void testGetOpponentMark() {
        assertEquals(Board.CELL_O,
                Board.getOpponentMark(Board.CELL_X));
        assertEquals(Board.CELL_X,
                Board.getOpponentMark(Board.CELL_O));
        
    }

    

    
}
