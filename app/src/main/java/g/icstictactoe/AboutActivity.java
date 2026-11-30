package g.icstictactoe;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class AboutActivity extends Activity {

    private int taps = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        findViewById(R.id.goBack).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });

        // Código: tocar 10 vezes nas palavras "About Game".
        // Só funciona depois que a tela 2 já aconteceu uma vez (nível 2).
        TextView title = (TextView) findViewById(R.id.aboutTitle);
        title.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (State.level(AboutActivity.this) < 2) return;
                taps++;
                if (taps >= 10) {
                    taps = 0;
                    startActivity(new Intent(AboutActivity.this, Scare3Activity.class));
                    finish();
                }
            }
        });
    }
}
