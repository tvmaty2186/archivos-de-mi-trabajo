package defpackage;

import com.facebook.g0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dm9 implements bi3 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public int e;
    public fi3 f;
    public cha g;

    public dm9(int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.c = str;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.f = fi3Var;
        cha chaVarTrack = fi3Var.track(1024, 4);
        this.g = chaVarTrack;
        mx3 mx3Var = new mx3();
        String str = this.c;
        mx3Var.l = rk6.p(str);
        mx3Var.m = rk6.p(str);
        dv9.t(mx3Var, chaVarTrack);
        this.f.endTracks();
        this.f.f(new fm9());
        this.e = 1;
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) {
        int i2 = this.e;
        if (i2 != 1) {
            if (i2 == 2) {
                return -1;
            }
            g0.e();
            return 0;
        }
        cha chaVar = this.g;
        chaVar.getClass();
        int iB = chaVar.b(di3Var, 1024, true);
        if (iB != -1) {
            this.d += iB;
            return 0;
        }
        this.e = 2;
        this.g.c(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        int i2 = this.b;
        int i3 = this.a;
        bxb.m((i3 == -1 || i2 == -1) ? false : true);
        gl7 gl7Var = new gl7(i2);
        ((y72) di3Var).peekFully(gl7Var.a, 0, i2, false);
        return gl7Var.z() == i3;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = 1;
            this.d = 0;
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
