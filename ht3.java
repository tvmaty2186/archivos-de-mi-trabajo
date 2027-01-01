package defpackage;

import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ht3 implements ci3 {
    public final hl7 a = new hl7(4);
    public final hl7 b = new hl7(9);
    public final hl7 c = new hl7(11);
    public final hl7 d = new hl7();
    public final e79 e;
    public gi3 f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2954i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public n30 o;
    public t5b p;

    public ht3() {
        e79 e79Var = new e79(new a33(), 9);
        e79Var.c = C.TIME_UNSET;
        e79Var.d = new long[0];
        e79Var.e = new long[0];
        this.e = e79Var;
        this.g = 1;
    }

    public final hl7 a(ei3 ei3Var) {
        int i2 = this.l;
        hl7 hl7Var = this.d;
        byte[] bArr = hl7Var.a;
        if (i2 > bArr.length) {
            hl7Var.y(new byte[Math.max(bArr.length * 2, i2)], 0);
        } else {
            hl7Var.A(0);
        }
        hl7Var.z(this.l);
        ei3Var.readFully(hl7Var.a, 0, this.l);
        return hl7Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0288  */
    /* JADX WARN: Code duplicated, block: B:102:0x0290  */
    /* JADX WARN: Code duplicated, block: B:139:0x0363  */
    /* JADX WARN: Code duplicated, block: B:145:0x037c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0380  */
    /* JADX WARN: Code duplicated, block: B:185:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0162  */
    /* JADX WARN: Code duplicated, block: B:94:0x0274  */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException {
        long j;
        long j2;
        int i2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        long j4;
        int i3;
        jna.i(this.f);
        while (true) {
            int i4 = this.g;
            if (i4 == 1) {
                hl7 hl7Var = this.b;
                if (!((z72) ei3Var).readFully(hl7Var.a, 0, 9, true)) {
                    return -1;
                }
                hl7Var.A(0);
                hl7Var.B(4);
                int iQ = hl7Var.q();
                boolean z4 = (iQ & 4) != 0;
                boolean z5 = (iQ & 1) != 0;
                if (z4 && this.o == null) {
                    i3 = 9;
                    this.o = new n30(this.f.mo564track(8, 1), 9);
                } else {
                    i3 = 9;
                }
                if (z5 && this.p == null) {
                    this.p = new t5b(this.f.mo564track(i3, 2));
                }
                this.f.endTracks();
                this.j = hl7Var.d() - 5;
                this.g = 2;
            } else if (i4 == 2) {
                ((z72) ei3Var).skipFully(this.j);
                this.j = 0;
                this.g = 3;
            } else if (i4 == 3) {
                hl7 hl7Var2 = this.c;
                if (!((z72) ei3Var).readFully(hl7Var2.a, 0, 11, true)) {
                    return -1;
                }
                hl7Var2.A(0);
                this.k = hl7Var2.q();
                this.l = hl7Var2.s();
                this.m = hl7Var2.s();
                this.m = (((long) (hl7Var2.q() << 24)) | this.m) * 1000;
                hl7Var2.B(3);
                this.g = 4;
            } else {
                if (i4 != 4) {
                    g0.e();
                    return 0;
                }
                boolean z6 = this.f2953h;
                e79 e79Var = this.e;
                if (z6) {
                    j = this.f2954i + this.m;
                } else {
                    if (e79Var.c == C.TIME_UNSET) {
                        j2 = 0;
                    } else {
                        j = this.m;
                    }
                    i2 = this.k;
                    if (i2 == 8 || this.o == null) {
                        int i5 = 4;
                        if (i2 == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (i2 == 18 || this.n) {
                                ((z72) ei3Var).skipFully(this.l);
                                z = false;
                                z2 = false;
                            } else {
                                hl7 hl7VarA = a(ei3Var);
                                e79Var.getClass();
                                if (hl7VarA.q() == 2 && "onMetaData".equals(e79.L(hl7VarA)) && hl7VarA.a() != 0 && hl7VarA.q() == 8) {
                                    HashMap mapK = e79.K(hl7VarA);
                                    Object obj = mapK.get("duration");
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            e79Var.c = (long) (dDoubleValue * 1000000.0d);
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
                                            e79Var.d = new long[size];
                                            e79Var.e = new long[size];
                                            for (int i6 = 0; i6 < size; i6++) {
                                                Object obj5 = list.get(i6);
                                                Object obj6 = list2.get(i6);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    e79Var.d = new long[0];
                                                    e79Var.e = new long[0];
                                                    break;
                                                }
                                                e79Var.d[i6] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                e79Var.e[i6] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j5 = e79Var.c;
                                if (j5 != C.TIME_UNSET) {
                                    this.f.h(new dx4(e79Var.e, e79Var.d, j5));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.h(new oa0(C.TIME_UNSET));
                                this.n = true;
                            }
                            t5b t5bVar = this.p;
                            hl7 hl7VarA2 = a(ei3Var);
                            t5bVar.getClass();
                            int iQ2 = hl7VarA2.q();
                            int i7 = (iQ2 >> 4) & 15;
                            int i8 = iQ2 & 15;
                            if (i8 != 7) {
                                final String strH = dv9.h("Video format not supported: ", i8);
                                throw new ParserException(strH) { // from class: com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            t5bVar.f4178h = i7;
                            if (i7 != 5) {
                                hl7 hl7Var3 = t5bVar.c;
                                dha dhaVar = (dha) t5bVar.b;
                                hl7 hl7Var4 = t5bVar.d;
                                int iQ3 = hl7VarA2.q();
                                byte[] bArr = hl7VarA2.a;
                                j3 = -9223372036854775807L;
                                int i9 = hl7VarA2.b;
                                int i10 = i9 + 1;
                                hl7VarA2.b = i10;
                                int i11 = ((bArr[i9] & 255) << 24) >> 8;
                                int i12 = i9 + 2;
                                hl7VarA2.b = i12;
                                int i13 = i11 | ((bArr[i10] & 255) << 8);
                                hl7VarA2.b = i9 + 3;
                                long j6 = (((long) ((bArr[i12] & 255) | i13)) * 1000) + j2;
                                if (iQ3 != 0 || t5bVar.f) {
                                    if (iQ3 == 1 && t5bVar.f) {
                                        int i14 = t5bVar.f4178h == 1 ? 1 : 0;
                                        if (t5bVar.g || i14 != 0) {
                                            byte[] bArr2 = hl7Var4.a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i15 = 4 - t5bVar.e;
                                            int i16 = 0;
                                            while (hl7VarA2.a() > 0) {
                                                hl7VarA2.c(hl7Var4.a, i15, t5bVar.e);
                                                hl7Var4.A(0);
                                                int iT = hl7Var4.t();
                                                hl7Var3.A(0);
                                                dhaVar.d(i5, hl7Var3);
                                                dhaVar.d(iT, hl7VarA2);
                                                i16 = i16 + 4 + iT;
                                                i5 = 4;
                                            }
                                            ((dha) t5bVar.b).c(j6, i14, i16, 0, null);
                                            t5bVar.g = true;
                                            z3 = true;
                                        }
                                    }
                                    z = z3;
                                    z2 = true;
                                } else {
                                    byte[] bArr3 = new byte[hl7VarA2.a()];
                                    hl7 hl7Var5 = new hl7(bArr3);
                                    hl7VarA2.c(bArr3, 0, hl7VarA2.a());
                                    ka0 ka0VarA = ka0.a(hl7Var5);
                                    t5bVar.e = ka0VarA.b;
                                    nx3 nx3Var = new nx3();
                                    nx3Var.k = "video/avc";
                                    nx3Var.f3762h = ka0VarA.f;
                                    nx3Var.p = ka0VarA.c;
                                    nx3Var.q = ka0VarA.d;
                                    nx3Var.t = ka0VarA.e;
                                    nx3Var.m = ka0VarA.a;
                                    dhaVar.b(new ox3(nx3Var));
                                    t5bVar.f = true;
                                }
                                z3 = false;
                                if (z3) {
                                }
                                z2 = true;
                            } else {
                                j3 = -9223372036854775807L;
                            }
                            z2 = true;
                        }
                    } else {
                        if (!this.n) {
                            this.f.h(new oa0(C.TIME_UNSET));
                            this.n = true;
                        }
                        n30 n30Var = this.o;
                        hl7 hl7VarA3 = a(ei3Var);
                        dha dhaVar2 = (dha) n30Var.b;
                        if (n30Var.c) {
                            hl7VarA3.B(1);
                        } else {
                            int iQ4 = hl7VarA3.q();
                            int i17 = (iQ4 >> 4) & 15;
                            n30Var.e = i17;
                            if (i17 == 2) {
                                int i18 = n30.f[(iQ4 >> 2) & 3];
                                nx3 nx3Var2 = new nx3();
                                nx3Var2.k = MimeTypes.AUDIO_MPEG;
                                nx3Var2.x = 1;
                                nx3Var2.y = i18;
                                dhaVar2.b(new ox3(nx3Var2));
                                n30Var.d = true;
                            } else if (i17 == 7 || i17 == 8) {
                                String str = i17 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                                nx3 nx3Var3 = new nx3();
                                nx3Var3.k = str;
                                nx3Var3.x = 1;
                                nx3Var3.y = 8000;
                                dhaVar2.b(new ox3(nx3Var3));
                                n30Var.d = true;
                            } else if (i17 != 10) {
                                final String str2 = "Audio format not supported: " + n30Var.e;
                                throw new ParserException(str2) { // from class: com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            n30Var.c = true;
                        }
                        dha dhaVar3 = (dha) n30Var.b;
                        if (n30Var.e == 2) {
                            int iA = hl7VarA3.a();
                            dhaVar3.d(iA, hl7VarA3);
                            ((dha) n30Var.b).c(j2, 1, iA, 0, null);
                        } else {
                            int iQ5 = hl7VarA3.q();
                            if (iQ5 != 0 || n30Var.d) {
                                if (n30Var.e != 10 || iQ5 == 1) {
                                    int iA2 = hl7VarA3.a();
                                    dhaVar3.d(iA2, hl7VarA3);
                                    ((dha) n30Var.b).c(j2, 1, iA2, 0, null);
                                }
                                z2 = true;
                                j3 = -9223372036854775807L;
                            } else {
                                int iA3 = hl7VarA3.a();
                                byte[] bArr4 = new byte[iA3];
                                hl7VarA3.c(bArr4, 0, iA3);
                                x xVarO = tv.O(new b31(bArr4, iA3, 3, (byte) 0), false);
                                nx3 nx3Var4 = new nx3();
                                nx3Var4.k = MimeTypes.AUDIO_AAC;
                                nx3Var4.f3762h = xVarO.c;
                                nx3Var4.x = xVarO.b;
                                nx3Var4.y = xVarO.a;
                                nx3Var4.m = Collections.singletonList(bArr4);
                                dhaVar3.b(new ox3(nx3Var4));
                                n30Var.d = true;
                            }
                            z = false;
                            z2 = true;
                            j3 = -9223372036854775807L;
                        }
                        z = true;
                        z2 = true;
                        j3 = -9223372036854775807L;
                    }
                    if (!this.f2953h && z) {
                        this.f2953h = true;
                        if (e79Var.c == j3) {
                            j4 = -this.m;
                        } else {
                            j4 = 0;
                        }
                        this.f2954i = j4;
                    }
                    this.j = 4;
                    this.g = 2;
                    if (z2) {
                        return 0;
                    }
                }
                j2 = j;
                i2 = this.k;
                if (i2 == 8) {
                    int i19 = 4;
                    if (i2 == 9) {
                        j3 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        } else {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        }
                    } else {
                        j3 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        } else {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        }
                    }
                } else {
                    int i110 = 4;
                    if (i2 == 9) {
                        j3 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        } else {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        }
                    } else {
                        j3 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        } else {
                            ((z72) ei3Var).skipFully(this.l);
                            z = false;
                            z2 = false;
                        }
                    }
                }
                if (!this.f2953h) {
                    this.f2953h = true;
                    if (e79Var.c == j3) {
                        j4 = -this.m;
                    } else {
                        j4 = 0;
                    }
                    this.f2954i = j4;
                }
                this.j = 4;
                this.g = 2;
                if (z2) {
                    return 0;
                }
            }
        }
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.f = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        hl7 hl7Var = this.a;
        z72 z72Var = (z72) ei3Var;
        z72Var.peekFully(hl7Var.a, 0, 3, false);
        hl7Var.A(0);
        if (hl7Var.s() == 4607062) {
            z72Var.peekFully(hl7Var.a, 0, 2, false);
            hl7Var.A(0);
            if ((hl7Var.v() & 250) == 0) {
                z72Var.peekFully(hl7Var.a, 0, 4, false);
                hl7Var.A(0);
                int iD = hl7Var.d();
                z72Var.f = 0;
                z72Var.c(iD, false);
                z72Var.peekFully(hl7Var.a, 0, 4, false);
                hl7Var.A(0);
                if (hl7Var.d() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.f2953h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
