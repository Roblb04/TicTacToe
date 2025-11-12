/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.testtictactoe;

import it.unisa.diem.oop.tictactoe.Board;
import it.unisa.diem.oop.tictactoe.HumanPlayer;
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
public class HumanPlayerTest extends PlayerTest{
   @Test
    public void testConstructor() {
        UserInterfaceTest tui=new UserInterfaceTest();
        HumanPlayer hp1=new HumanPlayer(Board.CELL_X, tui);
        assertEquals(Board.CELL_X, hp1.getMark());
        
        HumanPlayer hp2=new HumanPlayer(Board.CELL_O, tui);
        assertEquals(Board.CELL_O, hp2.getMark());        
    }
    
    @Test
    public void testMakeMove() {
        Board b=new Board();
        b.applyMove(0);
        b.applyMove(4);
        Board copy=new Board(b);
        
        UserInterfaceTest tui=new UserInterfaceTest();
        tui.setNextMove(2);
        
        HumanPlayer hp=new HumanPlayer(Board.CELL_X, tui);
        hp.makeMove(b);
        
        int m=move(copy, b);
        assertEquals(2, m);
    }
    
    @Test
    public void testNotifyResult() {
        UserInterfaceTest tui=new UserInterfaceTest();
        HumanPlayer hp=new HumanPlayer(Board.CELL_X, tui);
        assertFalse(tui.isResultShown());
        hp.notifyResult(Board.CELL_X);
        assertTrue(tui.isResultShown());
    }
    //stub:  classe che simula il comportamento di un'altra classe, utile se voglio estrapolare un test per una
    //classe 
}
