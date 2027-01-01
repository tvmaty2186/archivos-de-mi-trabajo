package defpackage;

import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wo9 {
    public b a;
    public int b;
    public boolean c;
    public int d;

    public wo9(int i2, b bVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = bVar;
        this.b = i2;
        if (i2 != 0) {
            b bVarE = e();
            Function1 function1 = c.a;
            int i3 = bVarE.c;
            int[] iArr = bVarE.d;
            if (iArr != null) {
                i2 = iArr[0];
            } else {
                long j = bVarE.b;
                if (j != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
                } else {
                    long j2 = bVarE.a;
                    if (j2 != 0) {
                        i3 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                    }
                }
                i2 = iNumberOfTrailingZeros + i3;
            }
            synchronized (c.c) {
                iA = c.f.a(i2);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void p(wo9 wo9Var) {
        c.b.f0(wo9Var);
    }

    public final void a() {
        synchronized (c.c) {
            b();
            o();
            Unit unit = Unit.a;
        }
    }

    public void b() {
        c.d = c.d.c(d());
    }

    public void c() {
        this.c = true;
        synchronized (c.c) {
            int i2 = this.d;
            if (i2 >= 0) {
                c.u(i2);
                this.d = -1;
            }
            Unit unit = Unit.a;
        }
    }

    public int d() {
        return this.b;
    }

    public b e() {
        return this.a;
    }

    public abstract Function1 f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract Function1 i();

    public final wo9 j() {
        rl7 rl7Var = c.b;
        wo9 wo9Var = (wo9) rl7Var.Y();
        rl7Var.f0(this);
        return wo9Var;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(jv9 jv9Var);

    public void o() {
        int i2 = this.d;
        if (i2 >= 0) {
            c.u(i2);
            this.d = -1;
        }
    }

    public void q(int i2) {
        this.b = i2;
    }

    public void r(b bVar) {
        this.a = bVar;
    }

    public void s(int i2) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract wo9 t(Function1 function1);
}
