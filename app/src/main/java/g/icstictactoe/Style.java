package g.icstictactoe;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

final class Style {
    static void red(View v) {
        if (v instanceof TextView) ((TextView) v).setTextColor(Color.RED);
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) red(g.getChildAt(i));
        }
    }

    static void silence(View v) {
        v.setSoundEffectsEnabled(false);
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) silence(g.getChildAt(i));
        }
    }
}
