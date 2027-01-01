package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ao5 implements r53 {
    public final String a;
    public final int b;
    public final gl7 c;
    public final b31 d;
    public cha e;
    public String f;
    public b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f286i;
    public int j;
    public int k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public ao5(String str, int i2) {
        this.a = str;
        this.b = i2;
        gl7 gl7Var = new gl7(1024);
        this.c = gl7Var;
        byte[] bArr = gl7Var.a;
        this.d = new b31(bArr, bArr.length, 2, (byte) 0);
        this.l = C.TIME_UNSET;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        this.l = j;
    }

    @Override // defpackage.r53
    public final void i(gl7 gl7Var) throws ParserException {
        int i2;
        int i3;
        boolean zH;
        bxb.n(this.e);
        while (gl7Var.a() > 0) {
            int i4 = this.f285h;
            if (i4 != 0) {
                if (i4 != 1) {
                    gl7 gl7Var2 = this.c;
                    b31 b31Var = this.d;
                    if (i4 == 2) {
                        int iT = ((this.k & (-225)) << 8) | gl7Var.t();
                        this.j = iT;
                        if (iT > gl7Var2.a.length) {
                            gl7Var2.C(iT);
                            byte[] bArr = gl7Var2.a;
                            b31Var.getClass();
                            b31Var.p(bArr, bArr.length);
                        }
                        this.f286i = 0;
                        this.f285h = 3;
                    } else {
                        if (i4 != 3) {
                            g0.e();
                            return;
                        }
                        int iMin = Math.min(gl7Var.a(), this.j - this.f286i);
                        gl7Var.e(b31Var.d, this.f286i, iMin);
                        int i5 = this.f286i + iMin;
                        this.f286i = i5;
                        if (i5 == this.j) {
                            b31Var.q(0);
                            if (b31Var.h()) {
                                if (this.m) {
                                }
                                this.f285h = 0;
                            } else {
                                this.m = true;
                                int i6 = b31Var.i(1);
                                int i7 = i6 == 1 ? b31Var.i(1) : 0;
                                this.n = i7;
                                if (i7 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (i6 == 1) {
                                    b31Var.i((b31Var.i(2) + 1) * 8);
                                }
                                if (!b31Var.h()) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                this.o = b31Var.i(6);
                                int i8 = b31Var.i(4);
                                int i9 = b31Var.i(3);
                                if (i8 != 0 || i9 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (i6 == 0) {
                                    int iG = b31Var.g();
                                    int iB = b31Var.b();
                                    x xVarE0 = hya.e0(b31Var, true);
                                    this.v = xVarE0.c;
                                    this.s = xVarE0.a;
                                    this.u = xVarE0.b;
                                    int iB2 = iB - b31Var.b();
                                    b31Var.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    b31Var.j(iB2, bArr2);
                                    mx3 mx3Var = new mx3();
                                    mx3Var.a = this.f;
                                    mx3Var.l = rk6.p("video/mp2t");
                                    mx3Var.m = rk6.p(MimeTypes.AUDIO_AAC);
                                    mx3Var.j = this.v;
                                    mx3Var.C = this.u;
                                    mx3Var.D = this.s;
                                    mx3Var.p = Collections.singletonList(bArr2);
                                    mx3Var.d = this.a;
                                    mx3Var.f = this.b;
                                    b bVar = new b(mx3Var);
                                    if (!bVar.equals(this.g)) {
                                        this.g = bVar;
                                        this.t = 1024000000 / ((long) bVar.E);
                                        this.e.d(bVar);
                                    }
                                } else {
                                    int i10 = b31Var.i((b31Var.i(2) + 1) * 8);
                                    int iB3 = b31Var.b();
                                    x xVarE1 = hya.e0(b31Var, true);
                                    this.v = xVarE1.c;
                                    this.s = xVarE1.a;
                                    this.u = xVarE1.b;
                                    b31Var.t(i10 - (iB3 - b31Var.b()));
                                }
                                int i11 = b31Var.i(3);
                                this.p = i11;
                                if (i11 == 0) {
                                    b31Var.t(8);
                                } else if (i11 == 1) {
                                    b31Var.t(9);
                                } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                                    b31Var.t(6);
                                } else {
                                    if (i11 != 6 && i11 != 7) {
                                        g0.e();
                                        return;
                                    }
                                    b31Var.t(1);
                                }
                                boolean zH2 = b31Var.h();
                                this.q = zH2;
                                this.r = 0L;
                                if (zH2) {
                                    if (i6 == 1) {
                                        this.r = b31Var.i((b31Var.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = b31Var.h();
                                            this.r = (this.r << 8) + ((long) b31Var.i(8));
                                        } while (zH);
                                    }
                                }
                                if (b31Var.h()) {
                                    b31Var.t(8);
                                }
                            }
                            if (this.n != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.o != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.p != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            int i12 = 0;
                            do {
                                i2 = b31Var.i(8);
                                i12 += i2;
                            } while (i2 == 255);
                            int iG2 = b31Var.g();
                            if ((iG2 & 7) == 0) {
                                gl7Var2.F(iG2 >> 3);
                                i3 = 0;
                            } else {
                                b31Var.j(i12 * 8, gl7Var2.a);
                                i3 = 0;
                                gl7Var2.F(0);
                            }
                            this.e.a(gl7Var2, i12, i3);
                            bxb.m(this.l != C.TIME_UNSET);
                            this.e.c(this.l, 1, i12, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                b31Var.t((int) this.r);
                            }
                            this.f285h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iT2 = gl7Var.t();
                    if ((iT2 & 224) == 224) {
                        this.k = iT2;
                        this.f285h = 2;
                    } else if (iT2 != 86) {
                        this.f285h = 0;
                    }
                }
            } else if (gl7Var.t() == 86) {
                this.f285h = 1;
            }
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.e = fi3Var.track(flaVar.e, 1);
        flaVar.e();
        this.f = (String) flaVar.f;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        this.f285h = 0;
        this.l = C.TIME_UNSET;
        this.m = false;
    }

    @Override // defpackage.r53
    public final void k(boolean z) {
    }
}
