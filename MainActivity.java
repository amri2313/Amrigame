package com.example.cableconnect;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private String[] board = new String[9];
    private String currentPlayer = "X";
    private boolean gameActive = true;
    private TextView statusText;
    private Button[] buttons = new Button[9];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String playerName = getIntent().getStringExtra("playerName");
        String gameMode = getIntent().getStringExtra("gameMode");
        if (playerName == null) playerName = "Player";
        if (gameMode == null) gameMode = "local";

        statusText = findViewById(R.id.statusText);
        statusText.setText(playerName + " (" + (gameMode.equals("host") ? "Host" : "Joining") + ") - Player 1 (X) turn");

        // Initialize board
        for (int i = 0; i < 9; i++) {
            board[i] = "";
            final int index = i;
            buttons[i] = findViewById(getResources().getIdentifier("btn" + i, "id", getPackageName()));
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    makeMove(index);
                }
            });
        }

        Button resetBtn = findViewById(R.id.resetButton);
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });

        Toast.makeText(this, "Offline 2-player Tic-Tac-Toe\nShare phone or take turns", Toast.LENGTH_LONG).show();
    }

    private void makeMove(int index) {
        if (!gameActive || !board[index].equals("")) return;

        board[index] = currentPlayer;
        buttons[index].setText(currentPlayer);

        if (checkWinner()) {
            statusText.setText("Player " + (currentPlayer.equals("X") ? "1" : "2") + " wins!");
            gameActive = false;
            return;
        }

        if (isBoardFull()) {
            statusText.setText("Draw!");
            gameActive = false;
            return;
        }

        currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        statusText.setText("Player " + (currentPlayer.equals("X") ? "1" : "2") + " (" + currentPlayer + ") turn");
    }

    private boolean checkWinner() {
        int[][] wins = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for (int[] win : wins) {
            if (board[win[0]].equals(currentPlayer) && board[win[1]].equals(currentPlayer) && board[win[2]].equals(currentPlayer)) {
                return true;
            }
        }
        return false;
    }

    private boolean isBoardFull() {
        for (String cell : board) {
            if (cell.equals("")) return false;
        }
        return true;
    }

    private void resetGame() {
        for (int i = 0; i < 9; i++) {
            board[i] = "";
            buttons[i].setText("");
        }
        currentPlayer = "X";
        gameActive = true;
        statusText.setText("Player 1 (X) turn - Offline game");
    }
}
