package g.icstictactoe;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import java.util.Random;

public class ScareActivity extends Activity {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();
    private View flash;
    private Runnable showFlash;
    private Runnable hideFlash;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scare);
        Style.silence(findViewById(android.R.id.content));

        flash = findViewById(R.id.flash);

        showFlash = new Runnable() {
            @Override public void run() {
                flash.setVisibility(View.VISIBLE);
                handler.postDelayed(hideFlash, 110);
            }
        };
        hideFlash = new Runnable() {
            @Override public void run() {
                flash.setVisibility(View.GONE);
                handler.postDelayed(showFlash, 6000 + random.nextInt(5000));
            }
        };

    }

    @Override
    public void onBackPressed() {
        // Sem saída: o botão voltar do Android não faz nada nesta tela
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.postDelayed(showFlash, 3000);
    }

    @Override
    protected void onPause() {
        handler.removeCallbacksAndMessages(null);
        flash.setVisibility(View.GONE);
        super.onPause();
    }
}
