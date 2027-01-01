package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gt3 implements bi3 {
    public final gl7 a = new gl7(4);
    public final gl7 b = new gl7(9);
    public final gl7 c = new gl7(11);
    public final gl7 d = new gl7();
    public final d79 e;
    public fi3 f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2888i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public m30 o;
    public s5b p;

    public gt3() {
        d79 d79Var = new d79(new yn2(), 8);
        d79Var.c = C.TIME_UNSET;
        d79Var.d = new long[0];
        d79Var.e = new long[0];
        this.e = d79Var;
        this.g = 1;
    }

    public final gl7 a(di3 di3Var) {
        int i2 = this.l;
        gl7 gl7Var = this.d;
        byte[] bArr = gl7Var.a;
        if (i2 > bArr.length) {
            gl7Var.D(new byte[Math.max(bArr.length * 2, i2)], 0);
        } else {
            gl7Var.F(0);
        }
        gl7Var.E(this.l);
        di3Var.readFully(gl7Var.a, 0, this.l);
        return gl7Var;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.f = fi3Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0170  */
    /* JADX WARN: Code duplicated, block: B:58:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x0296  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ab  */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        long j;
        long j2;
        int i2;
        boolean z;
        boolean z2;
        long j3;
        int i3;
        bxb.n(this.f);
        while (true) {
            int i4 = this.g;
            boolean z3 = true;
            if (i4 == 1) {
                gl7 gl7Var = this.b;
                if (!di3Var.readFully(gl7Var.a, 0, 9, true)) {
                    return -1;
                }
                gl7Var.F(0);
                gl7Var.G(4);
                int iT = gl7Var.t();
                boolean z4 = (iT & 4) != 0;
                boolean z5 = (iT & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new m30(this.f.track(8, 1), 8);
                }
                if (z5 && this.p == null) {
                    i3 = 2;
                    this.p = new s5b(this.f.track(9, 2));
                } else {
                    i3 = 2;
                }
                this.f.endTracks();
                this.j = gl7Var.g() - 5;
                this.g = i3;
            } else if (i4 == 2) {
                di3Var.skipFully(this.j);
                this.j = 0;
                this.g = 3;
            } else if (i4 == 3) {
                gl7 gl7Var2 = this.c;
                if (!di3Var.readFully(gl7Var2.a, 0, 11, true)) {
                    return -1;
                }
                gl7Var2.F(0);
                this.k = gl7Var2.t();
                this.l = gl7Var2.w();
                this.m = gl7Var2.w();
                this.m = (((long) (gl7Var2.t() << 24)) | this.m) * 1000;
                gl7Var2.G(3);
                this.g = 4;
            } else {
                if (i4 != 4) {
                    g0.e();
                    return 0;
                }
                boolean z6 = this.f2887h;
                d79 d79Var = this.e;
                if (z6) {
                    j = this.f2888i + this.m;
                } else {
                    if (d79Var.c == C.TIME_UNSET) {
                        j2 = 0;
                    } else {
                        j = this.m;
                    }
                    i2 = this.k;
                    if (i2 == 8 || this.o == null) {
                        int i5 = 4;
                        if (i2 != 9 && this.p != null) {
                            if (!this.n) {
                                this.f.f(new na0(C.TIME_UNSET));
                                this.n = true;
                            }
                            s5b s5bVar = this.p;
                            gl7 gl7VarA = a(di3Var);
                            s5bVar.getClass();
                            int iT2 = gl7VarA.t();
                            int i6 = (iT2 >> 4) & 15;
                            int i7 = iT2 & 15;
                            if (i7 != 7) {
                                final String strH = dv9.h("Video format not supported: ", i7);
                                throw new ParserException(strH) { // from class: io.bidmachine.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            s5bVar.f4093h = i6;
                            if (i6 != 5) {
                                gl7 gl7Var3 = s5bVar.c;
                                cha chaVar = (cha) s5bVar.b;
                                gl7 gl7Var4 = s5bVar.d;
                                int iT3 = gl7VarA.t();
                                byte[] bArr = gl7VarA.a;
                                int i8 = gl7VarA.b;
                                int i9 = i8 + 1;
                                gl7VarA.b = i9;
                                int i10 = ((bArr[i8] & 255) << 24) >> 8;
                                int i11 = i8 + 2;
                                gl7VarA.b = i11;
                                int i12 = ((bArr[i9] & 255) << 8) | i10;
                                gl7VarA.b = i8 + 3;
                                long j4 = (((long) (i12 | (bArr[i11] & 255))) * 1000) + j2;
                                if (iT3 != 0 || s5bVar.f) {
                                    if (iT3 == 1 && s5bVar.f) {
                                        int i13 = s5bVar.f4093h == 1 ? 1 : 0;
                                        if (s5bVar.g || i13 != 0) {
                                            byte[] bArr2 = gl7Var4.a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i14 = 4 - s5bVar.e;
                                            int i15 = 0;
                                            while (gl7VarA.a() > 0) {
                                                gl7VarA.e(gl7Var4.a, i14, s5bVar.e);
                                                gl7Var4.F(0);
                                                int iX = gl7Var4.x();
                                                gl7Var3.F(0);
                                                chaVar.a(gl7Var3, i5, 0);
                                                chaVar.a(gl7VarA, iX, 0);
                                                i15 = i15 + 4 + iX;
                                                i5 = 4;
                                            }
                                            ((cha) s5bVar.b).c(j4, i13, i15, 0, null);
                                            s5bVar.g = true;
                                            z2 = true;
                                        }
                                    }
                                    z = z2;
                                    z3 = true;
                                } else {
                                    byte[] bArr3 = new byte[gl7VarA.a()];
                                    gl7 gl7Var5 = new gl7(bArr3);
                                    gl7VarA.e(bArr3, 0, gl7VarA.a());
                                    ja0 ja0VarA = ja0.a(gl7Var5);
                                    s5bVar.e = ja0VarA.b;
                                    mx3 mx3Var = new mx3();
                                    mx3Var.l = rk6.p("video/x-flv");
                                    mx3Var.m = rk6.p("video/avc");
                                    mx3Var.j = ja0VarA.l;
                                    mx3Var.t = ja0VarA.c;
                                    mx3Var.u = ja0VarA.d;
                                    mx3Var.x = ja0VarA.k;
                                    mx3Var.p = ja0VarA.a;
                                    dv9.t(mx3Var, chaVar);
                                    s5bVar.f = true;
                                }
                                z2 = false;
                                if (z2) {
                                }
                                z3 = true;
                            }
                        } else if (i2 == 18 || this.n) {
                            di3Var.skipFully(this.l);
                            z = false;
                            z3 = false;
                        } else {
                            gl7 gl7VarA2 = a(di3Var);
                            d79Var.getClass();
                            if (gl7VarA2.t() == 2 && "onMetaData".equals(d79.L(gl7VarA2)) && gl7VarA2.a() != 0 && gl7VarA2.t() == 8) {
                                HashMap mapK = d79.K(gl7VarA2);
                                Object obj = mapK.get("duration");
                                if (obj instanceof Double) {
                                    double dDoubleValue = ((Double) obj).doubleValue();
                                    if (dDoubleValue > 0.0d) {
                                        d79Var.c = (long) (dDoubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = mapK.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        d79Var.d = new long[size];
                                        d79Var.e = new long[size];
                                        for (int i16 = 0; i16 < size; i16++) {
                                            Object obj5 = list.get(i16);
                                            Object obj6 = list2.get(i16);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                d79Var.d = new long[0];
                                                d79Var.e = new long[0];
                                                break;
                                            }
                                            d79Var.d[i16] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            d79Var.e[i16] = ((Double) obj5).longValue();
                                        }
                                    }
                                }
                            }
                            long j5 = d79Var.c;
                            if (j5 != C.TIME_UNSET) {
                                this.f.f(new cx4(d79Var.e, d79Var.d, j5));
                                this.n = true;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!this.n) {
                            this.f.f(new na0(C.TIME_UNSET));
                            this.n = true;
                        }
                        m30 m30Var = this.o;
                        gl7 gl7VarA3 = a(di3Var);
                        cha chaVar2 = (cha) m30Var.b;
                        if (m30Var.c) {
                            gl7VarA3.G(1);
                        } else {
                            int iT4 = gl7VarA3.t();
                            int i17 = (iT4 >> 4) & 15;
                            m30Var.e = i17;
                            if (i17 == 2) {
                                int i18 = m30.f[(iT4 >> 2) & 3];
                                mx3 mx3Var2 = new mx3();
                                mx3Var2.l = rk6.p("video/x-flv");
                                mx3Var2.m = rk6.p(MimeTypes.AUDIO_MPEG);
                                mx3Var2.C = 1;
                                mx3Var2.D = i18;
                                dv9.t(mx3Var2, chaVar2);
                                m30Var.d = true;
                            } else if (i17 == 7 || i17 == 8) {
                                String str = i17 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                                mx3 mx3Var3 = new mx3();
                                mx3Var3.l = rk6.p("video/x-flv");
                                mx3Var3.m = rk6.p(str);
                                mx3Var3.C = 1;
                                mx3Var3.D = 8000;
                                dv9.t(mx3Var3, chaVar2);
                                m30Var.d = true;
                            } else if (i17 != 10) {
                                final String str2 = "Audio format not supported: " + m30Var.e;
                                throw new ParserException(str2) { // from class: io.bidmachine.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            m30Var.c = true;
                        }
                        cha chaVar3 = (cha) m30Var.b;
                        if (m30Var.e == 2) {
                            int iA = gl7VarA3.a();
                            chaVar3.a(gl7VarA3, iA, 0);
                            ((cha) m30Var.b).c(j2, 1, iA, 0, null);
                        } else {
                            int iT5 = gl7VarA3.t();
                            if (iT5 == 0 && !m30Var.d) {
                                int iA2 = gl7VarA3.a();
                                byte[] bArr4 = new byte[iA2];
                                gl7VarA3.e(bArr4, 0, iA2);
                                x xVarE0 = hya.e0(new b31(bArr4, iA2, 2, (byte) 0), false);
                                mx3 mx3Var4 = new mx3();
                                mx3Var4.l = rk6.p("video/x-flv");
                                mx3Var4.m = rk6.p(MimeTypes.AUDIO_AAC);
                                mx3Var4.j = xVarE0.c;
                                mx3Var4.C = xVarE0.b;
                                mx3Var4.D = xVarE0.a;
                                mx3Var4.p = Collections.singletonList(bArr4);
                                dv9.t(mx3Var4, chaVar3);
                                m30Var.d = true;
                            } else if (m30Var.e != 10 || iT5 == 1) {
                                int iA3 = gl7VarA3.a();
                                chaVar3.a(gl7VarA3, iA3, 0);
                                ((cha) m30Var.b).c(j2, 1, iA3, 0, null);
                            }
                            z = false;
                        }
                        z = true;
                    }
                    if (!this.f2887h && z) {
                        this.f2887h = true;
                        if (d79Var.c == C.TIME_UNSET) {
                            j3 = -this.m;
                        } else {
                            j3 = 0;
                        }
                        this.f2888i = j3;
                    }
                    this.j = 4;
                    this.g = 2;
                    if (z3) {
                        return 0;
                    }
                }
                j2 = j;
                i2 = this.k;
                if (i2 == 8) {
                    int i19 = 4;
                    if (i2 != 9) {
                        if (i2 == 18) {
                        }
                        di3Var.skipFully(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (i2 == 18) {
                        }
                        di3Var.skipFully(this.l);
                        z = false;
                        z3 = false;
                    }
                } else {
                    int i110 = 4;
                    if (i2 != 9) {
                        if (i2 == 18) {
                        }
                        di3Var.skipFully(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (i2 == 18) {
                        }
                        di3Var.skipFully(this.l);
                        z = false;
                        z3 = false;
                    }
                }
                if (!this.f2887h) {
                    this.f2887h = true;
                    if (d79Var.c == C.TIME_UNSET) {
                        j3 = -this.m;
                    } else {
                        j3 = 0;
                    }
                    this.f2888i = j3;
                }
                this.j = 4;
                this.g = 2;
                if (z3) {
                    return 0;
                }
            }
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        gl7 gl7Var = this.a;
        y72 y72Var = (y72) di3Var;
        y72Var.peekFully(gl7Var.a, 0, 3, false);
        gl7Var.F(0);
        if (gl7Var.w() == 4607062) {
            y72Var.peekFully(gl7Var.a, 0, 2, false);
            gl7Var.F(0);
            if ((gl7Var.z() & 250) == 0) {
                y72Var.peekFully(gl7Var.a, 0, 4, false);
                gl7Var.F(0);
                int iG = gl7Var.g();
                y72Var.f = 0;
                y72Var.b(iG, false);
                y72Var.peekFully(gl7Var.a, 0, 4, false);
                gl7Var.F(0);
                if (gl7Var.g() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.f2887h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
