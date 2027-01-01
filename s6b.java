package defpackage;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s6b {
    @Nullable
    public static ktb a(@NonNull View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ktb ktbVarH = ktb.h(rootWindowInsets, null);
        itb itbVar = ktbVarH.a;
        itbVar.r(ktbVarH);
        itbVar.d(view.getRootView());
        return ktbVarH;
    }

    public static int b(@NonNull View view) {
        return view.getScrollIndicators();
    }

    public static void c(@NonNull View view, int i2) {
        view.setScrollIndicators(i2);
    }

    public static void d(@NonNull View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }
}
