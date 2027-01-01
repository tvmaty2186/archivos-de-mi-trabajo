package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ktb {
    public static final ktb b;
    public final itb a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = htb.q;
        } else {
            b = itb.b;
        }
    }

    public ktb(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new htb(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new gtb(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new ftb(this, windowInsets);
        } else {
            this.a = new etb(this, windowInsets);
        }
    }

    public static wy4 e(wy4 wy4Var, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, wy4Var.a - i2);
        int iMax2 = Math.max(0, wy4Var.b - i3);
        int iMax3 = Math.max(0, wy4Var.c - i4);
        int iMax4 = Math.max(0, wy4Var.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? wy4Var : wy4.b(iMax, iMax2, iMax3, iMax4);
    }

    public static ktb h(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        ktb ktbVar = new ktb(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = d7b.a;
            ktb ktbVarA = s6b.a(view);
            itb itbVar = ktbVar.a;
            itbVar.r(ktbVarA);
            itbVar.d(view.getRootView());
        }
        return ktbVar;
    }

    public final int a() {
        return this.a.k().d;
    }

    public final int b() {
        return this.a.k().a;
    }

    public final int c() {
        return this.a.k().c;
    }

    public final int d() {
        return this.a.k().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ktb) {
            return lb0.u(this.a, ((ktb) obj).a);
        }
        return false;
    }

    public final ktb f(int i2, int i3, int i4, int i5) {
        ctb atbVar;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            atbVar = new btb(this);
        } else {
            atbVar = i6 >= 29 ? new atb(this) : new zsb(this);
        }
        atbVar.g(wy4.b(i2, i3, i4, i5));
        return atbVar.b();
    }

    public final WindowInsets g() {
        itb itbVar = this.a;
        if (itbVar instanceof dtb) {
            return ((dtb) itbVar).c;
        }
        return null;
    }

    public final int hashCode() {
        itb itbVar = this.a;
        if (itbVar == null) {
            return 0;
        }
        return itbVar.hashCode();
    }

    public ktb() {
        this.a = new itb(this);
    }
}
