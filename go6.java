package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class go6 implements ci3 {
    public final a33 e;
    public gi3 f;
    public dha g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dha f2879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2880i;
    public Metadata j;
    public long l;
    public long m;
    public int n;
    public v99 o;
    public boolean p;
    public boolean q;
    public long r;
    public final hl7 a = new hl7(10);
    public final so6 b = new so6(1);
    public final m64 c = new m64();
    public long k = C.TIME_UNSET;
    public final gz6 d = new gz6(26);

    public go6() {
        a33 a33Var = new a33();
        this.e = a33Var;
        this.f2879h = a33Var;
    }

    public final qn1 a(ei3 ei3Var, boolean z) {
        hl7 hl7Var = this.a;
        ei3Var.peekFully(hl7Var.a, 0, 4);
        hl7Var.A(0);
        int iD = hl7Var.d();
        so6 so6Var = this.b;
        so6Var.a(iD);
        return new qn1(ei3Var.getLength(), so6Var.g, so6Var.d, ei3Var.getPosition(), z);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0217  */
    /* JADX WARN: Code duplicated, block: B:107:0x021e  */
    /* JADX WARN: Code duplicated, block: B:111:0x022a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0231  */
    /* JADX WARN: Code duplicated, block: B:115:0x0239  */
    /* JADX WARN: Code duplicated, block: B:119:0x0253 A[EDGE_INSN: B:119:0x0253->B:120:0x0258 BREAK  A[LOOP:1: B:112:0x022f->B:118:0x0250]] */
    /* JADX WARN: Code duplicated, block: B:11:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x026d A[LOOP:2: B:121:0x026b->B:122:0x026d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0293 A[LOOP:0: B:106:0x021c->B:124:0x0293, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0297 A[EDGE_INSN: B:125:0x0297->B:126:0x029a BREAK  A[LOOP:0: B:106:0x021c->B:124:0x0293]] */
    /* JADX WARN: Code duplicated, block: B:128:0x029e  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:136:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:13:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0306  */
    /* JADX WARN: Code duplicated, block: B:142:0x030f  */
    /* JADX WARN: Code duplicated, block: B:145:0x031b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0329  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0398  */
    /* JADX WARN: Code duplicated, block: B:166:0x039a  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:173:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:176:0x03be  */
    /* JADX WARN: Code duplicated, block: B:186:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:190:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:65:0x013b A[PHI: r11 r34
      0x013b: PHI (r11v7 so6) = (r11v5 so6), (r11v5 so6), (r11v5 so6), (r11v15 so6) binds: [B:97:0x01f8, B:99:0x01fe, B:101:0x0203, B:64:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r34v10 v99) = (r34v1 v99), (r34v1 v99), (r34v1 v99), (r34v15 v99) binds: [B:97:0x01f8, B:99:0x01fe, B:101:0x0203, B:64:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws Throwable {
        so6 so6Var;
        int i2;
        int i3;
        long j;
        v99 v99Var;
        hl7 hl7Var;
        hl7 hl7Var2;
        Throwable th;
        long j2;
        long j3;
        int iA;
        int i4;
        int iD;
        hl7 hl7Var3;
        int i5;
        int i6;
        int i7;
        int iD2;
        m64 m64Var;
        z72 z72Var;
        int iD3;
        v99 v99VarA;
        int i8;
        int i9;
        int iT;
        owb owbVar;
        Metadata metadata;
        long j4;
        kl6 kl6Var;
        v99 v99VarA2;
        int length;
        int i10;
        Metadata.Entry entry;
        MlltFrame mlltFrame;
        long jY;
        int length2;
        long[] jArr;
        long[] jArr2;
        long j5;
        long j6;
        int i11;
        int length3;
        int i12;
        Metadata.Entry entry2;
        TextInformationFrame textInformationFrame;
        int iQ;
        go6 go6Var = this;
        ei3 ei3Var2 = ei3Var;
        jna.i(go6Var.g);
        int i13 = iya.a;
        int i14 = go6Var.f2880i;
        so6 so6Var2 = go6Var.b;
        if (i14 == 0) {
            try {
                go6Var.f(ei3Var2, false);
                v99Var = go6Var.o;
                hl7Var = go6Var.a;
                if (v99Var == null) {
                    hl7Var3 = new hl7(so6Var2.d);
                    j = 1000000;
                    ((z72) ei3Var2).peekFully(hl7Var3.a, 0, so6Var2.d, false);
                    i5 = so6Var2.b & 1;
                    i6 = so6Var2.f;
                    i7 = 21;
                    if (i5 != 0) {
                        if (i6 != 1) {
                            i7 = 36;
                        }
                    } else if (i6 == 1) {
                        i7 = 13;
                    }
                    th = null;
                    if (hl7Var3.c >= i7 + 4) {
                        hl7Var3.A(i7);
                        iD2 = hl7Var3.d();
                        if (iD2 != 1483304551 && iD2 != 1231971951) {
                            if (hl7Var3.c >= 40) {
                                hl7Var3.A(36);
                                if (hl7Var3.d() == 1447187017) {
                                    iD2 = 1447187017;
                                } else {
                                    iD2 = 0;
                                }
                            } else {
                                iD2 = 0;
                            }
                        }
                    } else if (hl7Var3.c >= 40) {
                        hl7Var3.A(36);
                        if (hl7Var3.d() == 1447187017) {
                            iD2 = 1447187017;
                        } else {
                            iD2 = 0;
                        }
                    } else {
                        iD2 = 0;
                    }
                    m64Var = go6Var.c;
                    if (iD2 != 1483304551 || iD2 == 1231971951) {
                        so6Var = so6Var2;
                        z72Var = (z72) ei3Var;
                        long j7 = z72Var.c;
                        long j8 = z72Var.d;
                        int i15 = so6Var.f4136h;
                        int i16 = so6Var.e;
                        iD3 = hl7Var3.d();
                        if ((iD3 & 1) == 1 || (iT = hl7Var3.t()) == 0) {
                            v99VarA = null;
                        } else {
                            long jD = iya.D(iT, ((long) i15) * 1000000, i16);
                            if ((iD3 & 6) != 6) {
                                owbVar = new owb(j8, so6Var.d, jD, -1L, null);
                            } else {
                                long jR = hl7Var3.r();
                                long[] jArr3 = new long[100];
                                for (int i17 = 0; i17 < 100; i17++) {
                                    jArr3[i17] = hl7Var3.q();
                                }
                                if (j7 != -1 && j7 != j8 + jR) {
                                    hw6.u0();
                                }
                                owbVar = new owb(j8, so6Var.d, jD, jR, jArr3);
                            }
                            v99VarA = owbVar;
                        }
                        if (v99VarA != null && (m64Var.a == -1 || m64Var.b == -1)) {
                            z72Var.f = 0;
                            z72Var.c(i7 + 141, false);
                            z72Var.peekFully(hl7Var.a, 0, 3, false);
                            hl7Var.A(0);
                            int iS = hl7Var.s();
                            i8 = iS >> 12;
                            i9 = iS & 4095;
                            if (i8 <= 0 || i9 > 0) {
                                m64Var.a = i8;
                                m64Var.b = i9;
                            }
                        }
                        z72Var.skipFully(so6Var.d);
                        if (v99VarA == null && !v99VarA.isSeekable() && iD2 == 1231971951) {
                            go6Var = this;
                            ei3Var2 = ei3Var;
                            v99VarA = go6Var.a(ei3Var2, false);
                        } else {
                            go6Var = this;
                            ei3Var2 = ei3Var;
                        }
                    } else if (iD2 == 1447187017) {
                        z72 z72Var2 = (z72) ei3Var2;
                        long j9 = z72Var2.c;
                        long j10 = z72Var2.d;
                        hl7Var3.B(10);
                        int iD4 = hl7Var3.d();
                        if (iD4 <= 0) {
                            v99VarA = null;
                            so6Var = so6Var2;
                        } else {
                            int i18 = so6Var2.e;
                            long jD2 = iya.D(iD4, ((long) (i18 >= 32000 ? 1152 : 576)) * 1000000, i18);
                            int iV = hl7Var3.v();
                            int iV2 = hl7Var3.v();
                            int iV3 = hl7Var3.v();
                            hl7Var3.B(2);
                            long j11 = ((long) so6Var2.d) + j10;
                            long[] jArr4 = new long[iV];
                            long[] jArr5 = new long[iV];
                            int i19 = 0;
                            while (true) {
                                if (i19 >= iV) {
                                    if (j9 != -1 && j9 != j10) {
                                        hw6.u0();
                                    }
                                    v99VarA = new l0b(jArr4, jArr5, jD2, j10);
                                    break;
                                }
                                jArr4[i19] = (((long) i19) * jD2) / ((long) iV);
                                jArr5[i19] = Math.max(j10, j11);
                                if (iV3 == 1) {
                                    iQ = hl7Var3.q();
                                } else if (iV3 == 2) {
                                    iQ = hl7Var3.v();
                                } else if (iV3 == 3) {
                                    iQ = hl7Var3.s();
                                } else {
                                    if (iV3 != 4) {
                                        v99VarA = null;
                                        break;
                                    }
                                    iQ = hl7Var3.t();
                                }
                                j10 += ((long) iV2) * ((long) iQ);
                                i19++;
                            }
                            so6Var = so6Var2;
                        }
                        z72Var2.skipFully(so6Var.d);
                        go6Var = this;
                        ei3Var2 = ei3Var;
                    } else {
                        so6Var = so6Var2;
                        ((z72) ei3Var).f = 0;
                        go6Var = this;
                        ei3Var2 = ei3Var;
                        v99VarA = null;
                    }
                    metadata = go6Var.j;
                    z72 z72Var3 = (z72) ei3Var2;
                    j4 = z72Var3.d;
                    if (metadata != null) {
                        hl7Var2 = hl7Var;
                        kl6Var = null;
                        break;
                    }
                    length = metadata.length();
                    i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            hl7Var2 = hl7Var;
                            kl6Var = null;
                            break;
                        }
                        entry = metadata.get(i10);
                        if (entry instanceof MlltFrame) {
                            mlltFrame = (MlltFrame) entry;
                            if (metadata != null) {
                                jY = C.TIME_UNSET;
                                break;
                            }
                            length3 = metadata.length();
                            i12 = 0;
                            while (true) {
                                if (i12 < length3) {
                                    jY = C.TIME_UNSET;
                                    break;
                                }
                                entry2 = metadata.get(i12);
                                if (entry2 instanceof TextInformationFrame) {
                                    textInformationFrame = (TextInformationFrame) entry2;
                                    if (textInformationFrame.id.equals("TLEN")) {
                                        jY = iya.y(Long.parseLong(textInformationFrame.value));
                                        break;
                                    }
                                }
                                i12++;
                            }
                            length2 = mlltFrame.bytesDeviations.length;
                            int i20 = length2 + 1;
                            jArr = new long[i20];
                            jArr2 = new long[i20];
                            jArr[0] = j4;
                            jArr2[0] = 0;
                            j5 = 0;
                            j6 = j4;
                            i11 = 1;
                            while (i11 <= length2) {
                                int i21 = i11 - 1;
                                j6 += (long) (mlltFrame.bytesBetweenReference + mlltFrame.bytesDeviations[i21]);
                                j5 += (long) (mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i21]);
                                jArr[i11] = j6;
                                jArr2[i11] = j5;
                                i11++;
                                hl7Var = hl7Var;
                            }
                            hl7Var2 = hl7Var;
                            kl6Var = new kl6(jArr, jArr2, jY);
                            break;
                        }
                        i10++;
                    }
                    if (go6Var.p) {
                        v99VarA2 = new t99(C.TIME_UNSET);
                    } else {
                        if (kl6Var != null) {
                            v99VarA = kl6Var;
                        } else if (v99VarA == null) {
                            v99VarA = null;
                        }
                        if (v99VarA != null) {
                            v99VarA.isSeekable();
                            v99VarA2 = v99VarA;
                        } else {
                            v99VarA2 = go6Var.a(ei3Var2, false);
                        }
                    }
                    go6Var.o = v99VarA2;
                    go6Var.f.h(v99VarA2);
                    dha dhaVar = go6Var.f2879h;
                    nx3 nx3Var = new nx3();
                    nx3Var.k = so6Var.c;
                    nx3Var.l = 4096;
                    nx3Var.x = so6Var.f;
                    nx3Var.y = so6Var.e;
                    nx3Var.A = m64Var.a;
                    nx3Var.B = m64Var.b;
                    nx3Var.f3763i = go6Var.j;
                    dhaVar.b(new ox3(nx3Var));
                    go6Var.m = z72Var3.d;
                } else {
                    so6Var = so6Var2;
                    hl7Var2 = hl7Var;
                    th = null;
                    j = 1000000;
                    j2 = go6Var.m;
                    if (j2 != 0) {
                        j3 = ((z72) ei3Var2).d;
                        if (j3 < j2) {
                            ((z72) ei3Var2).skipFully((int) (j2 - j3));
                        }
                    }
                }
                if (go6Var.n == 0) {
                    ((z72) ei3Var2).f = 0;
                    if (e(ei3Var)) {
                        i2 = -1;
                        i3 = -1;
                    } else {
                        hl7Var2.A(0);
                        iD = hl7Var2.d();
                        if (((-128000) & iD) == (((long) go6Var.f2880i) & (-128000)) || mq5.B(iD) == -1) {
                            ((z72) ei3Var2).skipFully(1);
                            go6Var.f2880i = 0;
                        } else {
                            so6Var.a(iD);
                            if (go6Var.k == C.TIME_UNSET) {
                                go6Var.k = go6Var.o.getTimeUs(((z72) ei3Var2).d);
                            }
                            go6Var.n = so6Var.d;
                            v99 v99Var2 = go6Var.o;
                            if (v99Var2 instanceof fx4) {
                                fx4 fx4Var = (fx4) v99Var2;
                                if (!fx4Var.b((((go6Var.l + ((long) so6Var.f4136h)) * j) / ((long) so6Var.e)) + go6Var.k)) {
                                    throw th;
                                }
                                if (go6Var.q && fx4Var.b(go6Var.r)) {
                                    go6Var.q = false;
                                    go6Var.f2879h = go6Var.g;
                                }
                            }
                            iA = go6Var.f2879h.a(ei3Var2, go6Var.n, true);
                            if (iA == -1) {
                                i2 = -1;
                                i3 = -1;
                            } else {
                                i4 = go6Var.n - iA;
                                go6Var.n = i4;
                                if (i4 <= 0) {
                                    go6Var.f2879h.c(go6Var.k + ((go6Var.l * j) / ((long) so6Var.e)), 1, so6Var.d, 0, null);
                                    go6Var.l += (long) so6Var.f4136h;
                                    go6Var.n = 0;
                                    i3 = 0;
                                    i2 = -1;
                                }
                            }
                        }
                        i2 = -1;
                        i3 = 0;
                    }
                } else {
                    iA = go6Var.f2879h.a(ei3Var2, go6Var.n, true);
                    if (iA == -1) {
                        i2 = -1;
                        i3 = -1;
                    } else {
                        i4 = go6Var.n - iA;
                        go6Var.n = i4;
                        if (i4 <= 0) {
                            i2 = -1;
                            i3 = 0;
                        } else {
                            go6Var.f2879h.c(go6Var.k + ((go6Var.l * j) / ((long) so6Var.e)), 1, so6Var.d, 0, null);
                            go6Var.l += (long) so6Var.f4136h;
                            go6Var.n = 0;
                            i3 = 0;
                            i2 = -1;
                        }
                    }
                }
            } catch (EOFException unused) {
                so6Var = so6Var2;
                i2 = -1;
                i3 = -1;
                j = 1000000;
            }
        } else {
            v99Var = go6Var.o;
            hl7Var = go6Var.a;
            if (v99Var == null) {
                hl7Var3 = new hl7(so6Var2.d);
                j = 1000000;
                ((z72) ei3Var2).peekFully(hl7Var3.a, 0, so6Var2.d, false);
                i5 = so6Var2.b & 1;
                i6 = so6Var2.f;
                i7 = 21;
                if (i5 != 0) {
                    if (i6 != 1) {
                        i7 = 36;
                    }
                } else if (i6 == 1) {
                    i7 = 13;
                }
                th = null;
                if (hl7Var3.c >= i7 + 4) {
                    hl7Var3.A(i7);
                    iD2 = hl7Var3.d();
                    if (iD2 != 1483304551) {
                        if (hl7Var3.c >= 40) {
                            hl7Var3.A(36);
                            if (hl7Var3.d() == 1447187017) {
                                iD2 = 1447187017;
                            } else {
                                iD2 = 0;
                            }
                        } else {
                            iD2 = 0;
                        }
                    }
                } else if (hl7Var3.c >= 40) {
                    hl7Var3.A(36);
                    if (hl7Var3.d() == 1447187017) {
                        iD2 = 1447187017;
                    } else {
                        iD2 = 0;
                    }
                } else {
                    iD2 = 0;
                }
                m64Var = go6Var.c;
                if (iD2 != 1483304551) {
                    so6Var = so6Var2;
                    z72Var = (z72) ei3Var;
                    long j12 = z72Var.c;
                    long j13 = z72Var.d;
                    int i110 = so6Var.f4136h;
                    int i111 = so6Var.e;
                    iD3 = hl7Var3.d();
                    if ((iD3 & 1) == 1) {
                        v99VarA = null;
                    } else {
                        v99VarA = null;
                    }
                    if (v99VarA != null) {
                        z72Var.f = 0;
                        z72Var.c(i7 + 141, false);
                        z72Var.peekFully(hl7Var.a, 0, 3, false);
                        hl7Var.A(0);
                        int iS2 = hl7Var.s();
                        i8 = iS2 >> 12;
                        i9 = iS2 & 4095;
                        if (i8 <= 0) {
                            m64Var.a = i8;
                            m64Var.b = i9;
                        } else {
                            m64Var.a = i8;
                            m64Var.b = i9;
                        }
                    }
                    z72Var.skipFully(so6Var.d);
                    if (v99VarA == null) {
                        go6Var = this;
                        ei3Var2 = ei3Var;
                    } else {
                        go6Var = this;
                        ei3Var2 = ei3Var;
                    }
                } else {
                    so6Var = so6Var2;
                    z72Var = (z72) ei3Var;
                    long j14 = z72Var.c;
                    long j15 = z72Var.d;
                    int i112 = so6Var.f4136h;
                    int i113 = so6Var.e;
                    iD3 = hl7Var3.d();
                    if ((iD3 & 1) == 1) {
                        v99VarA = null;
                    } else {
                        v99VarA = null;
                    }
                    if (v99VarA != null) {
                        z72Var.f = 0;
                        z72Var.c(i7 + 141, false);
                        z72Var.peekFully(hl7Var.a, 0, 3, false);
                        hl7Var.A(0);
                        int iS3 = hl7Var.s();
                        i8 = iS3 >> 12;
                        i9 = iS3 & 4095;
                        if (i8 <= 0) {
                            m64Var.a = i8;
                            m64Var.b = i9;
                        } else {
                            m64Var.a = i8;
                            m64Var.b = i9;
                        }
                    }
                    z72Var.skipFully(so6Var.d);
                    if (v99VarA == null) {
                        go6Var = this;
                        ei3Var2 = ei3Var;
                    } else {
                        go6Var = this;
                        ei3Var2 = ei3Var;
                    }
                }
                metadata = go6Var.j;
                z72 z72Var4 = (z72) ei3Var2;
                j4 = z72Var4.d;
                if (metadata != null) {
                    hl7Var2 = hl7Var;
                    kl6Var = null;
                    break;
                }
                length = metadata.length();
                i10 = 0;
                while (true) {
                    if (i10 < length) {
                        hl7Var2 = hl7Var;
                        kl6Var = null;
                        break;
                    }
                    entry = metadata.get(i10);
                    if (entry instanceof MlltFrame) {
                        mlltFrame = (MlltFrame) entry;
                        if (metadata != null) {
                            jY = C.TIME_UNSET;
                            break;
                        }
                        length3 = metadata.length();
                        i12 = 0;
                        while (true) {
                            if (i12 < length3) {
                                jY = C.TIME_UNSET;
                                break;
                            }
                            entry2 = metadata.get(i12);
                            if (entry2 instanceof TextInformationFrame) {
                                textInformationFrame = (TextInformationFrame) entry2;
                                if (textInformationFrame.id.equals("TLEN")) {
                                    jY = iya.y(Long.parseLong(textInformationFrame.value));
                                    break;
                                }
                            }
                            i12++;
                        }
                        length2 = mlltFrame.bytesDeviations.length;
                        int i22 = length2 + 1;
                        jArr = new long[i22];
                        jArr2 = new long[i22];
                        jArr[0] = j4;
                        jArr2[0] = 0;
                        j5 = 0;
                        j6 = j4;
                        i11 = 1;
                        while (i11 <= length2) {
                            int i23 = i11 - 1;
                            j6 += (long) (mlltFrame.bytesBetweenReference + mlltFrame.bytesDeviations[i23]);
                            j5 += (long) (mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i23]);
                            jArr[i11] = j6;
                            jArr2[i11] = j5;
                            i11++;
                            hl7Var = hl7Var;
                        }
                        hl7Var2 = hl7Var;
                        kl6Var = new kl6(jArr, jArr2, jY);
                        break;
                    }
                    i10++;
                }
                if (go6Var.p) {
                    v99VarA2 = new t99(C.TIME_UNSET);
                } else {
                    if (kl6Var != null) {
                        v99VarA = kl6Var;
                    } else if (v99VarA == null) {
                        v99VarA = null;
                    }
                    if (v99VarA != null) {
                        v99VarA.isSeekable();
                        v99VarA2 = v99VarA;
                    } else {
                        v99VarA2 = go6Var.a(ei3Var2, false);
                    }
                }
                go6Var.o = v99VarA2;
                go6Var.f.h(v99VarA2);
                dha dhaVar2 = go6Var.f2879h;
                nx3 nx3Var2 = new nx3();
                nx3Var2.k = so6Var.c;
                nx3Var2.l = 4096;
                nx3Var2.x = so6Var.f;
                nx3Var2.y = so6Var.e;
                nx3Var2.A = m64Var.a;
                nx3Var2.B = m64Var.b;
                nx3Var2.f3763i = go6Var.j;
                dhaVar2.b(new ox3(nx3Var2));
                go6Var.m = z72Var4.d;
            } else {
                so6Var = so6Var2;
                hl7Var2 = hl7Var;
                th = null;
                j = 1000000;
                j2 = go6Var.m;
                if (j2 != 0) {
                    j3 = ((z72) ei3Var2).d;
                    if (j3 < j2) {
                        ((z72) ei3Var2).skipFully((int) (j2 - j3));
                    }
                }
            }
            if (go6Var.n == 0) {
                ((z72) ei3Var2).f = 0;
                if (e(ei3Var)) {
                    i2 = -1;
                    i3 = -1;
                } else {
                    hl7Var2.A(0);
                    iD = hl7Var2.d();
                    if (((-128000) & iD) == (((long) go6Var.f2880i) & (-128000))) {
                    }
                    ((z72) ei3Var2).skipFully(1);
                    go6Var.f2880i = 0;
                    i2 = -1;
                    i3 = 0;
                }
            } else {
                iA = go6Var.f2879h.a(ei3Var2, go6Var.n, true);
                if (iA == -1) {
                    i2 = -1;
                    i3 = -1;
                } else {
                    i4 = go6Var.n - iA;
                    go6Var.n = i4;
                    if (i4 <= 0) {
                        i2 = -1;
                        i3 = 0;
                    } else {
                        go6Var.f2879h.c(go6Var.k + ((go6Var.l * j) / ((long) so6Var.e)), 1, so6Var.d, 0, null);
                        go6Var.l += (long) so6Var.f4136h;
                        go6Var.n = 0;
                        i3 = 0;
                        i2 = -1;
                    }
                }
            }
        }
        if (i3 == i2) {
            v99 v99Var3 = go6Var.o;
            if (v99Var3 instanceof fx4) {
                if (v99Var3.getDurationUs() != ((go6Var.l * j) / ((long) so6Var.e)) + go6Var.k) {
                    v99 v99Var4 = go6Var.o;
                    ((fx4) v99Var4).getClass();
                    go6Var.f.h(v99Var4);
                }
            }
        }
        return i3;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.f = gi3Var;
        dha dhaVarMo564track = gi3Var.mo564track(0, 1);
        this.g = dhaVarMo564track;
        this.f2879h = dhaVarMo564track;
        this.f.endTracks();
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        return f(ei3Var, true);
    }

    public final boolean e(ei3 ei3Var) {
        v99 v99Var = this.o;
        if (v99Var != null) {
            long jA = v99Var.a();
            if (jA == -1 || ei3Var.getPeekPosition() <= jA - 4) {
            }
            return true;
        }
        try {
            return !ei3Var.peekFully(this.a.a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean f(ei3 ei3Var, boolean z) throws ParserException, EOFException {
        int peekPosition;
        int i2;
        int iB;
        int i3 = z ? 32768 : 131072;
        ei3Var.resetPeekPosition();
        if (ei3Var.getPosition() == 0) {
            hl7 hl7Var = (hl7) this.d.b;
            Metadata metadataH0 = null;
            int i4 = 0;
            while (true) {
                try {
                    ei3Var.peekFully(hl7Var.a, 0, 10);
                    hl7Var.A(0);
                    if (hl7Var.s() != 4801587) {
                        break;
                    }
                    hl7Var.B(3);
                    int iP = hl7Var.p();
                    int i5 = iP + 10;
                    if (metadataH0 == null) {
                        byte[] bArr = new byte[i5];
                        System.arraycopy(hl7Var.a, 0, bArr, 0, 10);
                        ei3Var.peekFully(bArr, 10, iP);
                        metadataH0 = new qr4(null).h0(i5, bArr);
                    } else {
                        ei3Var.advancePeekPosition(iP);
                    }
                    i4 += i5;
                } catch (EOFException unused) {
                }
            }
            ei3Var.resetPeekPosition();
            ei3Var.advancePeekPosition(i4);
            this.j = metadataH0;
            if (metadataH0 != null) {
                this.c.b(metadataH0);
            }
            peekPosition = (int) ei3Var.getPeekPosition();
            if (!z) {
                ei3Var.skipFully(peekPosition);
            }
            i2 = 0;
        } else {
            peekPosition = 0;
            i2 = 0;
        }
        int i6 = i2;
        int i7 = i6;
        while (true) {
            if (e(ei3Var)) {
                if (i6 > 0) {
                    break;
                }
                zg0.g();
                return false;
            }
            hl7 hl7Var2 = this.a;
            hl7Var2.A(0);
            int iD = hl7Var2.d();
            if ((i2 == 0 || ((-128000) & iD) == (((long) i2) & (-128000))) && (iB = mq5.B(iD)) != -1) {
                i6++;
                if (i6 != 1) {
                    if (i6 == 4) {
                        break;
                    }
                } else {
                    this.b.a(iD);
                    i2 = iD;
                }
                ei3Var.advancePeekPosition(iB - 4);
            } else {
                int i8 = i7 + 1;
                if (i7 == i3) {
                    if (z) {
                        return false;
                    }
                    throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                }
                if (z) {
                    ei3Var.resetPeekPosition();
                    ei3Var.advancePeekPosition(peekPosition + i8);
                } else {
                    ei3Var.skipFully(1);
                }
                i6 = 0;
                i7 = i8;
                i2 = 0;
            }
        }
        if (z) {
            ei3Var.skipFully(peekPosition + i7);
        } else {
            ei3Var.resetPeekPosition();
        }
        this.f2880i = i2;
        return true;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.f2880i = 0;
        this.k = C.TIME_UNSET;
        this.l = 0L;
        this.n = 0;
        this.r = j2;
        v99 v99Var = this.o;
        if (!(v99Var instanceof fx4) || ((fx4) v99Var).b(j2)) {
            return;
        }
        this.q = true;
        this.f2879h = this.e;
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
