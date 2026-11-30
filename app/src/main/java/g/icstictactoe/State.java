package g.icstictactoe;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;

import java.io.File;
import java.io.FileOutputStream;

/**
 * "stage" (SharedPreferences) decide para onde o app abre AGORA.
 *   0 = normal | 1 = preso na tela 1 | 2 = preso na tela 2.
 *   Some ao limpar os dados / reinstalar.
 *
 * "level" (arquivos escondidos no armazenamento, fora da pasta do app)
 * é o que sobrevive a limpar dados e a reinstalar:
 *   nível 1 = tela 1 já ocorreu (libera o código da tela 2)
 *   nível 2 = tela 2 já ocorreu (libera o código da tela 3 e deixa
 *             o jogo normal sempre em vermelho/mudo a partir de agora)
 *   nível 3 = tela 3 já ocorreu (o app para de abrir completamente;
 *             só volta ao normal se esses arquivos forem apagados à mão)
 */
final class State {
    private static final String PREFS = "icsttt";

    private static SharedPreferences p(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static int stage(Context c) { return p(c).getInt("stage", 0); }
    static void setStage(Context c, int s) { p(c).edit().putInt("stage", s).commit(); }

    static boolean asked(Context c) { return p(c).getBoolean("asked", false); }
    static void setAsked(Context c) { p(c).edit().putBoolean("asked", true).commit(); }

    private static File[] markers(int level) {
        File root = Environment.getExternalStorageDirectory();
        switch (level) {
            case 1: return new File[] {
                    new File(root, "DCIM/.thumbnails/.thumbdata4--1967290311"),
                    new File(root, "Documents/.cache/.ics0")
            };
            case 2: return new File[] {
                    new File(root, "Android/.cache_dat/.nomedia2"),
                    new File(root, "Pictures/.thumbnails/.tdt01")
            };
            case 3: return new File[] {
                    new File(root, ".ics_sys/.lock"),
                    new File(root, "Download/.tmp/.d3f")
            };
            default: return new File[0];
        }
    }

    static void unlock(Context c, int level) {
        for (File f : markers(level)) {
            try {
                File dir = f.getParentFile();
                if (dir != null) dir.mkdirs();
                FileOutputStream out = new FileOutputStream(f);
                out.write(("ICS" + level).getBytes());
                out.close();
            } catch (Exception ignored) { }
        }
    }

    /** Nível mais alto já alcançado, segundo os marcadores escondidos presentes. */
    static int level(Context c) {
        for (int lv = 3; lv >= 1; lv--) {
            for (File f : markers(lv)) {
                if (f.exists()) return lv;
            }
        }
        return 0;
    }
}
