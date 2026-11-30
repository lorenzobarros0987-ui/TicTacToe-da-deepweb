package g.icstictactoe;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

public class Scare2Activity extends Activity {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable openRedGame = new Runnable() {
        @Override public void run() {
            State.setStage(Scare2Activity.this, 2);
            startActivity(new Intent(Scare2Activity.this, TicTacToeActivity.class));
            finishAffinity();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scare2);
        Style.silence(findViewById(android.R.id.content));
        findViewById(R.id.goBack).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.postDelayed(openRedGame, 30000);
    }

    @Override
    protected void onPause() {
        handler.removeCallbacks(openRedGame);
        super.onPause();
    }
}
