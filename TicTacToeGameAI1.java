import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGameAI1 extends JFrame implements ActionListener {
    JButton[][] buttons = new JButton[3][3];
    boolean playerXTurn = true;

    public TicTacToeGameAI1(){
      setTitle("TicTacToeGAME");
      setSize(500,500);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLayout(new GridLayout(3,3));

      for(int i=0; i<3; i++){
        for(int j=0; j<3; j++){
            buttons[i][j] = new JButton();
            buttons[i][j].setFont(new Font("Arial",Font.BOLD,70));
            buttons[i][j].addActionListener(this);
            add(buttons [i][j]);
        }
        setVisible(true);
      }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");

        JButton clicked = (JButton) e.getSource();

        if(!playerXTurn || !clicked.getText().equals("")){
            return ;
        }

        setTitle("Player's Move - X");
        clicked.setText("X");
        clicked.setEnabled(false);

        if(checkWin()){
            JOptionPane.showMessageDialog(this,"X Wins!");
            reset();
            return;
        }
        else if(checkLose()){
            JOptionPane.showMessageDialog(this,"Draw!");
            reset();
            return;
        }
        playerXTurn = false;
        setTitle("AI's Move - O");
        aiMove();
        

    }
    void aiMove(){
        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1;
        int bestColumn = -1;

        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(buttons[i][j].getText().equals("")){
                    buttons[i][j].setText("O");//Temporarily set AI's Move
                    int score = minimax(false);
                    buttons[i][j].setText("");

                    if(score > bestScore){
                        bestScore = score;
                        bestRow = i;
                        bestColumn = j;
                    }
                }
            }
        }

        buttons[bestRow][bestColumn].setText("O");
        buttons[bestRow][bestColumn].setEnabled(false);

        //checking the Winning and Losing Condition........
        if(checkWin()){
            JOptionPane.showMessageDialog(this, "O Win's!");
            reset();
            return;
        }
        if(checkLose()){
            JOptionPane.showMessageDialog(this,"Draw !");
            reset();
            return;
        }

        setTitle("Player's Move - X");
        playerXTurn = true;
        
    }

    int minimax(boolean isMaximizing){
        int score = evaluateBoard();

        if(score == 10 || score == -10 || checkLose())
        {
            return score;
        }

        //AI turn is Maximize it's score
        if(isMaximizing){
            int bestScore = Integer.MIN_VALUE;
            for(int i=0; i<3; i++){
                for(int j=0; j<3; j++){
                    if(buttons[i][j].getText().equals("")){
                        buttons[i][j].setText("O");
                        bestScore = Math.max(bestScore, minimax(false));
                        buttons[i][j].setText("");
                    }
                }
            }
            return bestScore;
        }
        else{
            int bestScore = Integer.MAX_VALUE;
            for(int i=0; i<3; i++){
                for(int j=0; j<3; j++){
                    if(buttons[i][j].getText().equals("")){
                        buttons[i][j].setText("X");
                        bestScore = Math.min(bestScore, minimax(true));
                        buttons[i][j].setText("");
                    }
                }
            }
            return bestScore;
        }

    }
    int evaluateBoard(){

        //for Rows
        for(int i=0; i<3; i++){
            if(buttons[i][0].getText().equals(buttons[i][1].getText())&&
               buttons[i][1].getText().equals(buttons[i][2].getText()))
            {
                if(buttons[i][0].getText().equals("O")) return 10;
                if(buttons[i][0].getText().equals("X")) return -10;
            }

        }

        //For Columns
        for(int j=0; j<3; j++){
            if(buttons[0][j].getText().equals(buttons[1][j].getText())&&
               buttons[1][j].getText().equals(buttons[2][j].getText()))
            {
                if(buttons[0][j].getText().equals("O")) return 10;
                if(buttons[0][j].getText().equals("X")) return -10;
            }
        }

            //For Diagonal-1(left-Right)
            if(buttons[0][0].getText().equals(buttons[1][1].getText())&&
               buttons[1][1].getText().equals(buttons[2][2].getText()))
            {
                if(buttons[0][0].getText().equals("O")) return 10;
                if(buttons[0][0].getText().equals("X")) return -10;
            }

            //For Diagonal-2(Right-Left)
            if(buttons[0][2].getText().equals(buttons[1][1].getText())&&
               buttons[1][1].getText().equals(buttons[2][0].getText()))
            {
                if(buttons[0][2].getText().equals("O")) return 10;
                if(buttons[0][2].getText().equals("X")) return -10;
            }



        return 0;//Indicating we found no winner yet!
    }
    boolean checkWin(){
        return( evaluateBoard() == 10 || evaluateBoard() == -10);
    }

    // boolean checkWin(){
    //     String symbol = playerXTurn ? "X":"O";

    //     for(int i=0; i<3; i++){
    //         if(buttons[i][0].getText().equals(symbol)&&
    //            buttons[i][1].getText().equals(symbol)&&
    //            buttons[i][2].getText().equals(symbol))
    //            {
    //            return true;
    //            }
    //         }

        
    //     for(int j=0; j<3; j++){
    //         if(buttons[0][j].getText().equals(symbol)&&
    //            buttons[1][j].getText().equals(symbol)&&
    //            buttons[2][j].getText().equals(symbol)){
    //            return true;
    //            }
    //         }

        
    //     if(buttons[0][0].getText().equals(symbol)&&
    //        buttons[1][1].getText().equals(symbol)&&
    //        buttons[2][2].getText().equals(symbol)){
    //        return true;
    //        }

        
    //     if(buttons[0][2].getText().equals(symbol)&&
    //        buttons[1][1].getText().equals(symbol)&&
    //        buttons[2][0].getText().equals(symbol))
    //        {
    //        return true;
    //        }

           
    //     return false;   
        
    //     }
    
    boolean checkLose(){
        for(JButton[] row : buttons){
            for(JButton b : row){
                if(b.getText().equals(""))return false;
            }
            
        }
        return true;

    }
    void reset(){
        playerXTurn = true;
        for(JButton[] row : buttons){
            for(JButton b : row){
                b.setText("");
                b.setEnabled(true);
            }
        }
    }

    public static void main(String[] args){
        new TicTacToeGameAI1();
    }
}
