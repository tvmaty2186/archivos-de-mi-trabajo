package defpackage;

import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class tg0 implements hy7 {
    public final int b;
    public ms8 d;
    public int e;
    public zx7 f;
    public h5a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w49 f4198i;
    public b[] j;
    public long k;
    public long l;
    public boolean n;
    public boolean o;
    public cc2 q;
    public final Object a = new Object();
    public final j72 c = new j72(16, false);
    public long m = Long.MIN_VALUE;
    public lda p = lda.a;

    public tg0(int i2) {
        this.b = i2;
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return i2 | i3 | i4 | 128 | i5;
    }

    public static boolean j(int i2, boolean z) {
        int i3 = i2 & 7;
        if (i3 != 4) {
            return z && i3 == 3;
        }
        return true;
    }

    public final ExoPlaybackException d(Exception exc, b bVar, boolean z, int i2) {
        int iX;
        if (bVar == null || this.o) {
            iX = 4;
        } else {
            this.o = true;
            try {
                iX = x(bVar) & 7;
                this.o = false;
            } catch (ExoPlaybackException unused) {
                this.o = false;
                iX = 4;
            } catch (Throwable th) {
                this.o = false;
                throw th;
            }
        }
        return ExoPlaybackException.createForRenderer(exc, g(), this.e, bVar, iX, z, i2);
    }

    public mb6 f() {
        return null;
    }

    public abstract String g();

    public final boolean h() {
        return this.m == Long.MIN_VALUE;
    }

    public abstract boolean i();

    public abstract boolean k();

    public abstract void l();

    public abstract void n(long j, boolean z);

    public final int t(j72 j72Var, j42 j42Var, int i2) {
        w49 w49Var = this.f4198i;
        w49Var.getClass();
        int iA = w49Var.a(j72Var, j42Var, i2);
        if (iA == -4) {
            if (j42Var.e(4)) {
                this.m = Long.MIN_VALUE;
                return this.n ? -4 : -3;
            }
            long j = j42Var.g + this.k;
            j42Var.g = j;
            this.m = Math.max(this.m, j);
            return iA;
        }
        if (iA == -5) {
            b bVar = (b) j72Var.c;
            bVar.getClass();
            long j2 = bVar.s;
            if (j2 != Long.MAX_VALUE) {
                mx3 mx3VarA = bVar.a();
                mx3VarA.r = j2 + this.k;
                j72Var.c = new b(mx3VarA);
            }
        }
        return iA;
    }

    public abstract void u(long j, long j2);

    public final void v(b[] bVarArr, w49 w49Var, long j, long j2, xe6 xe6Var) {
        bxb.m(!this.n);
        this.f4198i = w49Var;
        if (this.m == Long.MIN_VALUE) {
            this.m = j;
        }
        this.j = bVarArr;
        this.k = j2;
        s(bVarArr, j, j2, xe6Var);
    }

    public abstract int x(b bVar);

    public int y() {
        return 0;
    }

    public void e() {
    }

    public void o() {
    }

    public void p() {
    }

    public void q() {
    }

    public void r() {
    }

    @Override // defpackage.hy7
    public void handleMessage(int i2, Object obj) {
    }

    public void m(boolean z, boolean z2) {
    }

    public void w(float f, float f2) {
    }

    public void s(b[] bVarArr, long j, long j2, xe6 xe6Var) {
    }
}
