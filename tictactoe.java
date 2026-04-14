import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener
{

    JButton[] buttons = new JButton[9];
    String[] board = new String[9];
    boolean isOTurn = true;
    JLabel status;

    public TicTacToe()
	{
        setTitle("Tic Tac Toe");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        status = new JLabel("Player O's Turn", JLabel.CENTER);
        status.setFont(new Font("Arial", Font.BOLD, 20));
        add(status, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        add(panel, BorderLayout.CENTER);

        JButton reset = new JButton("Reset Game");
        reset.setFont(new Font("Arial", Font.BOLD, 16));
        reset.addActionListener(e -> resetGame());
        add(reset, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();
        int index = -1;

        for (int i = 0; i < 9; i++) {
            if (buttons[i] == clicked) {
                index = i;
                break;
            }
        }

        if (board[index] != null) return;

        if (isOTurn) 
		{
            clicked.setText("O");
            board[index] = "O";
            status.setText("Player X's Turn");
        }
		else 
		{
            clicked.setText("X");
            board[index] = "X";
            status.setText("Player O's Turn");
        }

        isOTurn = !isOTurn;

        if (checkWinner()) 
		{
            return;
        }

        if (isDraw()) 
		{
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        }
    }

    private boolean checkWinner() 
	{
        int[][] winPatterns = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };

        for (int[] pattern : winPatterns) {
            String a = board[pattern[0]];
            String b = board[pattern[1]];
            String c = board[pattern[2]];

            if (a != null && a.equals(b) && b.equals(c)) {
                JOptionPane.showMessageDialog(this, "Player " + a + " Wins!");
                resetGame();
                return true;
            }
        }
        return false;
    }

    private boolean isDraw() {
        for (String cell : board) {
            if (cell == null) return false;
        }
        return true;
    }

    private void resetGame() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            board[i] = null;
        }
        isOTurn = true;
        status.setText("Player O's Turn");
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}