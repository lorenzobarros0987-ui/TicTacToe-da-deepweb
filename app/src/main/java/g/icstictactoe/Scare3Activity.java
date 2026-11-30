package g.icstictactoe;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

/**
 * Tela 3: "It's behind you." -> (5s) "Are you looking for me?" ->
 * (5s) "Because I'm already inside your device." -> (3s) o app fecha.
 * A partir daqui o app não abre mais (nível 3), em nenhuma reinstalação,
 * a não ser que os arquivos escondidos sejam apagados manualmente.
 */
public class Scare3Activity extends Activity {

    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scare3);
        Style.silence(findViewById(android.R.id.content));

        // Trava o bloqueio permanente já no início da sequência.
        State.unlock(this, 3);

        final TextView line = (TextView) findViewById(R.id.scareLine);

        handler.postDelayed(new Runnable() {
            @Override public void run() { line.setText(R.string.scare3_line2); }
        }, 5000);

        handler.postDelayed(new Runnable() {
            @Override public void run() { line.setText(R.string.scare3_line3); }
        }, 10000);

        handler.postDelayed(new Runnable() {
            @Override public void run() {
                finishAffinity();
                android.os.Process.killProcess(android.os.Process.myPid());
            }
        }, 13000);
    }

    @Override
    public void onBackPressed() {
        // sem saída
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
