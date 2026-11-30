package g.icstictactoe;

import android.Manifest;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends Activity {

    // Só a primeira é usada de verdade (armazenamento). O resto é só para assustar.
    private static final String[] PERMS = {
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.CAMERA,
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.READ_SMS,
            Manifest.permission.SEND_SMS,
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.READ_CALL_LOG,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.READ_CALENDAR
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Nível 3 alcançado: o app simplesmente não abre mais, ponto final.
        if (State.level(this) >= 3) {
            finish();
            return;
        }

        int stage = State.stage(this);
        if (stage == 1) {
            startActivity(new Intent(this, ScareActivity.class));
            finish();
            return;
        }
        if (stage == 2) {
            startActivity(new Intent(this, Scare2Activity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        findViewById(R.id.play).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, TicTacToeActivity.class));
            }
        });
        findViewById(R.id.about).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AboutActivity.class));
            }
        });
        findViewById(R.id.rate).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://play.google.com/store/apps/details?id=g.icstictactoe")));
                } catch (ActivityNotFoundException ignored) { }
            }
        });
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });

        if (Build.VERSION.SDK_INT >= 23 && !State.asked(this)) {
            State.setAsked(this);
            requestPermissions(PERMS, 1);
        }
    }
}
