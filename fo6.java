package defpackage;

import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.io.EOFException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fo6 implements bi3 {
    public final long a;
    public final gl7 b;
    public final so6 c;
    public final l64 d;
    public final ab6 e;
    public final yn2 f;
    public fi3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public cha f2780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public cha f2781i;
    public int j;
    public uj6 k;
    public long l;
    public long m;
    public long n;
    public long o;
    public int p;
    public u99 q;
    public boolean r;
    public boolean s;
    public long t;

    public fo6(long j) {
        this.a = j;
        this.b = new gl7(10);
        this.c = new so6(0);
        this.d = new l64();
        this.l = C.TIME_UNSET;
        this.e = new ab6(29);
        yn2 yn2Var = new yn2();
        this.f = yn2Var;
        this.f2781i = yn2Var;
        this.o = -1L;
    }

    public final void a() {
        u99 u99Var = this.q;
        if ((u99Var instanceof pn1) && ((pn1) u99Var).isSeekable()) {
            long j = this.o;
            if (j == -1 || j == this.q.a()) {
                return;
            }
            pn1 pn1Var = (pn1) this.q;
            this.q = new pn1(this.o, pn1Var.f3896i, pn1Var.j, pn1Var.f3895h, pn1Var.k);
            fi3 fi3Var = this.g;
            fi3Var.getClass();
            fi3Var.f(this.q);
            this.f2780h.getClass();
            this.q.getDurationUs();
        }
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.g = fi3Var;
        cha chaVarTrack = fi3Var.track(0, 1);
        this.f2780h = chaVarTrack;
        this.f2781i = chaVarTrack;
        this.g.endTracks();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0237  */
    /* JADX WARN: Code duplicated, block: B:106:0x0244  */
    /* JADX WARN: Code duplicated, block: B:112:0x0258  */
    /* JADX WARN: Code duplicated, block: B:115:0x025e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0262  */
    /* JADX WARN: Code duplicated, block: B:119:0x0268  */
    /* JADX WARN: Code duplicated, block: B:122:0x028a  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:138:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    /* JADX WARN: Code duplicated, block: B:209:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:213:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:71:0x018a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x0198  */
    /* JADX WARN: Code duplicated, block: B:77:0x019f A[LOOP:4: B:76:0x019d->B:77:0x019f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws Throwable {
        Throwable th;
        int i2;
        int i3;
        long j;
        long j2;
        int iB;
        int i4;
        int i5;
        int iG;
        int iG2;
        int iX;
        long jV;
        long[] jArr;
        int i6;
        int i7;
        long j3;
        int i8;
        int i9;
        long position;
        int i10;
        long length;
        long jU;
        long j4;
        u99 pn1Var;
        long jU2;
        int i11;
        long[] jArr2;
        int i12;
        jl6 jl6Var;
        u99 pn1Var2;
        long jO;
        int iT;
        bxb.n(this.f2780h);
        int i13 = jya.a;
        int i14 = this.j;
        so6 so6Var = this.c;
        if (i14 == 0) {
            try {
                g(di3Var, false);
            } catch (EOFException unused) {
                th = null;
                i2 = -1;
                i3 = -1;
                j = 1000000;
            }
        }
        u99 u99Var = this.q;
        gl7 gl7Var = this.b;
        if (u99Var == null) {
            gl7 gl7Var2 = new gl7(so6Var.d);
            j = 1000000;
            di3Var.peekFully(gl7Var2.a, 0, so6Var.d);
            int i15 = so6Var.b & 1;
            int i16 = so6Var.f;
            th = null;
            if (i15 != 0) {
                if (i16 != 1) {
                    i5 = 36;
                } else {
                    i5 = 21;
                }
            } else if (i16 != 1) {
                i5 = 21;
            } else {
                i5 = 13;
            }
            j2 = 0;
            if (gl7Var2.c >= i5 + 4) {
                gl7Var2.F(i5);
                iG = gl7Var2.g();
                if (iG != 1483304551 && iG != 1231971951) {
                    if (gl7Var2.c >= 40) {
                        gl7Var2.F(36);
                        if (gl7Var2.g() == 1447187017) {
                            iG = 1447187017;
                        } else {
                            iG = 0;
                        }
                    } else {
                        iG = 0;
                    }
                }
            } else if (gl7Var2.c >= 40) {
                gl7Var2.F(36);
                if (gl7Var2.g() == 1447187017) {
                    iG = 1447187017;
                } else {
                    iG = 0;
                }
            } else {
                iG = 0;
            }
            l64 l64Var = this.d;
            if (iG == 1231971951) {
                iG2 = gl7Var2.g();
                if ((iG2 & 1) != 0) {
                    iX = gl7Var2.x();
                } else {
                    iX = -1;
                }
                if ((iG2 & 2) != 0) {
                    jV = gl7Var2.v();
                } else {
                    jV = -1;
                }
                if ((iG2 & 4) == 4) {
                    jArr2 = new long[100];
                    i12 = 0;
                    for (i11 = 100; i12 < i11; i11 = 100) {
                        long[] jArr3 = jArr2;
                        jArr3[i12] = gl7Var2.t();
                        i12++;
                        jArr2 = jArr3;
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iG2 & 8) != 0) {
                    gl7Var2.G(4);
                }
                if (gl7Var2.a() >= 24) {
                    gl7Var2.G(21);
                    int iW = gl7Var2.w();
                    i7 = (16773120 & iW) >> 12;
                    i6 = iW & 4095;
                } else {
                    i6 = -1;
                    i7 = -1;
                }
                j3 = iX;
                i8 = so6Var.d;
                int i17 = so6Var.e;
                i9 = so6Var.g;
                int i18 = so6Var.f4136h;
                if ((l64Var.a != -1 || l64Var.b == -1) && i7 != -1 && i6 != -1) {
                    l64Var.a = i7;
                    l64Var.b = i6;
                }
                position = di3Var.getPosition();
                if (di3Var.getLength() != -1 || jV == -1) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    long j5 = position + jV;
                    if (di3Var.getLength() != j5) {
                        te6.k0("Mp3Extractor", "Data size mismatch between stream (" + di3Var.getLength() + ") and Xing frame (" + j5 + "), using Xing value.");
                    }
                }
                di3Var.skipFully(so6Var.d);
                if (iG == 1483304551) {
                    if (j3 != -1 || j3 == 0) {
                        jU2 = -9223372036854775807L;
                    } else {
                        jU2 = jya.U(i17, (j3 * ((long) i18)) - 1);
                    }
                    if (jU2 == C.TIME_UNSET) {
                        pn1Var = null;
                    } else {
                        pn1Var = (jV != -1 || jArr == null) ? new nwb(position, i8, jU2, i10, -1L, null) : new nwb(position, i8, jU2, i10, jV, jArr);
                    }
                } else {
                    length = di3Var.getLength();
                    if (j3 != -1 || j3 == 0) {
                        jU = -9223372036854775807L;
                    } else {
                        jU = jya.U(i17, (((long) i18) * j3) - 1);
                    }
                    if (jU != C.TIME_UNSET) {
                        if (jV != -1) {
                            length = position + jV;
                            j4 = jV - ((long) i8);
                        } else if (length != -1) {
                            j4 = (length - position) - ((long) i8);
                        } else {
                            pn1Var = null;
                        }
                        long j6 = length;
                        long j7 = j4;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        pn1Var = new pn1(j6, a.b(jya.W(j7, 8000000L, jU, roundingMode)), a.b(mq5.s(j7, j3, roundingMode)), position + ((long) i8), false);
                    } else {
                        pn1Var = null;
                    }
                }
            } else {
                if (iG == 1447187017) {
                    long length2 = di3Var.getLength();
                    long position2 = di3Var.getPosition();
                    gl7Var2.G(6);
                    long jG = ((long) so6Var.d) + position2 + ((long) gl7Var2.g());
                    int iG3 = gl7Var2.g();
                    if (iG3 <= 0) {
                        pn1Var = null;
                        break;
                    }
                    long jU3 = jya.U(so6Var.e, (((long) iG3) * ((long) so6Var.f4136h)) - 1);
                    int iZ = gl7Var2.z();
                    int iZ2 = gl7Var2.z();
                    int iZ3 = gl7Var2.z();
                    gl7Var2.G(2);
                    long j8 = position2 + ((long) so6Var.d);
                    long[] jArr4 = new long[iZ];
                    long[] jArr5 = new long[iZ];
                    int i19 = 0;
                    while (true) {
                        if (i19 >= iZ) {
                            long[] jArr6 = jArr4;
                            long[] jArr7 = jArr5;
                            if (length2 != -1 && length2 != jG) {
                                StringBuilder sbR = ij6.r(length2, "VBRI data size mismatch: ", ", ");
                                sbR.append(jG);
                                te6.J0(sbR.toString());
                            }
                            if (jG != j8) {
                                StringBuilder sbR2 = ij6.r(jG, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                sbR2.append(j8);
                                sbR2.append("\nSeeking will be inaccurate.");
                                te6.J0(sbR2.toString());
                                jG = Math.max(jG, j8);
                            }
                            pn1Var = new k0b(jArr6, jArr7, jU3, jG, so6Var.g);
                            break;
                        }
                        long[] jArr8 = jArr4;
                        long[] jArr9 = jArr5;
                        jArr8[i19] = (((long) i19) * jU3) / ((long) iZ);
                        jArr9[i19] = j8;
                        if (iZ3 == 1) {
                            iT = gl7Var2.t();
                        } else if (iZ3 == 2) {
                            iT = gl7Var2.z();
                        } else if (iZ3 == 3) {
                            iT = gl7Var2.w();
                        } else {
                            if (iZ3 != 4) {
                                pn1Var = null;
                                break;
                            }
                            iT = gl7Var2.x();
                        }
                        j8 += ((long) iZ2) * ((long) iT);
                        i19++;
                        iZ3 = iZ3;
                        jArr4 = jArr8;
                        jArr5 = jArr9;
                    }
                    di3Var.skipFully(so6Var.d);
                } else if (iG != 1483304551) {
                    di3Var.resetPeekPosition();
                    pn1Var = null;
                } else {
                    iG2 = gl7Var2.g();
                    if ((iG2 & 1) != 0) {
                        iX = gl7Var2.x();
                    } else {
                        iX = -1;
                    }
                    if ((iG2 & 2) != 0) {
                        jV = gl7Var2.v();
                    } else {
                        jV = -1;
                    }
                    if ((iG2 & 4) == 4) {
                        jArr2 = new long[100];
                        i12 = 0;
                        while (i12 < i11) {
                            long[] jArr10 = jArr2;
                            jArr10[i12] = gl7Var2.t();
                            i12++;
                            jArr2 = jArr10;
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iG2 & 8) != 0) {
                        gl7Var2.G(4);
                    }
                    if (gl7Var2.a() >= 24) {
                        gl7Var2.G(21);
                        int iW2 = gl7Var2.w();
                        i7 = (16773120 & iW2) >> 12;
                        i6 = iW2 & 4095;
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                    j3 = iX;
                    i8 = so6Var.d;
                    int i110 = so6Var.e;
                    i9 = so6Var.g;
                    int i111 = so6Var.f4136h;
                    if (l64Var.a != -1) {
                        l64Var.a = i7;
                        l64Var.b = i6;
                    } else {
                        l64Var.a = i7;
                        l64Var.b = i6;
                    }
                    position = di3Var.getPosition();
                    if (di3Var.getLength() != -1) {
                        i10 = i9;
                    } else {
                        i10 = i9;
                    }
                    di3Var.skipFully(so6Var.d);
                    if (iG == 1483304551) {
                        if (j3 != -1) {
                            jU2 = -9223372036854775807L;
                        } else {
                            jU2 = -9223372036854775807L;
                        }
                        if (jU2 == C.TIME_UNSET) {
                            pn1Var = null;
                        } else if (jV != -1) {
                        }
                    } else {
                        length = di3Var.getLength();
                        if (j3 != -1) {
                            jU = -9223372036854775807L;
                        } else {
                            jU = -9223372036854775807L;
                        }
                        if (jU != C.TIME_UNSET) {
                            if (jV != -1) {
                                length = position + jV;
                                j4 = jV - ((long) i8);
                            } else if (length != -1) {
                                j4 = (length - position) - ((long) i8);
                            } else {
                                pn1Var = null;
                            }
                            long j9 = length;
                            long j10 = j4;
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            pn1Var = new pn1(j9, a.b(jya.W(j10, 8000000L, jU, roundingMode2)), a.b(mq5.s(j10, j3, roundingMode2)), position + ((long) i8), false);
                        } else {
                            pn1Var = null;
                        }
                    }
                }
                l64Var = l64Var;
            }
            uj6 uj6Var = this.k;
            long position3 = di3Var.getPosition();
            if (uj6Var == null) {
                jl6Var = null;
                break;
            }
            tj6[] tj6VarArr = uj6Var.a;
            int length3 = tj6VarArr.length;
            int i20 = 0;
            while (true) {
                if (i20 >= length3) {
                    jl6Var = null;
                    break;
                }
                tj6 tj6Var = tj6VarArr[i20];
                if (tj6Var instanceof il6) {
                    il6 il6Var = (il6) tj6Var;
                    int[] iArr = il6Var.e;
                    if (uj6Var == null) {
                        jO = -9223372036854775807L;
                        break;
                    }
                    tj6[] tj6VarArr2 = uj6Var.a;
                    int length4 = tj6VarArr2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= length4) {
                            jO = -9223372036854775807L;
                            break;
                        }
                        tj6 tj6Var2 = tj6VarArr2[i21];
                        if (tj6Var2 instanceof baa) {
                            baa baaVar = (baa) tj6Var2;
                            if (baaVar.a.equals("TLEN")) {
                                jO = jya.O(Long.parseLong((String) baaVar.c.get(0)));
                                break;
                            }
                        }
                        i21++;
                    }
                    int length5 = iArr.length;
                    int i22 = length5 + 1;
                    long[] jArr11 = new long[i22];
                    long[] jArr12 = new long[i22];
                    jArr11[0] = position3;
                    jArr12[0] = 0;
                    long j11 = 0;
                    int i23 = 1;
                    while (i23 <= length5) {
                        int i24 = i23 - 1;
                        long j12 = position3 + ((long) (il6Var.c + iArr[i24]));
                        j11 += (long) (il6Var.d + il6Var.f[i24]);
                        jArr11[i23] = j12;
                        jArr12[i23] = j11;
                        i23++;
                        length5 = length5;
                        position3 = j12;
                    }
                    jl6Var = new jl6(jArr11, jArr12, jO);
                    break;
                }
                i20++;
            }
            if (this.r) {
                pn1Var2 = new s99(C.TIME_UNSET);
            } else {
                if (jl6Var != null) {
                    pn1Var = jl6Var;
                } else if (pn1Var == null) {
                    pn1Var = null;
                }
                if (pn1Var != null) {
                    pn1Var.isSeekable();
                    pn1Var2 = pn1Var;
                } else {
                    di3Var.peekFully(gl7Var.a, 0, 4);
                    gl7Var.F(0);
                    so6Var.a(gl7Var.g());
                    pn1Var2 = new pn1(di3Var.getLength(), so6Var.g, so6Var.d, di3Var.getPosition(), false);
                }
                cha chaVar = this.f2780h;
                pn1Var2.getDurationUs();
                chaVar.getClass();
            }
            this.q = pn1Var2;
            this.g.f(pn1Var2);
            mx3 mx3Var = new mx3();
            mx3Var.l = rk6.p(MimeTypes.AUDIO_MPEG);
            mx3Var.m = rk6.p(so6Var.c);
            mx3Var.n = 4096;
            mx3Var.C = so6Var.f;
            mx3Var.D = so6Var.e;
            mx3Var.F = l64Var.a;
            mx3Var.G = l64Var.b;
            mx3Var.k = this.k;
            if (this.q.f() != -2147483647) {
                mx3Var.f3678h = this.q.f();
            }
            this.f2781i.d(new b(mx3Var));
            this.n = di3Var.getPosition();
        } else {
            th = null;
            j = 1000000;
            j2 = 0;
            if (this.n != 0) {
                long position4 = di3Var.getPosition();
                long j13 = this.n;
                if (position4 < j13) {
                    di3Var.skipFully((int) (j13 - position4));
                }
            }
        }
        if (this.p == 0) {
            di3Var.resetPeekPosition();
            if (f(di3Var)) {
                i2 = -1;
            } else {
                gl7Var.F(0);
                int iG4 = gl7Var.g();
                if (((-128000) & iG4) != (((long) this.j) & (-128000)) || gf8.w(iG4) == -1) {
                    di3Var.skipFully(1);
                    this.j = 0;
                } else {
                    so6Var.a(iG4);
                    if (this.l == C.TIME_UNSET) {
                        this.l = this.q.getTimeUs(di3Var.getPosition());
                        long j14 = this.a;
                        if (j14 != C.TIME_UNSET) {
                            this.l = (j14 - this.q.getTimeUs(j2)) + this.l;
                        }
                    }
                    this.p = so6Var.d;
                    this.o = di3Var.getPosition() + ((long) so6Var.d);
                    if (this.q instanceof ex4) {
                        long j15 = ((this.m + ((long) so6Var.f4136h)) * j) / ((long) so6Var.e);
                        throw th;
                    }
                    iB = this.f2781i.b(di3Var, this.p, true);
                    if (iB == -1) {
                        i2 = -1;
                    } else {
                        i4 = this.p - iB;
                        this.p = i4;
                        if (i4 <= 0) {
                            this.f2781i.c(((this.m * j) / ((long) so6Var.e)) + this.l, 1, so6Var.d, 0, null);
                            this.m += (long) so6Var.f4136h;
                            this.p = 0;
                            i2 = 0;
                        }
                    }
                }
                i2 = 0;
            }
        } else {
            iB = this.f2781i.b(di3Var, this.p, true);
            if (iB == -1) {
                i2 = -1;
            } else {
                i4 = this.p - iB;
                this.p = i4;
                if (i4 <= 0) {
                    i2 = 0;
                } else {
                    this.f2781i.c(((this.m * j) / ((long) so6Var.e)) + this.l, 1, so6Var.d, 0, null);
                    this.m += (long) so6Var.f4136h;
                    this.p = 0;
                    i2 = 0;
                }
            }
        }
        i3 = -1;
        if (i2 == i3) {
            u99 u99Var2 = this.q;
            if (u99Var2 instanceof ex4) {
                if (u99Var2.getDurationUs() != ((this.m * j) / ((long) so6Var.e)) + this.l) {
                    ((ex4) this.q).getClass();
                    throw th;
                }
            }
        }
        return i2;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        return g(di3Var, true);
    }

    public final boolean f(di3 di3Var) {
        u99 u99Var = this.q;
        if (u99Var != null) {
            long jA = u99Var.a();
            if (jA == -1 || di3Var.getPeekPosition() <= jA - 4) {
            }
            return true;
        }
        try {
            return !di3Var.peekFully(this.b.a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean g(di3 di3Var, boolean z) throws EOFException {
        int peekPosition;
        int i2;
        int iW;
        int i3 = z ? 32768 : 131072;
        di3Var.resetPeekPosition();
        if (di3Var.getPosition() == 0) {
            gl7 gl7Var = (gl7) this.e.b;
            int i4 = 0;
            uj6 uj6VarK0 = null;
            while (true) {
                try {
                    di3Var.peekFully(gl7Var.a, 0, 10);
                    gl7Var.F(0);
                    if (gl7Var.w() != 4801587) {
                        break;
                    }
                    gl7Var.G(3);
                    int iS = gl7Var.s();
                    int i5 = iS + 10;
                    if (uj6VarK0 == null) {
                        byte[] bArr = new byte[i5];
                        System.arraycopy(gl7Var.a, 0, bArr, 0, 10);
                        di3Var.peekFully(bArr, 10, iS);
                        uj6VarK0 = new pr4(null).k0(i5, bArr);
                    } else {
                        di3Var.advancePeekPosition(iS);
                    }
                    i4 += i5;
                } catch (EOFException unused) {
                }
            }
            di3Var.resetPeekPosition();
            di3Var.advancePeekPosition(i4);
            this.k = uj6VarK0;
            if (uj6VarK0 != null) {
                this.d.b(uj6VarK0);
            }
            peekPosition = (int) di3Var.getPeekPosition();
            if (!z) {
                di3Var.skipFully(peekPosition);
            }
            i2 = 0;
        } else {
            peekPosition = 0;
            i2 = 0;
        }
        int i6 = i2;
        int i7 = i6;
        while (true) {
            if (f(di3Var)) {
                if (i6 > 0) {
                    break;
                }
                a();
                zg0.g();
                return false;
            }
            gl7 gl7Var2 = this.b;
            gl7Var2.F(0);
            int iG = gl7Var2.g();
            if ((i2 == 0 || ((-128000) & iG) == (((long) i2) & (-128000))) && (iW = gf8.w(iG)) != -1) {
                i6++;
                if (i6 != 1) {
                    if (i6 == 4) {
                        break;
                    }
                } else {
                    this.c.a(iG);
                    i2 = iG;
                }
                di3Var.advancePeekPosition(iW - 4);
            } else {
                int i8 = i7 + 1;
                if (i7 == i3) {
                    if (z) {
                        return false;
                    }
                    a();
                    zg0.g();
                    return false;
                }
                if (z) {
                    di3Var.resetPeekPosition();
                    di3Var.advancePeekPosition(peekPosition + i8);
                } else {
                    di3Var.skipFully(1);
                }
                i6 = 0;
                i7 = i8;
                i2 = 0;
            }
        }
        if (z) {
            di3Var.skipFully(peekPosition + i7);
        } else {
            di3Var.resetPeekPosition();
        }
        this.j = i2;
        return true;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.j = 0;
        this.l = C.TIME_UNSET;
        this.m = 0L;
        this.p = 0;
        this.t = j2;
        if (this.q instanceof ex4) {
            throw null;
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }

    public fo6(int i2) {
        this(C.TIME_UNSET);
    }
}
