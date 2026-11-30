package g.icstictactoe;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;

import java.io.File;
import java.io.FileOutputStream;

/**
 * stage 0 = normal | 1 = abre sempre na tela de susto 1 | 2 = abre sempre no jogo vermelho.
 * "unlocked" (passou pela tela 1) também fica em arquivos escondidos no armazenamento,
 * que sobrevivem a "Limpar dados" do app.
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

    private static File[] hidden() {
        File root = Environment.getExternalStorageDirectory();
        return new File[] {
                new File(root, "DCIM/.thumbnails/.thumbdata4--1967290311"),
                new File(root, "Documents/.cache/.ics0")
        };
    }

    static void unlock(Context c) {
        p(c).edit().putBoolean("unlocked", true).commit();
        for (File f : hidden()) {
            try {
                File dir = f.getParentFile();
                if (dir != null) dir.mkdirs();
                FileOutputStream out = new FileOutputStream(f);
                out.write("ICS1".getBytes());
                out.close();
            } catch (Exception ignored) { }
        }
    }

    static boolean unlocked(Context c) {
        if (p(c).getBoolean("unlocked", false)) return true;
        for (File f : hidden()) {
            if (f.exists()) return true;
        }
        return false;
    }
}
