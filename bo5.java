package defpackage;

import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bo5 implements s53 {
    public final String a;
    public final hl7 b;
    public final b31 c;
    public dha d;
    public String e;
    public ox3 f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f374i;
    public int j;
    public long k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;
    public String u;

    public bo5(String str) {
        this.a = str;
        hl7 hl7Var = new hl7(1024);
        this.b = hl7Var;
        byte[] bArr = hl7Var.a;
        this.c = new b31(bArr, bArr.length, 3, (byte) 0);
        this.k = C.TIME_UNSET;
    }

    @Override // defpackage.s53
    public final void a(hl7 hl7Var) throws ParserException {
        int i2;
        boolean zH;
        jna.i(this.d);
        while (hl7Var.a() > 0) {
            int i3 = this.g;
            if (i3 != 0) {
                if (i3 != 1) {
                    hl7 hl7Var2 = this.b;
                    b31 b31Var = this.c;
                    if (i3 == 2) {
                        int iQ = ((this.j & (-225)) << 8) | hl7Var.q();
                        this.f374i = iQ;
                        if (iQ > hl7Var2.a.length) {
                            hl7Var2.x(iQ);
                            byte[] bArr = hl7Var2.a;
                            b31Var.p(bArr, bArr.length);
                        }
                        this.f373h = 0;
                        this.g = 3;
                    } else {
                        if (i3 != 3) {
                            g0.e();
                            return;
                        }
                        int iMin = Math.min(hl7Var.a(), this.f374i - this.f373h);
                        hl7Var.c(b31Var.d, this.f373h, iMin);
                        int i4 = this.f373h + iMin;
                        this.f373h = i4;
                        if (i4 == this.f374i) {
                            b31Var.q(0);
                            if (b31Var.h()) {
                                if (this.l) {
                                }
                                this.g = 0;
                            } else {
                                this.l = true;
                                int i5 = b31Var.i(1);
                                int i6 = i5 == 1 ? b31Var.i(1) : 0;
                                this.m = i6;
                                if (i6 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (i5 == 1) {
                                    b31Var.i((b31Var.i(2) + 1) * 8);
                                }
                                if (!b31Var.h()) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                this.n = b31Var.i(6);
                                int i7 = b31Var.i(4);
                                int i8 = b31Var.i(3);
                                if (i7 != 0 || i8 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (i5 == 0) {
                                    int iG = b31Var.g();
                                    int iB = b31Var.b();
                                    x xVarO = tv.O(b31Var, true);
                                    this.u = xVarO.c;
                                    this.r = xVarO.a;
                                    this.t = xVarO.b;
                                    int iB2 = iB - b31Var.b();
                                    b31Var.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    b31Var.j(iB2, bArr2);
                                    nx3 nx3Var = new nx3();
                                    nx3Var.a = this.e;
                                    nx3Var.k = MimeTypes.AUDIO_AAC;
                                    nx3Var.f3762h = this.u;
                                    nx3Var.x = this.t;
                                    nx3Var.y = this.r;
                                    nx3Var.m = Collections.singletonList(bArr2);
                                    nx3Var.c = this.a;
                                    ox3 ox3Var = new ox3(nx3Var);
                                    if (!ox3Var.equals(this.f)) {
                                        this.f = ox3Var;
                                        this.s = 1024000000 / ((long) ox3Var.z);
                                        this.d.b(ox3Var);
                                    }
                                } else {
                                    int i9 = b31Var.i((b31Var.i(2) + 1) * 8);
                                    int iB3 = b31Var.b();
                                    x xVarO2 = tv.O(b31Var, true);
                                    this.u = xVarO2.c;
                                    this.r = xVarO2.a;
                                    this.t = xVarO2.b;
                                    b31Var.t(i9 - (iB3 - b31Var.b()));
                                }
                                int i10 = b31Var.i(3);
                                this.o = i10;
                                if (i10 == 0) {
                                    b31Var.t(8);
                                } else if (i10 == 1) {
                                    b31Var.t(9);
                                } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                                    b31Var.t(6);
                                } else {
                                    if (i10 != 6 && i10 != 7) {
                                        g0.e();
                                        return;
                                    }
                                    b31Var.t(1);
                                }
                                boolean zH2 = b31Var.h();
                                this.p = zH2;
                                this.q = 0L;
                                if (zH2) {
                                    if (i5 == 1) {
                                        this.q = b31Var.i((b31Var.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = b31Var.h();
                                            this.q = (this.q << 8) + ((long) b31Var.i(8));
                                        } while (zH);
                                    }
                                }
                                if (b31Var.h()) {
                                    b31Var.t(8);
                                }
                            }
                            if (this.m != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.n != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.o != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            int i11 = 0;
                            do {
                                i2 = b31Var.i(8);
                                i11 += i2;
                            } while (i2 == 255);
                            int iG2 = b31Var.g();
                            if ((iG2 & 7) == 0) {
                                hl7Var2.A(iG2 >> 3);
                            } else {
                                b31Var.j(i11 * 8, hl7Var2.a);
                                hl7Var2.A(0);
                            }
                            this.d.d(i11, hl7Var2);
                            long j = this.k;
                            if (j != C.TIME_UNSET) {
                                this.d.c(j, 1, i11, 0, null);
                                this.k += this.s;
                            }
                            if (this.p) {
                                b31Var.t((int) this.q);
                            }
                            this.g = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iQ2 = hl7Var.q();
                    if ((iQ2 & 224) == 224) {
                        this.j = iQ2;
                        this.g = 2;
                    } else if (iQ2 != 86) {
                        this.g = 0;
                    }
                }
            } else if (hl7Var.q() == 86) {
                this.g = 1;
            }
        }
    }

    @Override // defpackage.s53
    public final void b(int i2, long j) {
        if (j != C.TIME_UNSET) {
            this.k = j;
        }
    }

    @Override // defpackage.s53
    public final void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.d = gi3Var.mo564track(flaVar.e, 1);
        flaVar.e();
        this.e = (String) flaVar.f;
    }

    @Override // defpackage.s53
    public final void seek() {
        this.g = 0;
        this.k = C.TIME_UNSET;
        this.l = false;
    }

    @Override // defpackage.s53
    public final void packetFinished() {
    }
}
