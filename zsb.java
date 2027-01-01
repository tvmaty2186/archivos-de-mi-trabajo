package defpackage;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zsb extends ctb {
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f4767h = false;
    public WindowInsets c;
    public wy4 d;

    public zsb() {
        this.c = i();
    }

    @Nullable
    private static WindowInsets i() {
        if (!f) {
            try {
                e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f4767h) {
            try {
                g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f4767h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    @Override // defpackage.ctb
    @NonNull
    public ktb b() {
        a();
        ktb ktbVarH = ktb.h(this.c, null);
        wy4[] wy4VarArr = this.b;
        itb itbVar = ktbVarH.a;
        itbVar.q(wy4VarArr);
        itbVar.s(this.d);
        return ktbVarH;
    }

    @Override // defpackage.ctb
    public void e(@Nullable wy4 wy4Var) {
        this.d = wy4Var;
    }

    @Override // defpackage.ctb
    public void g(@NonNull wy4 wy4Var) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(wy4Var.a, wy4Var.b, wy4Var.c, wy4Var.d);
        }
    }

    public zsb(@NonNull ktb ktbVar) {
        super(ktbVar);
        this.c = ktbVar.g();
    }
}
