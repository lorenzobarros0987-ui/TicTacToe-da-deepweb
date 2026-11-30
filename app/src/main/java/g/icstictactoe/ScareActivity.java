package g.icstictactoe;

import android.app.Activity;
import android.os.Bundle;

/** Tela 1: nada clicável, sem voltar. Preso aqui até limpar os dados / reinstalar. */
public class ScareActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scare);
        Style.silence(findViewById(android.R.id.content));
    }

    @Override
    public void onBackPressed() {
        // sem saída
    }
}
