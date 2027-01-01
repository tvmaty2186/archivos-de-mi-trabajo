package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bfb {
    public static final hfb a;
    public static final u31 b;
    public static final u31 c;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new ifb(25);
        } else {
            a = new hfb(25);
        }
        b = new u31("translationAlpha", 18, Float.class);
        c = new u31("clipBounds", 19, Rect.class);
    }

    public static void a(View view, int i2, int i3, int i4, int i5) {
        a.c0(view, i2, i3, i4, i5);
    }

    public static void b(View view, float f) {
        a.V(view, f);
    }

    public static void c(View view, int i2) {
        a.d0(view, i2);
    }
}
