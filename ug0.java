package defpackage;

import com.google.android.exoplayer2.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ug0 implements iy7 {
    public final int a;
    public ns8 c;
    public int d;
    public ay7 e;
    public int f;
    public x49 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ox3[] f4289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4290i;
    public boolean k;
    public boolean l;
    public final b72 b = new b72(16, false);
    public long j = Long.MIN_VALUE;

    public ug0(int i2) {
        this.a = i2;
    }

    public static int b(int i2, int i3, int i4) {
        return i2 | i3 | i4 | 128;
    }

    public final ExoPlaybackException c(Exception exc, ox3 ox3Var, boolean z, int i2) {
        int iU;
        if (ox3Var == null || this.l) {
            iU = 4;
        } else {
            this.l = true;
            try {
                iU = u(ox3Var) & 7;
                this.l = false;
            } catch (ExoPlaybackException unused) {
                this.l = false;
                iU = 4;
            } catch (Throwable th) {
                this.l = false;
                throw th;
            }
        }
        return ExoPlaybackException.createForRenderer(exc, e(), this.d, ox3Var, iU, z, i2);
    }

    public nb6 d() {
        return null;
    }

    public abstract String e();

    public final boolean f() {
        return this.j == Long.MIN_VALUE;
    }

    public abstract boolean g();

    public abstract boolean h();

    public abstract void i();

    public abstract void k(long j, boolean z);

    public abstract void o(ox3[] ox3VarArr, long j, long j2);

    public final int p(b72 b72Var, k42 k42Var, int i2) {
        x49 x49Var = this.g;
        x49Var.getClass();
        int iF = x49Var.f(b72Var, k42Var, i2);
        if (iF == -4) {
            if (k42Var.e(4)) {
                this.j = Long.MIN_VALUE;
                return this.k ? -4 : -3;
            }
            long j = k42Var.f + this.f4290i;
            k42Var.f = j;
            this.j = Math.max(this.j, j);
            return iF;
        }
        if (iF == -5) {
            ox3 ox3Var = (ox3) b72Var.c;
            ox3Var.getClass();
            long j2 = ox3Var.p;
            if (j2 != Long.MAX_VALUE) {
                nx3 nx3VarA = ox3Var.a();
                nx3VarA.o = j2 + this.f4290i;
                b72Var.c = new ox3(nx3VarA);
            }
        }
        return iF;
    }

    public abstract void q(long j, long j2);

    public final void r(ox3[] ox3VarArr, x49 x49Var, long j, long j2) {
        jna.h(!this.k);
        this.g = x49Var;
        if (this.j == Long.MIN_VALUE) {
            this.j = j;
        }
        this.f4289h = ox3VarArr;
        this.f4290i = j2;
        o(ox3VarArr, j, j2);
    }

    public final void s() {
        jna.h(this.f == 0);
        this.b.o();
        l();
    }

    public abstract int u(ox3 ox3Var);

    public int v() {
        return 0;
    }

    public void l() {
    }

    public void m() {
    }

    public void n() {
    }

    @Override // defpackage.iy7
    public void handleMessage(int i2, Object obj) {
    }

    public void j(boolean z, boolean z2) {
    }

    public void t(float f, float f2) {
    }
}
