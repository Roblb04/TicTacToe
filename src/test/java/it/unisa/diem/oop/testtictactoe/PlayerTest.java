/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.testtictactoe;

import it.unisa.diem.oop.tictactoe.Board;
import it.unisa.diem.oop.tictactoe.Player;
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
public class PlayerTest {
     public int move(Board a, Board b) {
        int mark = a.getNextMark();
        int m = -1;
        int differences = 0;
        for (int i = 0; i < Board.SIZE; i++) {
            int ca = a.getCellContent(i);
            int cb = b.getCellContent(i);
            if (ca == Board.CELL_NONE && cb == mark) {
                m = i;
            }
            if (ca != cb) {
                differences++;
            }
        }
        if (differences == 1) {
            return m;
        } else {
            return -1;
        }
    }
    
}

    

