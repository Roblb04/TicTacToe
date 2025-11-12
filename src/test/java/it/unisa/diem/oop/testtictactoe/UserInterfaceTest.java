/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.testtictactoe;

import it.unisa.diem.oop.tictactoe.Board;
import it.unisa.diem.oop.tictactoe.UserInterface;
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
public class UserInterfaceTest extends UserInterface {
    private int nextMove;
    private boolean resultShown=false;
    
    public void setNextMove(int m) {
        nextMove=m;
    }
    
    @Override
    public int askMove(Board b) {
        return nextMove;
    }
    
    public boolean isResultShown() {
        return resultShown;
    }
    
    public void clearResultShown() {
        resultShown=false;
    }
    
    @Override
    public void showResult(String message) {
        resultShown=true;
    }

   
    
}
