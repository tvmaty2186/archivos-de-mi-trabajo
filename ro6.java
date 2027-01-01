package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ro6 implements s53 {
    public final hl7 a;
    public final so6 b;
    public final String c;
    public dha d;
    public String e;
    public int f = 0;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4063i;
    public long j;
    public int k;
    public long l;

    public ro6(String str) {
        hl7 hl7Var = new hl7(4);
        this.a = hl7Var;
        hl7Var.a[0] = -1;
        this.b = new so6(1);
        this.l = C.TIME_UNSET;
        this.c = str;
    }

    @Override // defpackage.s53
    public final void a(hl7 hl7Var) {
        jna.i(this.d);
        while (hl7Var.a() > 0) {
            int i2 = this.f;
            hl7 hl7Var2 = this.a;
            if (i2 == 0) {
                byte[] bArr = hl7Var.a;
                int i3 = hl7Var.b;
                int i4 = hl7Var.c;
                while (true) {
                    if (i3 >= i4) {
                        hl7Var.A(i4);
                        break;
                    }
                    byte b = bArr[i3];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.f4063i && (b & 224) == 224;
                    this.f4063i = z;
                    if (z2) {
                        hl7Var.A(i3 + 1);
                        this.f4063i = false;
                        hl7Var2.a[1] = bArr[i3];
                        this.g = 2;
                        this.f = 1;
                        break;
                    }
                    i3++;
                }
            } else if (i2 == 1) {
                int iMin = Math.min(hl7Var.a(), 4 - this.g);
                hl7Var.c(hl7Var2.a, this.g, iMin);
                int i5 = this.g + iMin;
                this.g = i5;
                if (i5 >= 4) {
                    hl7Var2.A(0);
                    int iD = hl7Var2.d();
                    so6 so6Var = this.b;
                    if (so6Var.a(iD)) {
                        this.k = so6Var.d;
                        if (!this.f4062h) {
                            long j = ((long) so6Var.f4136h) * 1000000;
                            int i6 = so6Var.e;
                            this.j = j / ((long) i6);
                            nx3 nx3Var = new nx3();
                            nx3Var.a = this.e;
                            nx3Var.k = so6Var.c;
                            nx3Var.l = 4096;
                            nx3Var.x = so6Var.f;
                            nx3Var.y = i6;
                            nx3Var.c = this.c;
                            this.d.b(new ox3(nx3Var));
                            this.f4062h = true;
                        }
                        hl7Var2.A(0);
                        this.d.d(4, hl7Var2);
                        this.f = 2;
                    } else {
                        this.g = 0;
                        this.f = 1;
                    }
                }
            } else {
                if (i2 != 2) {
                    g0.e();
                    return;
                }
                int iMin2 = Math.min(hl7Var.a(), this.k - this.g);
                this.d.d(iMin2, hl7Var);
                int i7 = this.g + iMin2;
                this.g = i7;
                int i8 = this.k;
                if (i7 >= i8) {
                    long j2 = this.l;
                    if (j2 != C.TIME_UNSET) {
                        this.d.c(j2, 1, i8, 0, null);
                        this.l += this.j;
                    }
                    this.g = 0;
                    this.f = 0;
                }
            }
        }
    }

    @Override // defpackage.s53
    public final void b(int i2, long j) {
        if (j != C.TIME_UNSET) {
            this.l = j;
        }
    }

    @Override // defpackage.s53
    public final void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.e = (String) flaVar.f;
        flaVar.e();
        this.d = gi3Var.mo564track(flaVar.e, 1);
    }

    @Override // defpackage.s53
    public final void seek() {
        this.f = 0;
        this.g = 0;
        this.f4063i = false;
        this.l = C.TIME_UNSET;
    }

    @Override // defpackage.s53
    public final void packetFinished() {
    }
}
