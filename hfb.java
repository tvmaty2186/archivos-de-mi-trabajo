package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class hfb extends l55 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f2936i = true;
    public static boolean j = true;
    public static boolean k = true;
    public static boolean l = true;
    public static boolean m = true;

    public void b0(View view, Matrix matrix) {
        if (f2936i) {
            try {
                efb.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f2936i = false;
            }
        }
    }

    public void c0(View view, int i2, int i3, int i4, int i5) {
        if (l) {
            try {
                ffb.a(view, i2, i3, i4, i5);
            } catch (NoSuchMethodError unused) {
                l = false;
            }
        }
    }

    public void d0(View view, int i2) {
        if (Build.VERSION.SDK_INT != 28) {
            if (m) {
                try {
                    gfb.a(view, i2);
                    return;
                } catch (NoSuchMethodError unused) {
                    m = false;
                    return;
                }
            }
            return;
        }
        if (!l55.f3542h) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                l55.g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            l55.f3542h = true;
        }
        Field field = l55.g;
        if (field != null) {
            try {
                l55.g.setInt(view, (field.getInt(view) & (-13)) | i2);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void e0(View view, Matrix matrix) {
        if (j) {
            try {
                efb.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                j = false;
            }
        }
    }

    public void f0(View view, Matrix matrix) {
        if (k) {
            try {
                efb.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                k = false;
            }
        }
    }
}
