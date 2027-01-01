package defpackage;

import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sy6 extends xr6 {
    public final xr6 o;
    public boolean p;

    public sy6(int i2, b bVar, Function1 function1, Function1 function2, xr6 xr6Var) {
        super(i2, bVar, function1, function2);
        this.o = xr6Var;
        xr6Var.k();
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.xr6
    public final lb0 v() {
        xr6 xr6Var = this.o;
        if (xr6Var.m || xr6Var.c) {
            return new xo9();
        }
        ur6 ur6Var = this.f4580h;
        int i2 = this.b;
        HashMap mapC = ur6Var != null ? c.c(xr6Var, this, xr6Var.e()) : null;
        Object obj = c.c;
        synchronized (obj) {
            try {
                c.d(this);
                if (ur6Var == null || ur6Var.d == 0) {
                    a();
                } else {
                    lb0 lb0VarY = y(this.o.d(), mapC, this.o.e());
                    if (!lb0VarY.equals(yo9.f)) {
                        return lb0VarY;
                    }
                    ur6 ur6VarW = this.o.w();
                    if (ur6VarW != null) {
                        ur6VarW.i(ur6Var);
                    } else {
                        this.o.A(ur6Var);
                        this.f4580h = null;
                    }
                }
                if (this.o.d() < i2) {
                    this.o.u();
                }
                xr6 xr6Var2 = this.o;
                xr6Var2.r(xr6Var2.e().c(i2).b(this.j));
                this.o.z(i2);
                xr6 xr6Var3 = this.o;
                int i3 = this.d;
                this.d = -1;
                if (i3 >= 0) {
                    int[] iArr = xr6Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i3;
                    xr6Var3.k = iArrCopyOf;
                } else {
                    xr6Var3.getClass();
                }
                xr6 xr6Var4 = this.o;
                b bVar = this.j;
                xr6Var4.getClass();
                synchronized (obj) {
                    xr6Var4.j = xr6Var4.j.f(bVar);
                    Unit unit = Unit.a;
                    xr6 xr6Var5 = this.o;
                    int[] iArr2 = this.k;
                    xr6Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = xr6Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        xr6Var5.k = iArr2;
                    }
                }
                this.m = true;
                if (!this.p) {
                    this.p = true;
                    this.o.l();
                }
                return yo9.f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
