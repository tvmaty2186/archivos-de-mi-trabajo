package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dtb extends itb {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f2643h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f2644i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public wy4[] d;
    public wy4 e;
    public ktb f;
    public wy4 g;

    public dtb(@NonNull ktb ktbVar, @NonNull WindowInsets windowInsets) {
        super(ktbVar);
        this.e = null;
        this.c = windowInsets;
    }

    @NonNull
    @SuppressLint({"WrongConstant"})
    private wy4 t(int i2, boolean z) {
        wy4 wy4VarA = wy4.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                wy4VarA = wy4.a(wy4VarA, u(i3, z));
            }
        }
        return wy4VarA;
    }

    private wy4 v() {
        ktb ktbVar = this.f;
        return ktbVar != null ? ktbVar.a.i() : wy4.e;
    }

    @Nullable
    private wy4 w(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            zg0.v("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!f2643h) {
            y();
        }
        Method method = f2644i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke != null) {
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return wy4.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void y() {
        try {
            f2644i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f2643h = true;
    }

    @Override // defpackage.itb
    public void d(@NonNull View view) {
        wy4 wy4VarW = w(view);
        if (wy4VarW == null) {
            wy4VarW = wy4.e;
        }
        z(wy4VarW);
    }

    @Override // defpackage.itb
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((dtb) obj).g);
        }
        return false;
    }

    @Override // defpackage.itb
    @NonNull
    public wy4 f(int i2) {
        return t(i2, false);
    }

    @Override // defpackage.itb
    @NonNull
    public wy4 g(int i2) {
        return t(i2, true);
    }

    @Override // defpackage.itb
    @NonNull
    public final wy4 k() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = wy4.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.itb
    @NonNull
    public ktb m(int i2, int i3, int i4, int i5) {
        ctb atbVar;
        ktb ktbVarH = ktb.h(this.c, null);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            atbVar = new btb(ktbVarH);
        } else {
            atbVar = i6 >= 29 ? new atb(ktbVarH) : new zsb(ktbVarH);
        }
        atbVar.g(ktb.e(k(), i2, i3, i4, i5));
        atbVar.e(ktb.e(i(), i2, i3, i4, i5));
        return atbVar.b();
    }

    @Override // defpackage.itb
    public boolean o() {
        return this.c.isRound();
    }

    @Override // defpackage.itb
    @SuppressLint({"WrongConstant"})
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !x(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.itb
    public void q(wy4[] wy4VarArr) {
        this.d = wy4VarArr;
    }

    @Override // defpackage.itb
    public void r(@Nullable ktb ktbVar) {
        this.f = ktbVar;
    }

    @NonNull
    public wy4 u(int i2, boolean z) {
        wy4 wy4VarI;
        int i3;
        if (i2 == 1) {
            return z ? wy4.b(0, Math.max(v().b, k().b), 0, 0) : wy4.b(0, k().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                wy4 wy4VarV = v();
                wy4 wy4VarI2 = i();
                return wy4.b(Math.max(wy4VarV.a, wy4VarI2.a), 0, Math.max(wy4VarV.c, wy4VarI2.c), Math.max(wy4VarV.d, wy4VarI2.d));
            }
            wy4 wy4VarK = k();
            ktb ktbVar = this.f;
            wy4VarI = ktbVar != null ? ktbVar.a.i() : null;
            int iMin = wy4VarK.d;
            if (wy4VarI != null) {
                iMin = Math.min(iMin, wy4VarI.d);
            }
            return wy4.b(wy4VarK.a, 0, wy4VarK.c, iMin);
        }
        wy4 wy4Var = wy4.e;
        if (i2 == 8) {
            wy4[] wy4VarArr = this.d;
            wy4VarI = wy4VarArr != null ? wy4VarArr[ki1.w(8)] : null;
            if (wy4VarI != null) {
                return wy4VarI;
            }
            wy4 wy4VarK2 = k();
            wy4 wy4VarV2 = v();
            int i4 = wy4VarK2.d;
            if (i4 > wy4VarV2.d) {
                return wy4.b(0, 0, 0, i4);
            }
            wy4 wy4Var2 = this.g;
            if (wy4Var2 != null && !wy4Var2.equals(wy4Var) && (i3 = this.g.d) > wy4VarV2.d) {
                return wy4.b(0, 0, 0, i3);
            }
        } else {
            if (i2 == 16) {
                return j();
            }
            if (i2 == 32) {
                return h();
            }
            if (i2 == 64) {
                return l();
            }
            if (i2 == 128) {
                ktb ktbVar2 = this.f;
                sw2 sw2VarE = ktbVar2 != null ? ktbVar2.a.e() : e();
                if (sw2VarE != null) {
                    return wy4.b(sw2VarE.b(), sw2VarE.d(), sw2VarE.c(), sw2VarE.a());
                }
            }
        }
        return wy4Var;
    }

    public boolean x(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !u(i2, false).equals(wy4.e);
    }

    public void z(@NonNull wy4 wy4Var) {
        this.g = wy4Var;
    }
}
