package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.R;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w6b {
    public static void a(@NonNull View view, @NonNull b7b b7bVar) {
        hl9 hl9Var = (hl9) view.getTag(R.id.tag_unhandled_key_listeners);
        if (hl9Var == null) {
            hl9Var = new hl9(0);
            view.setTag(R.id.tag_unhandled_key_listeners, hl9Var);
        }
        Objects.requireNonNull(b7bVar);
        View.OnUnhandledKeyEventListener v6bVar = new v6b();
        hl9Var.put(b7bVar, v6bVar);
        view.addOnUnhandledKeyEventListener(v6bVar);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(@NonNull View view, @NonNull b7b b7bVar) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        hl9 hl9Var = (hl9) view.getTag(R.id.tag_unhandled_key_listeners);
        if (hl9Var == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) hl9Var.get(b7bVar)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i2) {
        return (T) view.requireViewById(i2);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, da0 da0Var) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
