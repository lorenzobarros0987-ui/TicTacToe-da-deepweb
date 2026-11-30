package g.icstictactoe;

import android.app.Activity;
import android.os.Bundle;

/** Tela 2: aviso para não continuar. Nada clicável, sem voltar. */
public class Scare2Activity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scare2);
        Style.silence(findViewById(android.R.id.content));
    }

    @Override
    public void onBackPressed() {
        // sem saída
    }
}
