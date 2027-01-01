package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.drawee.generic.RoundingParams$RoundingMethod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ewb {
    public static final ColorDrawable a = new ColorDrawable(0);

    public static Drawable a(Drawable drawable, g19 g19Var, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint = bitmapDrawable.getPaint();
            g19Var.getClass();
            t09 t09Var = new t09(resources, bitmap, paint);
            b(t09Var, g19Var);
            return t09Var;
        }
        if (drawable instanceof NinePatchDrawable) {
            f19 f19Var = new f19((NinePatchDrawable) drawable);
            b(f19Var, g19Var);
            return f19Var;
        }
        if (!(drawable instanceof ColorDrawable)) {
            xi3.p("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        u09 u09Var = new u09(((ColorDrawable) drawable).getColor());
        b(u09Var, g19Var);
        return u09Var;
    }

    public static void b(r09 r09Var, g19 g19Var) {
        r09Var.a(g19Var.b);
        r09Var.t(g19Var.c);
        r09Var.c(g19Var.e, g19Var.f);
        r09Var.e(g19Var.g);
        r09Var.s();
        r09Var.g(g19Var.f2823h);
        r09Var.h();
    }

    public static Drawable c(Drawable drawable, g19 g19Var, Resources resources) {
        try {
            w34.y();
            if (drawable != null && g19Var != null && g19Var.a == RoundingParams$RoundingMethod.BITMAP_ONLY) {
                if (!(drawable instanceof zx3)) {
                    return a(drawable, g19Var, resources);
                }
                s03 s03Var = (zx3) drawable;
                while (true) {
                    Object drawable2 = s03Var.getDrawable();
                    if (drawable2 == s03Var || !(drawable2 instanceof s03)) {
                        break;
                        break;
                    }
                    s03Var = (s03) drawable2;
                }
                s03Var.m(a(s03Var.m(a), g19Var, resources));
                return drawable;
            }
            return drawable;
        } finally {
            w34.y();
        }
    }

    public static Drawable d(Drawable drawable, g19 g19Var) {
        try {
            w34.y();
            if (drawable != null && g19Var != null && g19Var.a == RoundingParams$RoundingMethod.OVERLAY_COLOR) {
                c19 c19Var = new c19(drawable);
                b(c19Var, g19Var);
                c19Var.l = g19Var.d;
                c19Var.invalidateSelf();
                return c19Var;
            }
            return drawable;
        } finally {
            w34.y();
        }
    }

    public static Drawable e(Drawable drawable, d69 d69Var) {
        w34.y();
        if (drawable == null || d69Var == null) {
            w34.y();
            return drawable;
        }
        z59 z59Var = new z59(drawable, d69Var);
        w34.y();
        return z59Var;
    }
}
