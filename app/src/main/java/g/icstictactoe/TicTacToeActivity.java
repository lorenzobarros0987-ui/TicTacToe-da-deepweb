package g.icstictactoe;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class TicTacToeActivity extends Activity {

    /*
     * Células:  0 1 2
     *           3 4 5
     *           6 7 8
     *
     * CÓDIGO 1 (tabuleiro final, em qualquer ordem de jogadas):
     *   X O X
     *   O X O
     *   X O X
     *   (ou o invertido, caso o O comece) -> abre a tela 1.
     *
     * CÓDIGO 2 (só funciona se a tela 1 já aconteceu uma vez - nível 1):
     *   contornar a borda a partir da esquerda e terminar no centro.
     *   -> abre a tela 2 na hora (sem espera) e, a partir de agora,
     *      este jogo normal passa a ser sempre vermelho e mudo.
     */
    private static final String PATTERN_A = "XOXOXOXOX";
    private static final String PATTERN_B = "OXOXOXOXO";
    private static final int[] RING_CW  = {3, 0, 1, 2, 5, 8, 7, 6, 4};
    private static final int[] RING_CCW = {3, 6, 7, 8, 5, 2, 1, 0, 4};

    private static final int[][] LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    private static final int[] IDS = {
            R.id.c0, R.id.c1, R.id.c2, R.id.c3, R.id.c4,
            R.id.c5, R.id.c6, R.id.c7, R.id.c8
    };

    private final Button[] cells = new Button[9];
    private final char[] board = new char[9];
    private final List<Integer> moves = new ArrayList<Integer>();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private TextView status;
    private boolean xTurn = true;
    private boolean over = false;
    private boolean red = false;   // nível 2 já alcançado: tudo vermelho e sem som, para sempre

    private SoundPool pool;
    private int soundId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        red = State.level(this) >= 2;
        status = (TextView) findViewById(R.id.status);

        if (!red) {
            AudioAttributes attrs = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build();
            pool = new SoundPool.Builder().setMaxStreams(2).setAudioAttributes(attrs).build();
            soundId = pool.load(this, R.raw.pushbutton, 1);
        }

        for (int i = 0; i < 9; i++) {
            final int index = i;
            cells[i] = (Button) findViewById(IDS[i]);
            cells[i].setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { onCell(index); }
            });
        }

        findViewById(R.id.playAgain).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { newGame(); }
        });
        findViewById(R.id.goBack).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });

        if (red) {
            View root = findViewById(android.R.id.content);
            Style.red(root);
            Style.silence(root);
        }

        newGame();
    }

    private void newGame() {
        for (int i = 0; i < 9; i++) {
            board[i] = 0;
            cells[i].setText("");
        }
        moves.clear();
        xTurn = true;
        over = false;
        status.setText(R.string.click_start);
    }

    private void onCell(int i) {
        if (over || board[i] != 0) return;

        board[i] = xTurn ? 'X' : 'O';
        cells[i].setText(String.valueOf(board[i]));
        moves.add(i);
        if (pool != null) pool.play(soundId, 1f, 1f, 1, 0, 1f);

        if (!red) {
            if (moves.size() == 9) {
                String s = new String(board);
                if (s.equals(PATTERN_A) || s.equals(PATTERN_B)) {
                    triggerScare1();
                    return;
                }
            }
            if (State.level(this) >= 1 && (matches(RING_CW) || matches(RING_CCW))) {
                triggerScare2();
                return;
            }
        }

        if (hasWon(board[i])) {
            over = true;
            status.setText(board[i] == 'X' ? R.string.win_x : R.string.win_o);
        } else if (moves.size() == 9) {
            over = true;
            status.setText(R.string.draw);
        } else {
            xTurn = !xTurn;
            status.setText(xTurn ? R.string.turn_x : R.string.turn_o);
        }
    }

    private void triggerScare1() {
        over = true;
        status.setText(hasWon('X') ? R.string.win_x : R.string.win_o);
        State.setStage(this, 1);
        State.unlock(this, 1);
        handler.postDelayed(new Runnable() {
            @Override public void run() {
                startActivity(new Intent(TicTacToeActivity.this, ScareActivity.class));
                finishAffinity();
            }
        }, 900);
    }

    private void triggerScare2() {
        over = true;
        status.setText(R.string.win_x);
        State.setStage(this, 2);
        State.unlock(this, 2);
        handler.postDelayed(new Runnable() {
            @Override public void run() {
                startActivity(new Intent(TicTacToeActivity.this, Scare2Activity.class));
                finishAffinity();
            }
        }, 900);
    }

    private boolean matches(int[] sequence) {
        if (moves.size() != 9) return false;   // evita IndexOutOfBounds com toques parciais
        for (int k = 0; k < 9; k++) {
            if (moves.get(k) != sequence[k]) return false;
        }
        return true;
    }

    private boolean hasWon(char p) {
        for (int[] l : LINES) {
            if (board[l[0]] == p && board[l[1]] == p && board[l[2]] == p) return true;
        }
        return false;
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        if (pool != null) pool.release();
        super.onDestroy();
    }
}
