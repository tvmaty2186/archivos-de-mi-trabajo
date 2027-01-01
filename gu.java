package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gu {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gu c;
    public rw8 a;

    public static synchronized gu a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i2, PorterDuff.Mode mode) {
        return rw8.e(i2, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            gu guVar = new gu();
            c = guVar;
            guVar.a = rw8.b();
            rw8 rw8Var = c.a;
            tr trVar = new tr();
            synchronized (rw8Var) {
                rw8Var.e = trVar;
            }
        }
    }

    public static void e(Drawable drawable, zda zdaVar, int[] iArr) {
        PorterDuff.Mode mode = rw8.f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = zdaVar.b;
            if (!z && !zdaVar.a) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterE = null;
            ColorStateList colorStateList = z ? (ColorStateList) zdaVar.c : null;
            PorterDuff.Mode mode2 = zdaVar.a ? (PorterDuff.Mode) zdaVar.d : rw8.f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterE = rw8.e(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterE);
        }
    }

    public final synchronized Drawable b(Context context, int i2) {
        return this.a.c(context, i2);
    }
}
