package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class t98 implements nw5 {
    public final Uri a;
    public final fw9 b;
    public final mna c;
    public final z98 d;
    public final pm1 e;
    public volatile boolean g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4186i;
    public e22 j;
    public cha k;
    public boolean l;
    public final /* synthetic */ z98 m;
    public final sp3 f = new sp3(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4185h = true;

    public t98(z98 z98Var, Uri uri, b22 b22Var, mna mnaVar, z98 z98Var2, pm1 pm1Var) {
        this.m = z98Var;
        this.a = uri;
        this.b = new fw9(b22Var);
        this.c = mnaVar;
        this.d = z98Var2;
        this.e = pm1Var;
        ew5.c.getAndIncrement();
        this.j = a(0L);
    }

    public final e22 a(long j) {
        Map map = Collections.EMPTY_MAP;
        String str = this.m.f4711i;
        Map map2 = z98.Q;
        Uri uri = this.a;
        bxb.o(uri, "The uri must be set.");
        return new e22(uri, 1, null, map2, j, -1L, str, 6);
    }

    @Override // defpackage.nw5
    public final void cancelLoad() {
        this.g = true;
    }

    @Override // defpackage.nw5
    public final void load() {
        b22 hr4Var;
        bi3 bi3Var;
        int i2;
        int iD = 0;
        while (iD == 0 && !this.g) {
            try {
                long j = this.f.b;
                e22 e22VarA = a(j);
                this.j = e22VarA;
                long j2 = this.b.j(e22VarA);
                if (this.g) {
                    if (iD != 1 && this.c.t() != -1) {
                        this.f.b = this.c.t();
                    }
                    n39.e(this.b);
                    return;
                }
                if (j2 != -1) {
                    j2 += j;
                    z98 z98Var = this.m;
                    z98Var.r.post(new q98(z98Var, 2));
                }
                long j3 = j2;
                this.m.t = lr4.b(this.b.a.getResponseHeaders());
                fw9 fw9Var = this.b;
                lr4 lr4Var = this.m.t;
                if (lr4Var == null || (i2 = lr4Var.f) == -1) {
                    hr4Var = fw9Var;
                } else {
                    hr4Var = new hr4(fw9Var, i2, this);
                    cha chaVarR = this.m.r(new x98(0, true));
                    this.k = chaVarR;
                    chaVarR.d(z98.R);
                }
                this.c.y(hr4Var, this.a, this.b.a.getResponseHeaders(), j, j3, this.d);
                if (this.m.t != null && (bi3Var = (bi3) this.c.b) != null && (bi3Var instanceof fo6)) {
                    ((fo6) bi3Var).r = true;
                }
                if (this.f4185h) {
                    mna mnaVar = this.c;
                    long j4 = this.f4186i;
                    bi3 bi3Var2 = (bi3) mnaVar.b;
                    bi3Var2.getClass();
                    bi3Var2.seek(j, j4);
                    this.f4185h = false;
                }
                while (iD == 0 && !this.g) {
                    try {
                        pm1 pm1Var = this.e;
                        synchronized (pm1Var) {
                            while (!pm1Var.b) {
                                try {
                                    pm1Var.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        mna mnaVar2 = this.c;
                        sp3 sp3Var = this.f;
                        bi3 bi3Var3 = (bi3) mnaVar2.b;
                        bi3Var3.getClass();
                        y72 y72Var = (y72) mnaVar2.d;
                        y72Var.getClass();
                        iD = bi3Var3.d(y72Var, sp3Var);
                        long jT = this.c.t();
                        if (jT > this.m.j + j) {
                            pm1 pm1Var2 = this.e;
                            synchronized (pm1Var2) {
                                pm1Var2.b = false;
                            }
                            z98 z98Var2 = this.m;
                            z98Var2.r.post(z98Var2.q);
                            j = jT;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iD == 1) {
                    iD = 0;
                } else if (this.c.t() != -1) {
                    this.f.b = this.c.t();
                }
                n39.e(this.b);
            } catch (Throwable th2) {
                if (iD != 1 && this.c.t() != -1) {
                    this.f.b = this.c.t();
                }
                n39.e(this.b);
                throw th2;
            }
        }
    }
}
