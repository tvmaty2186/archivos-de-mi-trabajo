package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qo6 implements r53 {
    public final gl7 a;
    public final so6 b;
    public final String c;
    public final int d;
    public final String e;
    public cha f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3981h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3982i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public qo6(String str, int i2, String str2) {
        gl7 gl7Var = new gl7(4);
        this.a = gl7Var;
        gl7Var.a[0] = -1;
        this.b = new so6(0);
        this.n = C.TIME_UNSET;
        this.c = str;
        this.d = i2;
        this.e = str2;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        this.n = j;
    }

    @Override // defpackage.r53
    public final void i(gl7 gl7Var) {
        bxb.n(this.f);
        while (gl7Var.a() > 0) {
            int i2 = this.f3981h;
            gl7 gl7Var2 = this.a;
            if (i2 == 0) {
                byte[] bArr = gl7Var.a;
                int i3 = gl7Var.b;
                int i4 = gl7Var.c;
                while (true) {
                    if (i3 >= i4) {
                        gl7Var.F(i4);
                        break;
                    }
                    byte b = bArr[i3];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.k && (b & 224) == 224;
                    this.k = z;
                    if (z2) {
                        gl7Var.F(i3 + 1);
                        this.k = false;
                        gl7Var2.a[1] = bArr[i3];
                        this.f3982i = 2;
                        this.f3981h = 1;
                        break;
                    }
                    i3++;
                }
            } else if (i2 == 1) {
                int iMin = Math.min(gl7Var.a(), 4 - this.f3982i);
                gl7Var.e(gl7Var2.a, this.f3982i, iMin);
                int i5 = this.f3982i + iMin;
                this.f3982i = i5;
                if (i5 >= 4) {
                    gl7Var2.F(0);
                    int iG = gl7Var2.g();
                    so6 so6Var = this.b;
                    if (so6Var.a(iG)) {
                        this.m = so6Var.d;
                        if (!this.j) {
                            this.l = (((long) so6Var.f4136h) * 1000000) / ((long) so6Var.e);
                            mx3 mx3Var = new mx3();
                            mx3Var.a = this.g;
                            mx3Var.l = rk6.p(this.e);
                            mx3Var.m = rk6.p(so6Var.c);
                            mx3Var.n = 4096;
                            mx3Var.C = so6Var.f;
                            mx3Var.D = so6Var.e;
                            mx3Var.d = this.c;
                            mx3Var.f = this.d;
                            this.f.d(new b(mx3Var));
                            this.j = true;
                        }
                        gl7Var2.F(0);
                        this.f.a(gl7Var2, 4, 0);
                        this.f3981h = 2;
                    } else {
                        this.f3982i = 0;
                        this.f3981h = 1;
                    }
                }
            } else {
                if (i2 != 2) {
                    g0.e();
                    return;
                }
                int iMin2 = Math.min(gl7Var.a(), this.m - this.f3982i);
                this.f.a(gl7Var, iMin2, 0);
                int i6 = this.f3982i + iMin2;
                this.f3982i = i6;
                if (i6 >= this.m) {
                    bxb.m(this.n != C.TIME_UNSET);
                    this.f.c(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.f3982i = 0;
                    this.f3981h = 0;
                }
            }
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.g = (String) flaVar.f;
        flaVar.e();
        this.f = fi3Var.track(flaVar.e, 1);
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        this.f3981h = 0;
        this.f3982i = 0;
        this.k = false;
        this.n = C.TIME_UNSET;
    }

    @Override // defpackage.r53
    public final void k(boolean z) {
    }
}
