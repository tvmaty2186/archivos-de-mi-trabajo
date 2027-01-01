package defpackage;

import android.util.Pair;
import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u10 {
    public static final byte[] a;

    static {
        int i2 = iya.a;
        a = "OpusHead".getBytes(w51.c);
    }

    public static r10 a(int i2, hl7 hl7Var) {
        hl7Var.A(i2 + 12);
        hl7Var.B(1);
        b(hl7Var);
        hl7Var.B(2);
        int iQ = hl7Var.q();
        if ((iQ & 128) != 0) {
            hl7Var.B(2);
        }
        if ((iQ & 64) != 0) {
            hl7Var.B(hl7Var.q());
        }
        if ((iQ & 32) != 0) {
            hl7Var.B(2);
        }
        hl7Var.B(1);
        b(hl7Var);
        String strC = qk6.c(hl7Var.q());
        if (MimeTypes.AUDIO_MPEG.equals(strC) || MimeTypes.AUDIO_DTS.equals(strC) || MimeTypes.AUDIO_DTS_HD.equals(strC)) {
            return new r10(strC, null, -1L, -1L);
        }
        hl7Var.B(4);
        long jR = hl7Var.r();
        long jR2 = hl7Var.r();
        hl7Var.B(1);
        int iB = b(hl7Var);
        long j = jR2;
        byte[] bArr = new byte[iB];
        hl7Var.c(bArr, 0, iB);
        if (j <= 0) {
            j = -1;
        }
        return new r10(strC, bArr, j, jR > 0 ? jR : -1L);
    }

    public static int b(hl7 hl7Var) {
        int iQ = hl7Var.q();
        int i2 = iQ & 127;
        while ((iQ & 128) == 128) {
            iQ = hl7Var.q();
            i2 = (i2 << 7) | (iQ & 127);
        }
        return i2;
    }

    public static Pair c(hl7 hl7Var, int i2, int i3) throws ParserException {
        rga rgaVar;
        Pair pairCreate;
        int i4;
        int i5;
        int i6 = hl7Var.b;
        while (i6 - i2 < i3) {
            hl7Var.A(i6);
            int iD = hl7Var.d();
            hw6.O("childAtomSize must be positive", iD > 0);
            if (hl7Var.d() == 1936289382) {
                int i7 = i6 + 8;
                int i8 = 0;
                int i9 = -1;
                Integer numValueOf = null;
                String strO = null;
                while (i7 - i6 < iD) {
                    hl7Var.A(i7);
                    int iD2 = hl7Var.d();
                    int iD3 = hl7Var.d();
                    if (iD3 == 1718775137) {
                        numValueOf = Integer.valueOf(hl7Var.d());
                    } else if (iD3 == 1935894637) {
                        hl7Var.B(4);
                        strO = hl7Var.o(4, w51.c);
                    } else if (iD3 == 1935894633) {
                        i9 = i7;
                        i8 = iD2;
                    }
                    i7 += iD2;
                }
                byte[] bArr = null;
                if (C.CENC_TYPE_cenc.equals(strO) || C.CENC_TYPE_cbc1.equals(strO) || C.CENC_TYPE_cens.equals(strO) || C.CENC_TYPE_cbcs.equals(strO)) {
                    hw6.O("frma atom is mandatory", numValueOf != null);
                    hw6.O("schi atom is mandatory", i9 != -1);
                    int i10 = i9 + 8;
                    while (true) {
                        if (i10 - i9 >= i8) {
                            rgaVar = null;
                            break;
                        }
                        hl7Var.A(i10);
                        int iD4 = hl7Var.d();
                        if (hl7Var.d() == 1952804451) {
                            int iF = p10.f(hl7Var.d());
                            hl7Var.B(1);
                            if (iF == 0) {
                                hl7Var.B(1);
                                i5 = 0;
                                i4 = 0;
                            } else {
                                int iQ = hl7Var.q();
                                i4 = iQ & 15;
                                i5 = (iQ & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                            }
                            boolean z = hl7Var.q() == 1;
                            int iQ2 = hl7Var.q();
                            byte[] bArr2 = new byte[16];
                            hl7Var.c(bArr2, 0, 16);
                            if (z && iQ2 == 0) {
                                int iQ3 = hl7Var.q();
                                byte[] bArr3 = new byte[iQ3];
                                hl7Var.c(bArr3, 0, iQ3);
                                bArr = bArr3;
                            }
                            rgaVar = new rga(z, strO, iQ2, bArr2, i5, i4, bArr);
                            break;
                        }
                        i10 += iD4;
                    }
                    hw6.O("tenc atom is mandatory", rgaVar != null);
                    int i11 = iya.a;
                    pairCreate = Pair.create(numValueOf, rgaVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i6 += iD;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0272 A[LOOP:12: B:96:0x0267->B:100:0x0272, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:101:0x0278 A[EDGE_INSN: B:101:0x0278->B:102:0x027a BREAK  A[LOOP:12: B:96:0x0267->B:100:0x0272]] */
    /* JADX WARN: Code duplicated, block: B:103:0x027c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0286  */
    /* JADX WARN: Code duplicated, block: B:112:0x0298  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:141:0x0368  */
    /* JADX WARN: Code duplicated, block: B:144:0x0370  */
    /* JADX WARN: Code duplicated, block: B:146:0x0376  */
    /* JADX WARN: Code duplicated, block: B:149:0x0380 A[LOOP:4: B:147:0x037d->B:149:0x0380, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:155:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:159:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:170:0x0401  */
    /* JADX WARN: Code duplicated, block: B:172:0x0409  */
    /* JADX WARN: Code duplicated, block: B:176:0x0422  */
    /* JADX WARN: Code duplicated, block: B:177:0x0424  */
    /* JADX WARN: Code duplicated, block: B:180:0x042a  */
    /* JADX WARN: Code duplicated, block: B:181:0x042d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0430  */
    /* JADX WARN: Code duplicated, block: B:184:0x0433  */
    /* JADX WARN: Code duplicated, block: B:186:0x0436  */
    /* JADX WARN: Code duplicated, block: B:188:0x043a  */
    /* JADX WARN: Code duplicated, block: B:189:0x043d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0448  */
    /* JADX WARN: Code duplicated, block: B:195:0x0456  */
    /* JADX WARN: Code duplicated, block: B:198:0x0465  */
    /* JADX WARN: Code duplicated, block: B:224:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x024c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x01d9 A[EDGE_INSN: B:230:0x01d9->B:68:0x01d9 BREAK  A[LOOP:10: B:64:0x01c0->B:67:0x01c8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x019e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c8 A[LOOP:10: B:64:0x01c0->B:67:0x01c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01fa A[ADDED_TO_REGION, LOOP:11: B:72:0x01fa->B:74:0x01fe, LOOP_START, PHI: r2 r16 r29
      0x01fa: PHI (r2v8 int) = (r2v1 int), (r2v9 int) binds: [B:71:0x01f8, B:74:0x01fe] A[DONT_GENERATE, DONT_INLINE]
      0x01fa: PHI (r16v6 int) = (r16v2 int), (r16v7 int) binds: [B:71:0x01f8, B:74:0x01fe] A[DONT_GENERATE, DONT_INLINE]
      0x01fa: PHI (r29v3 int) = (r29v1 int), (r29v5 int) binds: [B:71:0x01f8, B:74:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0215  */
    /* JADX WARN: Code duplicated, block: B:81:0x021d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0220  */
    /* JADX WARN: Code duplicated, block: B:85:0x0226  */
    /* JADX WARN: Code duplicated, block: B:87:0x022c  */
    /* JADX WARN: Code duplicated, block: B:90:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0267 A[DONT_INVERT, LOOP:12: B:96:0x0267->B:100:0x0272, LOOP_START, PHI: r16
      0x0267: PHI (r16v3 int) = (r16v2 int), (r16v4 int) binds: [B:95:0x0265, B:100:0x0272] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0269  */
    public static fha d(pga pgaVar, n10 n10Var, m64 m64Var) throws ParserException {
        s10 t10Var;
        boolean z;
        int iT;
        int iT2;
        int i2;
        int iT3;
        int iA;
        int i3;
        s10 s10Var;
        long j;
        hl7 hl7Var;
        long[] jArr;
        long[] jArr2;
        int i4;
        int iT4;
        long j2;
        long[] jArr3;
        int[] iArr;
        long[] jArr4;
        int[] iArr2;
        hl7 hl7Var2;
        int iT5;
        int iD;
        int i5;
        int i6;
        int i7;
        int iT6;
        long j3;
        long j4;
        long j5;
        int[] iArr3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long j6;
        int i8;
        long[] jArr5;
        long[] jArr6;
        long j7;
        boolean zA;
        int i9;
        int nextSampleSize;
        int i10;
        int[] iArr4;
        int[] iArr5;
        long jD;
        int i11;
        int i12;
        int[] iArr6;
        int[] iArr7;
        int i13;
        boolean z2;
        int[] iArr8;
        int[] iArr9;
        int i14;
        boolean z3;
        int i15;
        int i16;
        int i17;
        int[] iArr10;
        int[] iArr11;
        boolean z4;
        boolean z5;
        long[] jArr7;
        int[] iArr12;
        int[] iArr13;
        long[] jArr8;
        int i18;
        int i19;
        long j8;
        long j9;
        int i20;
        boolean z6;
        int i21;
        long[] jArr9;
        int[] iArr14;
        int[] iArr15;
        long j10;
        int i22;
        int i23;
        int i24;
        boolean z7;
        long j11;
        int i25;
        ox3 ox3Var = pgaVar.f;
        o10 o10VarH = n10Var.h(1937011578);
        if (o10VarH != null) {
            t10Var = new ad7(o10VarH, ox3Var);
        } else {
            o10 o10VarH2 = n10Var.h(1937013298);
            if (o10VarH2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            t10Var = new t10(o10VarH2);
        }
        int sampleCount = t10Var.getSampleCount();
        if (sampleCount == 0) {
            return new fha(pgaVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        o10 o10VarH3 = n10Var.h(1937007471);
        if (o10VarH3 == null) {
            o10VarH3 = n10Var.h(1668232756);
            o10VarH3.getClass();
            z = true;
        } else {
            z = false;
        }
        hl7 hl7Var3 = o10VarH3.c;
        o10 o10VarH4 = n10Var.h(1937011555);
        o10VarH4.getClass();
        hl7 hl7Var4 = o10VarH4.c;
        o10 o10VarH5 = n10Var.h(1937011827);
        o10VarH5.getClass();
        hl7 hl7Var5 = o10VarH5.c;
        o10 o10VarH6 = n10Var.h(1937011571);
        hl7 hl7Var6 = o10VarH6 != null ? o10VarH6.c : null;
        o10 o10VarH7 = n10Var.h(1668576371);
        hl7 hl7Var7 = o10VarH7 != null ? o10VarH7.c : null;
        q10 q10Var = new q10(hl7Var4, hl7Var3, z);
        hl7Var5.A(12);
        int iT7 = hl7Var5.t() - 1;
        int iT8 = hl7Var5.t();
        int iT9 = hl7Var5.t();
        if (hl7Var7 != null) {
            hl7Var7.A(12);
            iT = hl7Var7.t();
        } else {
            iT = 0;
        }
        if (hl7Var6 != null) {
            hl7Var6.A(12);
            iT2 = hl7Var6.t();
            if (iT2 > 0) {
                iT3 = hl7Var6.t() - 1;
                i2 = 0;
            } else {
                i2 = 0;
                hl7Var6 = null;
            }
            iA = t10Var.a();
            i3 = pgaVar.b;
            s10Var = t10Var;
            j = pgaVar.c;
            hl7Var = hl7Var7;
            jArr = pgaVar.f3885i;
            jArr2 = pgaVar.f3884h;
            i4 = iT2;
            String str = ox3Var.l;
            int i26 = iT7;
            iT4 = iT8;
            j2 = 0;
            if (iA == -1 && ((MimeTypes.AUDIO_RAW.equals(str) || MimeTypes.AUDIO_MLAW.equals(str) || MimeTypes.AUDIO_ALAW.equals(str)) && i26 == 0 && iT == 0 && i4 == 0)) {
                int i27 = q10Var.b;
                long[] jArr10 = new long[i27];
                int[] iArr16 = new int[i27];
                while (q10Var.a()) {
                    int i28 = q10Var.c;
                    long[] jArr11 = jArr10;
                    int[] iArr17 = iArr16;
                    jArr11[i28] = q10Var.e;
                    iArr17[i28] = q10Var.d;
                    jArr10 = jArr11;
                    iArr16 = iArr17;
                }
                long[] jArr12 = jArr10;
                int[] iArr18 = iArr16;
                long j12 = iT9;
                int i29 = 8192 / iA;
                int i30 = i2;
                int iF = i30;
                while (i30 < i27) {
                    iF += iya.f(iArr18[i30], i29);
                    i30++;
                    iA = iA;
                }
                int i31 = iA;
                long[] jArr13 = new long[iF];
                iArr3 = new int[iF];
                long[] jArr14 = new long[iF];
                iArrCopyOf = new int[iF];
                int i32 = i2;
                int i33 = i32;
                int iMax = i33;
                int i34 = iMax;
                while (i32 < i27) {
                    int i35 = iArr18[i32];
                    long j13 = jArr12[i32];
                    int i36 = i32;
                    int i37 = i35;
                    while (i37 > 0) {
                        int iMin = Math.min(i29, i37);
                        jArr13[i34] = j13;
                        int i38 = i37;
                        int i39 = i31 * iMin;
                        iArr3[i34] = i39;
                        iMax = Math.max(iMax, i39);
                        jArr14[i34] = ((long) i33) * j12;
                        iArrCopyOf[i34] = 1;
                        j13 += (long) iArr3[i34];
                        i33 += iMin;
                        i37 = i38 - iMin;
                        i34++;
                        i27 = i27;
                    }
                    i32 = i36 + 1;
                }
                j5 = j;
                i5 = iMax;
                jArr6 = jArr13;
                jArr5 = jArr14;
                j6 = ((long) i33) * j12;
            } else {
                jArr3 = new long[sampleCount];
                iArr = new int[sampleCount];
                jArr4 = new long[sampleCount];
                iArr2 = new int[sampleCount];
                hl7Var2 = hl7Var6;
                iT5 = iT3;
                iD = i2;
                i5 = iD;
                i6 = i5;
                i7 = i6;
                iT6 = i7;
                j3 = 0;
                j4 = 0;
                while (true) {
                    if (i6 >= sampleCount) {
                        j5 = j;
                        iArr3 = iArr;
                        jArrCopyOf = jArr4;
                        iArrCopyOf = iArr2;
                        break;
                    }
                    j7 = j4;
                    zA = true;
                    while (i7 == 0) {
                        zA = q10Var.a();
                        if (!zA) {
                            break;
                        }
                        j7 = q10Var.e;
                        i7 = q10Var.d;
                        sampleCount = sampleCount;
                        j = j;
                    }
                    i9 = sampleCount;
                    j5 = j;
                    if (!zA) {
                        hw6.u0();
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i6);
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr, i6);
                        jArrCopyOf = Arrays.copyOf(jArr4, i6);
                        iArr3 = iArrCopyOf2;
                        iArrCopyOf = Arrays.copyOf(iArr2, i6);
                        jArr3 = jArrCopyOf2;
                        sampleCount = i6;
                        break;
                    }
                    if (hl7Var != null) {
                        while (iT6 == 0 && iT > 0) {
                            iT6 = hl7Var.t();
                            iD = hl7Var.d();
                            iT--;
                        }
                        iT6--;
                    }
                    jArr3[i6] = j7;
                    nextSampleSize = s10Var.readNextSampleSize();
                    iArr[i6] = nextSampleSize;
                    if (nextSampleSize > i5) {
                        i5 = nextSampleSize;
                    }
                    jArr4[i6] = j3 + ((long) iD);
                    if (hl7Var2 == null) {
                        i10 = 1;
                    } else {
                        i10 = i2;
                    }
                    iArr2[i6] = i10;
                    if (i6 == iT5) {
                        iArr2[i6] = 1;
                        i4--;
                        if (i4 > 0) {
                            hl7Var2.getClass();
                            iT5 = hl7Var2.t() - 1;
                        }
                    }
                    j3 += (long) iT9;
                    iT4--;
                    if (iT4 != 0 && i26 > 0) {
                        i26--;
                        iT4 = hl7Var5.t();
                        iT9 = hl7Var5.d();
                    }
                    j4 = j7 + ((long) iArr[i6]);
                    i7--;
                    i6++;
                    sampleCount = i9;
                    j = j5;
                }
                j6 = j3 + ((long) iD);
                if (hl7Var == null) {
                    i8 = 1;
                    break;
                }
                while (true) {
                    if (iT <= 0) {
                        i8 = 1;
                        break;
                    }
                    if (hl7Var.t() != 0) {
                        i8 = i2;
                        break;
                    }
                    hl7Var.d();
                    iT--;
                }
                if (i4 == 0 || iT4 != 0 || i7 != 0 || i26 != 0 || iT6 != 0 || i8 == 0) {
                    hw6.u0();
                }
                jArr5 = jArrCopyOf;
                jArr6 = jArr3;
            }
            iArr4 = iArr3;
            iArr5 = iArrCopyOf;
            jD = iya.D(j6, 1000000L, pgaVar.c);
            if (jArr2 == null) {
                iya.E(jArr5, j5);
                return new fha(pgaVar, jArr6, iArr4, i5, jArr5, iArr5, jD);
            }
            i11 = sampleCount;
            i12 = i5;
            iArr6 = iArr4;
            iArr7 = iArr5;
            long j14 = j5;
            if (jArr2.length == 1 || i3 != 1 || jArr5.length < 2) {
                j6 = j6;
            } else {
                jArr.getClass();
                long j15 = jArr[i2];
                jArr6 = jArr6;
                iArr6 = iArr6;
                long jD2 = iya.D(jArr2[i2], pgaVar.c, pgaVar.d) + j15;
                int length = jArr5.length - 1;
                int i40 = i2;
                int iH = iya.h(4, i40, length);
                int iH2 = iya.h(jArr5.length - 4, i40, length);
                long j16 = jArr5[i40];
                if (j16 <= j15 && j15 < jArr5[iH] && jArr5[iH2] < jD2 && jD2 <= j6) {
                    long jD3 = iya.D(j15 - j16, ox3Var.z, pgaVar.c);
                    long jD4 = iya.D(j6 - jD2, ox3Var.z, pgaVar.c);
                    if ((jD3 != 0 || jD4 != 0) && jD3 <= 2147483647L && jD4 <= 2147483647L) {
                        m64Var.a = (int) jD3;
                        m64Var.b = (int) jD4;
                        iya.E(jArr5, j14);
                        return new fha(pgaVar, jArr6, iArr6, i12, jArr5, iArr7, iya.D(jArr2[0], 1000000L, pgaVar.d));
                    }
                }
                i12 = i12;
            }
            i13 = 1;
            if (jArr2.length == 1) {
                if (jArr2[0] == 0) {
                    jArr.getClass();
                    j11 = jArr[0];
                    for (i25 = 0; i25 < jArr5.length; i25++) {
                        jArr5[i25] = iya.D(jArr5[i25] - j11, 1000000L, pgaVar.c);
                    }
                    return new fha(pgaVar, jArr6, iArr6, i12, jArr5, iArr7, iya.D(j6 - j11, 1000000L, pgaVar.c));
                }
                i13 = 1;
            }
            if (i3 == i13) {
                z2 = true;
            } else {
                z2 = false;
            }
            iArr8 = new int[jArr2.length];
            iArr9 = new int[jArr2.length];
            jArr.getClass();
            i14 = 0;
            z3 = false;
            i15 = 0;
            i16 = 0;
            while (i14 < jArr2.length) {
                iArr14 = iArr8;
                iArr15 = iArr9;
                j10 = jArr[i14];
                if (j10 != -1) {
                    i22 = i14;
                    boolean z8 = z3;
                    long jD5 = iya.D(jArr2[i14], pgaVar.c, pgaVar.d);
                    iArr14[i22] = iya.e(jArr5, j10, true);
                    iArr15[i22] = iya.b(jArr5, j10 + jD5, z2);
                    while (true) {
                        i23 = iArr14[i22];
                        i24 = iArr15[i22];
                        if (i23 >= i24 || (iArr7[i23] & 1) != 0) {
                            break;
                        }
                        iArr14[i22] = i23 + 1;
                    }
                    int i41 = (i24 - i23) + i15;
                    if (i16 != i23) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z3 = z8 | z7;
                    i16 = i24;
                    i15 = i41;
                } else {
                    i22 = i14;
                }
                i14 = i22 + 1;
                iArr8 = iArr14;
                iArr9 = iArr15;
                i12 = i12;
            }
            i17 = i12;
            iArr10 = iArr8;
            iArr11 = iArr9;
            boolean z9 = z3;
            if (i15 != i11) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z9 | z4;
            if (z5) {
                jArr7 = new long[i15];
            } else {
                jArr7 = jArr6;
            }
            if (z5) {
                iArr12 = new int[i15];
            } else {
                iArr12 = iArr6;
            }
            if (z5) {
                i17 = 0;
            }
            if (z5) {
                iArr13 = new int[i15];
            } else {
                iArr13 = iArr7;
            }
            jArr8 = new long[i15];
            i18 = 0;
            i19 = 0;
            j8 = 0;
            while (i18 < jArr2.length) {
                j9 = jArr[i18];
                long[] jArr15 = jArr2;
                i20 = iArr10[i18];
                z6 = z5;
                i21 = iArr11[i18];
                jArr9 = jArr5;
                if (z6) {
                    int i42 = i21 - i20;
                    System.arraycopy(jArr6, i20, jArr7, i19, i42);
                    System.arraycopy(iArr6, i20, iArr12, i19, i42);
                    System.arraycopy(iArr7, i20, iArr13, i19, i42);
                }
                int i43 = i17;
                while (i20 < i21) {
                    long[] jArr16 = jArr6;
                    int[] iArr19 = iArr6;
                    int[] iArr20 = iArr7;
                    long[] jArr17 = jArr7;
                    long j17 = j2;
                    jArr8[i19] = iya.D(j8, 1000000L, pgaVar.d) + iya.D(Math.max(j17, jArr9[i20] - j9), 1000000L, pgaVar.c);
                    if (!z6 && iArr12[i19] > i43) {
                        i43 = iArr19[i20];
                    }
                    i19++;
                    i20++;
                    j2 = j17;
                    jArr6 = jArr16;
                    iArr6 = iArr19;
                    jArr7 = jArr17;
                    iArr7 = iArr20;
                }
                j8 += jArr15[i18];
                i18++;
                z5 = z6;
                i17 = i43;
                jArr2 = jArr15;
                jArr5 = jArr9;
                jArr6 = jArr6;
                iArr6 = iArr6;
                jArr7 = jArr7;
                iArr7 = iArr7;
            }
            return new fha(pgaVar, jArr7, iArr12, i17, jArr8, iArr13, iya.D(j8, 1000000L, pgaVar.d));
        }
        iT2 = 0;
        i2 = 0;
        iT3 = -1;
        iA = t10Var.a();
        i3 = pgaVar.b;
        s10Var = t10Var;
        j = pgaVar.c;
        hl7Var = hl7Var7;
        jArr = pgaVar.f3885i;
        jArr2 = pgaVar.f3884h;
        i4 = iT2;
        String str2 = ox3Var.l;
        int i210 = iT7;
        iT4 = iT8;
        j2 = 0;
        if (iA == -1) {
            jArr3 = new long[sampleCount];
            iArr = new int[sampleCount];
            jArr4 = new long[sampleCount];
            iArr2 = new int[sampleCount];
            hl7Var2 = hl7Var6;
            iT5 = iT3;
            iD = i2;
            i5 = iD;
            i6 = i5;
            i7 = i6;
            iT6 = i7;
            j3 = 0;
            j4 = 0;
            while (true) {
                if (i6 >= sampleCount) {
                    j5 = j;
                    iArr3 = iArr;
                    jArrCopyOf = jArr4;
                    iArrCopyOf = iArr2;
                    break;
                }
                j7 = j4;
                zA = true;
                while (i7 == 0) {
                    zA = q10Var.a();
                    if (!zA) {
                        break;
                        break;
                    }
                    j7 = q10Var.e;
                    i7 = q10Var.d;
                    sampleCount = sampleCount;
                    j = j;
                }
                i9 = sampleCount;
                j5 = j;
                if (!zA) {
                    hw6.u0();
                    long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i6);
                    int[] iArrCopyOf3 = Arrays.copyOf(iArr, i6);
                    jArrCopyOf = Arrays.copyOf(jArr4, i6);
                    iArr3 = iArrCopyOf3;
                    iArrCopyOf = Arrays.copyOf(iArr2, i6);
                    jArr3 = jArrCopyOf3;
                    sampleCount = i6;
                    break;
                }
                if (hl7Var != null) {
                    while (iT6 == 0) {
                        iT6 = hl7Var.t();
                        iD = hl7Var.d();
                        iT--;
                    }
                    iT6--;
                }
                jArr3[i6] = j7;
                nextSampleSize = s10Var.readNextSampleSize();
                iArr[i6] = nextSampleSize;
                if (nextSampleSize > i5) {
                    i5 = nextSampleSize;
                }
                jArr4[i6] = j3 + ((long) iD);
                if (hl7Var2 == null) {
                    i10 = 1;
                } else {
                    i10 = i2;
                }
                iArr2[i6] = i10;
                if (i6 == iT5) {
                    iArr2[i6] = 1;
                    i4--;
                    if (i4 > 0) {
                        hl7Var2.getClass();
                        iT5 = hl7Var2.t() - 1;
                    }
                }
                j3 += (long) iT9;
                iT4--;
                if (iT4 != 0) {
                }
                j4 = j7 + ((long) iArr[i6]);
                i7--;
                i6++;
                sampleCount = i9;
                j = j5;
            }
            j6 = j3 + ((long) iD);
            if (hl7Var == null) {
                i8 = 1;
                break;
            }
            while (true) {
                if (iT <= 0) {
                    i8 = 1;
                    break;
                }
                if (hl7Var.t() != 0) {
                    i8 = i2;
                    break;
                }
                hl7Var.d();
                iT--;
            }
            if (i4 == 0) {
                hw6.u0();
            } else {
                hw6.u0();
            }
            jArr5 = jArrCopyOf;
            jArr6 = jArr3;
        } else {
            jArr3 = new long[sampleCount];
            iArr = new int[sampleCount];
            jArr4 = new long[sampleCount];
            iArr2 = new int[sampleCount];
            hl7Var2 = hl7Var6;
            iT5 = iT3;
            iD = i2;
            i5 = iD;
            i6 = i5;
            i7 = i6;
            iT6 = i7;
            j3 = 0;
            j4 = 0;
            while (true) {
                if (i6 >= sampleCount) {
                    j5 = j;
                    iArr3 = iArr;
                    jArrCopyOf = jArr4;
                    iArrCopyOf = iArr2;
                    break;
                }
                j7 = j4;
                zA = true;
                while (i7 == 0) {
                    zA = q10Var.a();
                    if (!zA) {
                        break;
                        break;
                    }
                    j7 = q10Var.e;
                    i7 = q10Var.d;
                    sampleCount = sampleCount;
                    j = j;
                }
                i9 = sampleCount;
                j5 = j;
                if (!zA) {
                    hw6.u0();
                    long[] jArrCopyOf4 = Arrays.copyOf(jArr3, i6);
                    int[] iArrCopyOf4 = Arrays.copyOf(iArr, i6);
                    jArrCopyOf = Arrays.copyOf(jArr4, i6);
                    iArr3 = iArrCopyOf4;
                    iArrCopyOf = Arrays.copyOf(iArr2, i6);
                    jArr3 = jArrCopyOf4;
                    sampleCount = i6;
                    break;
                }
                if (hl7Var != null) {
                    while (iT6 == 0) {
                        iT6 = hl7Var.t();
                        iD = hl7Var.d();
                        iT--;
                    }
                    iT6--;
                }
                jArr3[i6] = j7;
                nextSampleSize = s10Var.readNextSampleSize();
                iArr[i6] = nextSampleSize;
                if (nextSampleSize > i5) {
                    i5 = nextSampleSize;
                }
                jArr4[i6] = j3 + ((long) iD);
                if (hl7Var2 == null) {
                    i10 = 1;
                } else {
                    i10 = i2;
                }
                iArr2[i6] = i10;
                if (i6 == iT5) {
                    iArr2[i6] = 1;
                    i4--;
                    if (i4 > 0) {
                        hl7Var2.getClass();
                        iT5 = hl7Var2.t() - 1;
                    }
                }
                j3 += (long) iT9;
                iT4--;
                if (iT4 != 0) {
                }
                j4 = j7 + ((long) iArr[i6]);
                i7--;
                i6++;
                sampleCount = i9;
                j = j5;
            }
            j6 = j3 + ((long) iD);
            if (hl7Var == null) {
                i8 = 1;
                break;
            }
            while (true) {
                if (iT <= 0) {
                    i8 = 1;
                    break;
                }
                if (hl7Var.t() != 0) {
                    i8 = i2;
                    break;
                }
                hl7Var.d();
                iT--;
            }
            if (i4 == 0) {
                hw6.u0();
            } else {
                hw6.u0();
            }
            jArr5 = jArrCopyOf;
            jArr6 = jArr3;
        }
        iArr4 = iArr3;
        iArr5 = iArrCopyOf;
        jD = iya.D(j6, 1000000L, pgaVar.c);
        if (jArr2 == null) {
            iya.E(jArr5, j5);
            return new fha(pgaVar, jArr6, iArr4, i5, jArr5, iArr5, jD);
        }
        i11 = sampleCount;
        i12 = i5;
        iArr6 = iArr4;
        iArr7 = iArr5;
        long j18 = j5;
        if (jArr2.length == 1) {
            j6 = j6;
        } else {
            j6 = j6;
        }
        i13 = 1;
        if (jArr2.length == 1) {
            if (jArr2[0] == 0) {
                jArr.getClass();
                j11 = jArr[0];
                while (i25 < jArr5.length) {
                    jArr5[i25] = iya.D(jArr5[i25] - j11, 1000000L, pgaVar.c);
                }
                return new fha(pgaVar, jArr6, iArr6, i12, jArr5, iArr7, iya.D(j6 - j11, 1000000L, pgaVar.c));
            }
            i13 = 1;
        }
        if (i3 == i13) {
            z2 = true;
        } else {
            z2 = false;
        }
        iArr8 = new int[jArr2.length];
        iArr9 = new int[jArr2.length];
        jArr.getClass();
        i14 = 0;
        z3 = false;
        i15 = 0;
        i16 = 0;
        while (i14 < jArr2.length) {
            iArr14 = iArr8;
            iArr15 = iArr9;
            j10 = jArr[i14];
            if (j10 != -1) {
                i22 = i14;
                boolean z10 = z3;
                long jD6 = iya.D(jArr2[i14], pgaVar.c, pgaVar.d);
                iArr14[i22] = iya.e(jArr5, j10, true);
                iArr15[i22] = iya.b(jArr5, j10 + jD6, z2);
                while (true) {
                    i23 = iArr14[i22];
                    i24 = iArr15[i22];
                    if (i23 >= i24) {
                        break;
                    }
                    break;
                    break;
                    iArr14[i22] = i23 + 1;
                }
                int i44 = (i24 - i23) + i15;
                if (i16 != i23) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z3 = z10 | z7;
                i16 = i24;
                i15 = i44;
            } else {
                i22 = i14;
            }
            i14 = i22 + 1;
            iArr8 = iArr14;
            iArr9 = iArr15;
            i12 = i12;
        }
        i17 = i12;
        iArr10 = iArr8;
        iArr11 = iArr9;
        boolean z11 = z3;
        if (i15 != i11) {
            z4 = true;
        } else {
            z4 = false;
        }
        z5 = z11 | z4;
        if (z5) {
            jArr7 = new long[i15];
        } else {
            jArr7 = jArr6;
        }
        if (z5) {
            iArr12 = new int[i15];
        } else {
            iArr12 = iArr6;
        }
        if (z5) {
            i17 = 0;
        }
        if (z5) {
            iArr13 = new int[i15];
        } else {
            iArr13 = iArr7;
        }
        jArr8 = new long[i15];
        i18 = 0;
        i19 = 0;
        j8 = 0;
        while (i18 < jArr2.length) {
            j9 = jArr[i18];
            long[] jArr18 = jArr2;
            i20 = iArr10[i18];
            z6 = z5;
            i21 = iArr11[i18];
            jArr9 = jArr5;
            if (z6) {
                int i45 = i21 - i20;
                System.arraycopy(jArr6, i20, jArr7, i19, i45);
                System.arraycopy(iArr6, i20, iArr12, i19, i45);
                System.arraycopy(iArr7, i20, iArr13, i19, i45);
            }
            int i46 = i17;
            while (i20 < i21) {
                long[] jArr19 = jArr6;
                int[] iArr110 = iArr6;
                int[] iArr21 = iArr7;
                long[] jArr110 = jArr7;
                long j19 = j2;
                jArr8[i19] = iya.D(j8, 1000000L, pgaVar.d) + iya.D(Math.max(j19, jArr9[i20] - j9), 1000000L, pgaVar.c);
                if (!z6) {
                }
                i19++;
                i20++;
                j2 = j19;
                jArr6 = jArr19;
                iArr6 = iArr110;
                jArr7 = jArr110;
                iArr7 = iArr21;
            }
            j8 += jArr18[i18];
            i18++;
            z5 = z6;
            i17 = i46;
            jArr2 = jArr18;
            jArr5 = jArr9;
            jArr6 = jArr6;
            iArr6 = iArr6;
            jArr7 = jArr7;
            iArr7 = iArr7;
        }
        return new fha(pgaVar, jArr7, iArr12, i17, jArr8, iArr13, iya.D(j8, 1000000L, pgaVar.d));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0216  */
    /* JADX WARN: Code duplicated, block: B:133:0x0273  */
    /* JADX WARN: Code duplicated, block: B:327:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:329:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:330:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:333:0x05df  */
    /* JADX WARN: Code duplicated, block: B:336:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:338:0x0601  */
    /* JADX WARN: Code duplicated, block: B:344:0x061c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0641  */
    /* JADX WARN: Code duplicated, block: B:349:0x0665 A[PHI: r26 r43 r51
      0x0665: PHI (r26v14 ox3) = (r26v9 ox3), (r26v15 ox3) binds: [B:392:0x07be, B:348:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0665: PHI (r43v12 java.lang.Object) = (r43v10 java.lang.Object), (r43v13 java.lang.Object) binds: [B:392:0x07be, B:348:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0665: PHI (r51v10 java.lang.String) = (r51v6 java.lang.String), (r51v11 java.lang.String) binds: [B:392:0x07be, B:348:0x0661] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:350:0x0669  */
    /* JADX WARN: Code duplicated, block: B:352:0x0670  */
    /* JADX WARN: Code duplicated, block: B:354:0x0699  */
    /* JADX WARN: Code duplicated, block: B:366:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:369:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:371:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:373:0x0701  */
    /* JADX WARN: Code duplicated, block: B:374:0x0705  */
    /* JADX WARN: Code duplicated, block: B:376:0x0720  */
    /* JADX WARN: Code duplicated, block: B:378:0x0725 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x0727  */
    /* JADX WARN: Code duplicated, block: B:382:0x0745  */
    /* JADX WARN: Code duplicated, block: B:384:0x074a  */
    /* JADX WARN: Code duplicated, block: B:385:0x0768  */
    /* JADX WARN: Code duplicated, block: B:387:0x076d  */
    /* JADX WARN: Code duplicated, block: B:388:0x0788  */
    /* JADX WARN: Code duplicated, block: B:390:0x078d  */
    /* JADX WARN: Code duplicated, block: B:391:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:393:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:396:0x0813  */
    /* JADX WARN: Code duplicated, block: B:398:0x0822  */
    /* JADX WARN: Code duplicated, block: B:400:0x0825  */
    /* JADX WARN: Code duplicated, block: B:402:0x0829  */
    /* JADX WARN: Code duplicated, block: B:404:0x082c  */
    /* JADX WARN: Code duplicated, block: B:408:0x0835  */
    /* JADX WARN: Code duplicated, block: B:410:0x083e  */
    /* JADX WARN: Code duplicated, block: B:411:0x0840  */
    /* JADX WARN: Code duplicated, block: B:415:0x084e A[LOOP:4: B:406:0x0831->B:415:0x084e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:418:0x0857  */
    /* JADX WARN: Code duplicated, block: B:420:0x0861  */
    /* JADX WARN: Code duplicated, block: B:422:0x0869  */
    /* JADX WARN: Code duplicated, block: B:423:0x0880  */
    /* JADX WARN: Code duplicated, block: B:426:0x088b  */
    /* JADX WARN: Code duplicated, block: B:428:0x0891  */
    /* JADX WARN: Code duplicated, block: B:435:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:440:0x0914  */
    /* JADX WARN: Code duplicated, block: B:442:0x091e  */
    /* JADX WARN: Code duplicated, block: B:444:0x0928  */
    /* JADX WARN: Code duplicated, block: B:445:0x092c  */
    /* JADX WARN: Code duplicated, block: B:447:0x093f  */
    /* JADX WARN: Code duplicated, block: B:449:0x0946  */
    /* JADX WARN: Code duplicated, block: B:452:0x0954  */
    /* JADX WARN: Code duplicated, block: B:453:0x0957  */
    /* JADX WARN: Code duplicated, block: B:455:0x095c  */
    /* JADX WARN: Code duplicated, block: B:456:0x095e  */
    /* JADX WARN: Code duplicated, block: B:460:0x097f  */
    /* JADX WARN: Code duplicated, block: B:462:0x098e  */
    /* JADX WARN: Code duplicated, block: B:466:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:467:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:470:0x09b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:471:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:473:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:476:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:479:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:481:0x09f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:482:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:484:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:487:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:489:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:616:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c94  */
    /* JADX WARN: Code duplicated, block: B:619:0x0cc4  */
    /* JADX WARN: Code duplicated, block: B:621:0x0cca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:624:0x0ccf  */
    /* JADX WARN: Code duplicated, block: B:627:0x0cd7  */
    /* JADX WARN: Code duplicated, block: B:628:0x0cdc  */
    /* JADX WARN: Code duplicated, block: B:631:0x0ce4  */
    /* JADX WARN: Code duplicated, block: B:637:0x0d36  */
    /* JADX WARN: Code duplicated, block: B:639:0x0d41  */
    /* JADX WARN: Code duplicated, block: B:641:0x0d4a  */
    /* JADX WARN: Code duplicated, block: B:642:0x0d4e  */
    /* JADX WARN: Code duplicated, block: B:644:0x0d68  */
    /* JADX WARN: Code duplicated, block: B:646:0x0d6b  */
    /* JADX WARN: Code duplicated, block: B:647:0x0d70  */
    /* JADX WARN: Code duplicated, block: B:650:0x0d78  */
    /* JADX WARN: Code duplicated, block: B:651:0x0d7d  */
    /* JADX WARN: Code duplicated, block: B:654:0x0d8a A[LOOP:7: B:643:0x0d66->B:654:0x0d8a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:659:0x0da1  */
    /* JADX WARN: Code duplicated, block: B:661:0x0db1  */
    /* JADX WARN: Code duplicated, block: B:664:0x0dba  */
    /* JADX WARN: Code duplicated, block: B:665:0x0dbe  */
    /* JADX WARN: Code duplicated, block: B:668:0x0de1  */
    /* JADX WARN: Code duplicated, block: B:669:0x0de6  */
    /* JADX WARN: Code duplicated, block: B:675:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x0d91 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x0823 A[EDGE_INSN: B:691:0x0823->B:399:0x0823 BREAK  A[LOOP:4: B:406:0x0831->B:415:0x084e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0c89 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0150  */
    /* JADX WARN: Code duplicated, block: B:81:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x0164  */
    /* JADX WARN: Code duplicated, block: B:88:0x0198  */
    /* JADX WARN: Code duplicated, block: B:89:0x019b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0208  */
    /* JADX WARN: Code duplicated, block: B:98:0x0212  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v103 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57, types: [com.google.android.exoplayer2.drm.DrmInitData] */
    /* JADX WARN: Type inference failed for: r1v21, types: [r10] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v132 */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v135 */
    /* JADX WARN: Type inference failed for: r2v136 */
    /* JADX WARN: Type inference failed for: r2v137 */
    /* JADX WARN: Type inference failed for: r2v74, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r30v1, types: [long[]] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [long[]] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r43v4, types: [java.lang.String] */
    public static ArrayList e(n10 n10Var, m64 m64Var, long j, DrmInitData drmInitData, boolean z, boolean z2, q44 q44Var) {
        int i2;
        long jD;
        long jR;
        int i3;
        int i4;
        long j2;
        hl7 hl7Var;
        int i5;
        long jR2;
        int iF;
        int i6;
        int i7;
        Pair pairCreate;
        hl7 hl7Var2;
        String str;
        int iD;
        rga[] rgaVarArr;
        long j3;
        int i8;
        int i9;
        int i10;
        ox3 ox3Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i11;
        int i12;
        n10 n10Var2;
        Pair pair;
        int i13;
        rga[] rgaVarArr2;
        ?? r31;
        ?? r30;
        Object pgaVar;
        n10 n10VarG;
        o10 o10VarH;
        hl7 hl7Var3;
        int iF2;
        int iT;
        long[] jArr;
        long[] jArr2;
        int i14;
        Pair pairCreate2;
        long jR3;
        long jD2;
        int i15;
        int iD2;
        boolean z3;
        int i16;
        String str2;
        int iD3;
        int i17;
        int i18;
        int i19;
        int iV;
        int iV2;
        int i20;
        int i21;
        int i22;
        DrmInitData drmInitDataCopyWithSchemeType;
        String str3;
        int i23;
        int i24;
        String str4;
        float fT;
        boolean z4;
        int i25;
        int i26;
        String str5;
        byte[] bArr;
        int i27;
        List listOf;
        ByteBuffer byteBufferOrder;
        r10 r10Var;
        int i28;
        int i29;
        int i30;
        int i31;
        byte[] bArr2;
        DrmInitData drmInitData2;
        float f;
        List list;
        int i32;
        nx3 nx3Var;
        int i33;
        int i34;
        int i35;
        byte[] bArrArray;
        int i36;
        int iD4;
        boolean z5;
        int iD5;
        int i37;
        int i38;
        byte[] bArr3;
        DrmInitData drmInitData3;
        float f2;
        List list2;
        q80 q80VarB;
        int i39;
        byte[] bArrCopyOfRange;
        boolean z6;
        ui4 ui4VarA;
        List list3;
        int i40;
        String str6;
        String str7;
        boolean z7;
        ka0 ka0VarA;
        Pair pairC;
        int iV3;
        int iV4;
        int[] iArr;
        int iD6;
        int iRound;
        int i41;
        int i42;
        ?? r10;
        Object obj;
        int i43;
        Object obj2;
        List listOf2;
        Object obj3;
        Object obj4;
        int iIntValue;
        int i44;
        int i45;
        ?? r2;
        List list4;
        ?? r43;
        int i46;
        nx3 nx3Var2;
        int iD7;
        boolean z8;
        int iD8;
        List list5;
        int i47;
        int i48;
        int i49;
        boolean z9;
        int iD9;
        boolean z10;
        ?? r3;
        r10 r10VarA;
        String str8;
        byte[] bArr4;
        Object obj5;
        int i50;
        ox3 ox3Var2;
        int iQ;
        int i51;
        String str9;
        int iQ2;
        int i52;
        Object obj6;
        List listOf3;
        long j4;
        pga pgaVar2;
        ArrayList arrayList3;
        n10 n10Var3 = n10Var;
        ArrayList arrayList4 = n10Var3.e;
        ArrayList arrayList5 = new ArrayList();
        int i53 = 0;
        while (i53 < arrayList4.size()) {
            n10 n10Var4 = (n10) arrayList4.get(i53);
            if (n10Var4.b != 1953653099) {
                arrayList = arrayList4;
                arrayList3 = arrayList5;
                i12 = i53;
            } else {
                o10 o10VarH2 = n10Var3.h(1836476516);
                o10VarH2.getClass();
                n10 n10VarG2 = n10Var4.g(1835297121);
                n10VarG2.getClass();
                o10 o10VarH3 = n10VarG2.h(1751411826);
                o10VarH3.getClass();
                hl7 hl7Var4 = o10VarH3.c;
                hl7Var4.A(16);
                int iD10 = hl7Var4.d();
                if (iD10 == 1936684398) {
                    i2 = 1;
                } else if (iD10 == 1986618469) {
                    i2 = 2;
                } else if (iD10 == 1952807028 || iD10 == 1935832172 || iD10 == 1937072756 || iD10 == 1668047728) {
                    i2 = 3;
                } else {
                    i2 = iD10 == 1835365473 ? 5 : -1;
                }
                int i54 = 3;
                ArrayList arrayList6 = null;
                if (i2 == -1) {
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    i12 = i53;
                } else {
                    o10 o10VarH4 = n10Var4.h(1953196132);
                    o10VarH4.getClass();
                    hl7 hl7Var5 = o10VarH4.c;
                    hl7Var5.A(8);
                    int iF3 = p10.f(hl7Var5.d());
                    hl7Var5.B(iF3 == 0 ? 8 : 16);
                    int iD11 = hl7Var5.d();
                    hl7Var5.B(4);
                    int i55 = hl7Var5.b;
                    int i56 = iF3 == 0 ? 4 : 8;
                    int i57 = 0;
                    while (true) {
                        jD = C.TIME_UNSET;
                        if (i57 >= i56) {
                            hl7Var5.B(i56);
                        } else {
                            if (hl7Var5.a[i55 + i57] != -1) {
                                jR = iF3 == 0 ? hl7Var5.r() : hl7Var5.u();
                                if (jR != 0) {
                                    break;
                                }
                                break;
                            }
                            i57++;
                        }
                        jR = -9223372036854775807L;
                        break;
                    }
                    hl7Var5.B(16);
                    int iD12 = hl7Var5.d();
                    int iD13 = hl7Var5.d();
                    hl7Var5.B(4);
                    int iD14 = hl7Var5.d();
                    int iD15 = hl7Var5.d();
                    if (iD12 == 0 && iD13 == 65536) {
                        i3 = -65536;
                        if (iD14 == -65536 && iD15 == 0) {
                            i4 = 90;
                        }
                        if (j == C.TIME_UNSET) {
                            j2 = jR;
                        } else {
                            j2 = j;
                        }
                        hl7Var = o10VarH2.c;
                        hl7Var.A(8);
                        if (p10.f(hl7Var.d()) == 0) {
                            i5 = 8;
                        } else {
                            i5 = 16;
                        }
                        hl7Var.B(i5);
                        jR2 = hl7Var.r();
                        if (j2 != C.TIME_UNSET) {
                            jD = iya.D(j2, 1000000L, jR2);
                        }
                        n10 n10VarG3 = n10VarG2.g(1835626086);
                        n10VarG3.getClass();
                        n10 n10VarG4 = n10VarG3.g(1937007212);
                        n10VarG4.getClass();
                        o10 o10VarH5 = n10VarG2.h(1835296868);
                        o10VarH5.getClass();
                        hl7 hl7Var6 = o10VarH5.c;
                        hl7Var6.A(8);
                        iF = p10.f(hl7Var6.d());
                        if (iF == 0) {
                            i6 = 8;
                        } else {
                            i6 = 16;
                        }
                        hl7Var6.B(i6);
                        long jR4 = hl7Var6.r();
                        if (iF == 0) {
                            i7 = 4;
                        } else {
                            i7 = 8;
                        }
                        hl7Var6.B(i7);
                        int iV5 = hl7Var6.v();
                        pairCreate = Pair.create(Long.valueOf(jR4), "" + ((char) (((iV5 >> 10) & 31) + 96)) + ((char) (((iV5 >> 5) & 31) + 96)) + ((char) ((iV5 & 31) + 96)));
                        o10 o10VarH6 = n10VarG4.h(1937011556);
                        o10VarH6.getClass();
                        hl7Var2 = o10VarH6.c;
                        str = (String) pairCreate.second;
                        hl7Var2.A(12);
                        iD = hl7Var2.d();
                        rgaVarArr = new rga[iD];
                        j3 = jD;
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        ox3Var = null;
                        while (i8 < iD) {
                            i15 = hl7Var2.b;
                            iD2 = hl7Var2.d();
                            ArrayList arrayList7 = arrayList4;
                            if (iD2 > 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            i16 = iD11;
                            str2 = "childAtomSize must be positive";
                            hw6.O("childAtomSize must be positive", z3);
                            iD3 = hl7Var2.d();
                            int i58 = i53;
                            if (iD3 != 1635148593 || iD3 == 1635148595 || iD3 == 1701733238 || iD3 == 1831958048 || iD3 == 1836070006 || iD3 == 1752589105 || iD3 == 1751479857 || iD3 == 1932670515 || iD3 == 1211250227 || iD3 == 1987063864 || iD3 == 1987063865 || iD3 == 1635135537 || iD3 == 1685479798 || iD3 == 1685479729 || iD3 == 1685481573 || iD3 == 1685481521) {
                                i17 = i4;
                                arrayList5 = arrayList5;
                                n10Var4 = n10Var4;
                                pairCreate = pairCreate;
                                i18 = i2;
                                iD = iD;
                                rgaVarArr = rgaVarArr;
                                i19 = i8;
                                hl7Var2.A(i15 + 16);
                                hl7Var2.B(16);
                                iV = hl7Var2.v();
                                iV2 = hl7Var2.v();
                                hl7Var2.B(50);
                                i20 = hl7Var2.b;
                                if (iD3 == 1701733238) {
                                    i21 = i15;
                                    i22 = iD2;
                                    pairC = c(hl7Var2, i21, i22);
                                    if (pairC != null) {
                                        iD3 = ((Integer) pairC.first).intValue();
                                        if (drmInitData == null) {
                                            drmInitDataCopyWithSchemeType = null;
                                        } else {
                                            drmInitDataCopyWithSchemeType = drmInitData.copyWithSchemeType(((rga) pairC.second).b);
                                        }
                                        rgaVarArr[i19] = (rga) pairC.second;
                                    } else {
                                        drmInitDataCopyWithSchemeType = drmInitData;
                                    }
                                    hl7Var2.A(i20);
                                } else {
                                    i21 = i15;
                                    i22 = iD2;
                                    drmInitDataCopyWithSchemeType = drmInitData;
                                }
                                if (iD3 == 1831958048) {
                                    str3 = MimeTypes.VIDEO_MPEG;
                                } else if (iD3 == 1211250227) {
                                    str3 = MimeTypes.VIDEO_H263;
                                } else {
                                    str3 = null;
                                }
                                i23 = i20;
                                i24 = i21;
                                str = str;
                                str4 = str3;
                                fT = 1.0f;
                                z4 = false;
                                i25 = i10;
                                i26 = -1;
                                str5 = null;
                                bArr = null;
                                i27 = -1;
                                listOf = null;
                                byteBufferOrder = null;
                                r10Var = null;
                                i28 = -1;
                                i29 = -1;
                                while (true) {
                                    if (i23 - i24 >= i22) {
                                        i27 = i27;
                                        break;
                                    }
                                    hl7Var2.A(i23);
                                    i36 = hl7Var2.b;
                                    int i59 = i23;
                                    iD4 = hl7Var2.d();
                                    i27 = i27;
                                    if (iD4 != 0 && hl7Var2.b - i24 == i22) {
                                        break;
                                    }
                                    if (iD4 > 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    hw6.O(str2, z5);
                                    iD5 = hl7Var2.d();
                                    String str10 = str2;
                                    if (iD5 == 1635148611) {
                                        if (str4 == null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        hw6.O(null, z7);
                                        hl7Var2.A(i36 + 8);
                                        ka0VarA = ka0.a(hl7Var2);
                                        list3 = ka0VarA.a;
                                        i40 = ka0VarA.b;
                                        if (!z4) {
                                            fT = ka0VarA.e;
                                        }
                                        str6 = ka0VarA.f;
                                        str7 = "video/avc";
                                    } else {
                                        if (iD5 == 1752589123) {
                                            if (str4 == null) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            hw6.O(null, z6);
                                            hl7Var2.A(i36 + 8);
                                            ui4VarA = ui4.a(hl7Var2);
                                            list3 = ui4VarA.a;
                                            i40 = ui4VarA.b;
                                            if (!z4) {
                                                fT = ui4VarA.c;
                                            }
                                            str6 = ui4VarA.d;
                                            str7 = "video/hevc";
                                        } else {
                                            if (iD5 != 1685480259 || iD5 == 1685485123) {
                                                iD3 = iD3;
                                                i37 = i26;
                                                i38 = i22;
                                                bArr3 = bArr;
                                                drmInitData3 = drmInitDataCopyWithSchemeType;
                                                f2 = fT;
                                                list2 = listOf;
                                                q80VarB = q80.b(hl7Var2);
                                                if (q80VarB != null) {
                                                    str5 = q80VarB.a;
                                                    str4 = "video/dolby-vision";
                                                }
                                            } else {
                                                if (iD5 == 1987076931) {
                                                    hw6.O(null, str4 == null);
                                                    str4 = iD3 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                                } else if (iD5 == 1635135811) {
                                                    hw6.O(null, str4 == null);
                                                    str4 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                                } else if (iD5 == 1668050025) {
                                                    if (byteBufferOrder == null) {
                                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferOrder;
                                                    byteBuffer.position(21);
                                                    byteBuffer.putShort(hl7Var2.n());
                                                    byteBuffer.putShort(hl7Var2.n());
                                                    byteBufferOrder = byteBuffer;
                                                } else {
                                                    if (iD5 == 1835295606) {
                                                        if (byteBufferOrder == null) {
                                                            byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                        }
                                                        ByteBuffer byteBuffer2 = byteBufferOrder;
                                                        short sN = hl7Var2.n();
                                                        short sN2 = hl7Var2.n();
                                                        iD3 = iD3;
                                                        short sN3 = hl7Var2.n();
                                                        i38 = i22;
                                                        short sN4 = hl7Var2.n();
                                                        drmInitData3 = drmInitDataCopyWithSchemeType;
                                                        short sN5 = hl7Var2.n();
                                                        list2 = listOf;
                                                        short sN6 = hl7Var2.n();
                                                        i37 = i26;
                                                        short sN7 = hl7Var2.n();
                                                        bArr3 = bArr;
                                                        short sN8 = hl7Var2.n();
                                                        long jR5 = hl7Var2.r();
                                                        long jR6 = hl7Var2.r();
                                                        f2 = fT;
                                                        byteBuffer2.position(1);
                                                        byteBuffer2.putShort(sN5);
                                                        byteBuffer2.putShort(sN6);
                                                        byteBuffer2.putShort(sN);
                                                        byteBuffer2.putShort(sN2);
                                                        byteBuffer2.putShort(sN3);
                                                        byteBuffer2.putShort(sN4);
                                                        byteBuffer2.putShort(sN7);
                                                        byteBuffer2.putShort(sN8);
                                                        byteBuffer2.putShort((short) (jR5 / 10000));
                                                        byteBuffer2.putShort((short) (jR6 / 10000));
                                                        byteBufferOrder = byteBuffer2;
                                                    } else {
                                                        iD3 = iD3;
                                                        i37 = i26;
                                                        i38 = i22;
                                                        bArr3 = bArr;
                                                        drmInitData3 = drmInitDataCopyWithSchemeType;
                                                        f2 = fT;
                                                        list2 = listOf;
                                                        if (iD5 == 1681012275) {
                                                            hw6.O(null, str4 == null);
                                                            str4 = MimeTypes.VIDEO_H263;
                                                        } else {
                                                            if (iD5 == 1702061171) {
                                                                hw6.O(null, str4 == null);
                                                                r10 r10VarA2 = a(i36, hl7Var2);
                                                                String str11 = r10VarA2.a;
                                                                byte[] bArr5 = r10VarA2.b;
                                                                listOf = bArr5 != null ? ImmutableList.of(bArr5) : list2;
                                                                r10Var = r10VarA2;
                                                                str4 = str11;
                                                            } else if (iD5 == 1885434736) {
                                                                hl7Var2.A(i36 + 8);
                                                                fT = hl7Var2.t() / hl7Var2.t();
                                                                i27 = i27;
                                                                listOf = list2;
                                                                i26 = i37;
                                                                z4 = true;
                                                            } else if (iD5 == 1937126244) {
                                                                int i60 = i36 + 8;
                                                                while (true) {
                                                                    if (i60 - i36 >= iD4) {
                                                                        bArrCopyOfRange = null;
                                                                        break;
                                                                    }
                                                                    hl7Var2.A(i60);
                                                                    int iD16 = hl7Var2.d();
                                                                    if (hl7Var2.d() == 1886547818) {
                                                                        bArrCopyOfRange = Arrays.copyOfRange(hl7Var2.a, i60, iD16 + i60);
                                                                        break;
                                                                    }
                                                                    i60 += iD16;
                                                                }
                                                                bArr3 = bArrCopyOfRange;
                                                                listOf = list2;
                                                            } else if (iD5 == 1936995172) {
                                                                int iQ3 = hl7Var2.q();
                                                                hl7Var2.B(3);
                                                                if (iQ3 == 0) {
                                                                    int iQ4 = hl7Var2.q();
                                                                    if (iQ4 == 0) {
                                                                        i37 = 0;
                                                                    } else if (iQ4 == 1) {
                                                                        i37 = 1;
                                                                    } else if (iQ4 == 2) {
                                                                        i37 = 2;
                                                                    } else if (iQ4 == 3) {
                                                                        i37 = 3;
                                                                    }
                                                                }
                                                                i27 = i27;
                                                                listOf = list2;
                                                                i26 = i37;
                                                                fT = f2;
                                                            } else if (iD5 == 1668246642) {
                                                                int iD17 = hl7Var2.d();
                                                                if (iD17 == 1852009592 || iD17 == 1852009571) {
                                                                    int iV6 = hl7Var2.v();
                                                                    int iV7 = hl7Var2.v();
                                                                    hl7Var2.B(2);
                                                                    boolean z11 = iD4 == 19 && (hl7Var2.q() & 128) != 0;
                                                                    int iA = qd1.a(iV6);
                                                                    int i61 = z11 ? 1 : 2;
                                                                    if (iV7 != 1) {
                                                                        if (iV7 != 16) {
                                                                            i39 = 7;
                                                                            if (iV7 != 18) {
                                                                                if (iV7 != 6 && iV7 != 7) {
                                                                                    i39 = -1;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i39 = 6;
                                                                        }
                                                                        i29 = i61;
                                                                        i28 = i39;
                                                                        listOf = list2;
                                                                        i26 = i37;
                                                                        fT = f2;
                                                                        i27 = iA;
                                                                    }
                                                                    i39 = 3;
                                                                    i29 = i61;
                                                                    i28 = i39;
                                                                    listOf = list2;
                                                                    i26 = i37;
                                                                    fT = f2;
                                                                    i27 = iA;
                                                                } else {
                                                                    "Unsupported color type: ".concat(p10.b(iD17));
                                                                    hw6.u0();
                                                                }
                                                            }
                                                            i26 = i37;
                                                            fT = f2;
                                                        }
                                                    }
                                                    listOf = list2;
                                                    i26 = i37;
                                                    fT = f2;
                                                }
                                                i38 = i22;
                                                bArr3 = bArr;
                                                drmInitData3 = drmInitDataCopyWithSchemeType;
                                            }
                                            i27 = i27;
                                            listOf = list2;
                                            i26 = i37;
                                            fT = f2;
                                        }
                                        i23 = i59 + iD4;
                                        str2 = str10;
                                        iD3 = iD3;
                                        i22 = i38;
                                        drmInitDataCopyWithSchemeType = drmInitData3;
                                        bArr = bArr3;
                                    }
                                    iD3 = iD3;
                                    listOf = list3;
                                    i38 = i22;
                                    bArr3 = bArr;
                                    i25 = i40;
                                    drmInitData3 = drmInitDataCopyWithSchemeType;
                                    str4 = str7;
                                    i27 = i27;
                                    str5 = str6;
                                    i23 = i59 + iD4;
                                    str2 = str10;
                                    iD3 = iD3;
                                    i22 = i38;
                                    drmInitDataCopyWithSchemeType = drmInitData3;
                                    bArr = bArr3;
                                }
                                i30 = i26;
                                i31 = i22;
                                bArr2 = bArr;
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                                f = fT;
                                list = listOf;
                                i32 = 3;
                                if (str4 == null) {
                                    i4 = i17;
                                } else {
                                    nx3Var = new nx3();
                                    nx3Var.a = Integer.toString(i16);
                                    nx3Var.k = str4;
                                    nx3Var.f3762h = str5;
                                    nx3Var.p = iV;
                                    nx3Var.q = iV2;
                                    nx3Var.t = f;
                                    i4 = i17;
                                    nx3Var.s = i4;
                                    nx3Var.u = bArr2;
                                    nx3Var.v = i30;
                                    nx3Var.m = list;
                                    nx3Var.n = drmInitData2;
                                    i33 = i27;
                                    if (i33 == -1) {
                                        i35 = i29;
                                        i34 = i28;
                                        if (i35 == -1 || i34 != -1 || byteBufferOrder != null) {
                                        }
                                        if (r10Var != null) {
                                            r10 r10Var2 = r10Var;
                                            nx3Var.f = a.e(r10Var2.c);
                                            nx3Var.g = a.e(r10Var2.d);
                                        }
                                        ox3Var = new ox3(nx3Var);
                                    } else {
                                        i34 = i28;
                                        i35 = i29;
                                    }
                                    if (byteBufferOrder != null) {
                                        bArrArray = byteBufferOrder.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    nx3Var.w = new qd1(i33, i35, i34, bArrArray);
                                    if (r10Var != null) {
                                        r10 r10Var3 = r10Var;
                                        nx3Var.f = a.e(r10Var3.c);
                                        nx3Var.g = a.e(r10Var3.d);
                                    }
                                    ox3Var = new ox3(nx3Var);
                                }
                                i10 = i25;
                            } else {
                                i18 = i2;
                                if (iD3 == 1836069985 || iD3 == 1701733217 || iD3 == 1633889587 || iD3 == 1700998451 || iD3 == 1633889588 || iD3 == 1835823201 || iD3 == 1685353315 || iD3 == 1685353317 || iD3 == 1685353320 || iD3 == 1685353324 || iD3 == 1685353336 || iD3 == 1935764850 || iD3 == 1935767394 || iD3 == 1819304813 || iD3 == 1936684916 || iD3 == 1953984371 || iD3 == 778924082 || iD3 == 778924083 || iD3 == 1835557169 || iD3 == 1835560241 || iD3 == 1634492771 || iD3 == 1634492791 || iD3 == 1970037111 || iD3 == 1332770163 || iD3 == 1716281667) {
                                    iD = iD;
                                    rgaVarArr = rgaVarArr;
                                    int[] iArr2 = lu0.d;
                                    int[] iArr3 = lu0.b;
                                    hl7Var2.A(i15 + 16);
                                    if (z2) {
                                        iV3 = hl7Var2.v();
                                        hl7Var2.B(6);
                                    } else {
                                        hl7Var2.B(8);
                                        iV3 = 0;
                                    }
                                    if (iV3 == 0 || iV3 == 1) {
                                        iV4 = hl7Var2.v();
                                        hl7Var2.B(6);
                                        byte[] bArr6 = hl7Var2.a;
                                        iArr = iArr2;
                                        int i62 = hl7Var2.b;
                                        int i63 = i62 + 1;
                                        hl7Var2.b = i63;
                                        int i64 = (bArr6[i62] & 255) << 8;
                                        hl7Var2.b = i62 + 2;
                                        int i65 = i64 | (bArr6[i63] & 255);
                                        hl7Var2.b = i62 + 4;
                                        hl7Var2.A(i62);
                                        iD6 = hl7Var2.d();
                                        if (iV3 == 1) {
                                            hl7Var2.B(16);
                                        }
                                        iRound = i65;
                                    } else {
                                        if (iV3 == 2) {
                                            hl7Var2.B(16);
                                            iRound = (int) Math.round(Double.longBitsToDouble(hl7Var2.k()));
                                            iV4 = hl7Var2.t();
                                            hl7Var2.B(20);
                                            iArr = iArr2;
                                            iD6 = 0;
                                        } else {
                                            i42 = i4;
                                            arrayList5 = arrayList5;
                                            n10Var4 = n10Var4;
                                            pairCreate = pairCreate;
                                            i19 = i8;
                                            i24 = i15;
                                            i41 = iD2;
                                        }
                                        str = str;
                                        i4 = i42;
                                        i31 = i41;
                                        i32 = 3;
                                    }
                                    int i66 = hl7Var2.b;
                                    int i67 = iRound;
                                    if (iD3 == 1701733217) {
                                        Pair pairC2 = c(hl7Var2, i15, iD2);
                                        if (pairC2 != null) {
                                            int iIntValue2 = ((Integer) pairC2.first).intValue();
                                            Object objCopyWithSchemeType = drmInitData == null ? arrayList6 : drmInitData.copyWithSchemeType(((rga) pairC2.second).b);
                                            rgaVarArr[i8] = (rga) pairC2.second;
                                            obj6 = objCopyWithSchemeType;
                                            iD3 = iIntValue2;
                                        } else {
                                            obj6 = drmInitData;
                                        }
                                        hl7Var2.A(i66);
                                        r10 = obj6;
                                    } else {
                                        r10 = drmInitData;
                                    }
                                    int i68 = iV4;
                                    String str12 = MimeTypes.AUDIO_AC3;
                                    i19 = i8;
                                    if (iD3 == 1633889587) {
                                        obj2 = MimeTypes.AUDIO_AC3;
                                    } else if (iD3 == 1700998451) {
                                        obj2 = MimeTypes.AUDIO_E_AC3;
                                    } else if (iD3 == 1633889588) {
                                        obj2 = "audio/ac4";
                                    } else if (iD3 == 1685353315) {
                                        obj2 = MimeTypes.AUDIO_DTS;
                                    } else if (iD3 == 1685353320 || iD3 == 1685353324) {
                                        obj2 = MimeTypes.AUDIO_DTS_HD;
                                    } else if (iD3 == 1685353317) {
                                        obj2 = MimeTypes.AUDIO_DTS_EXPRESS;
                                    } else if (iD3 == 1685353336) {
                                        obj2 = "audio/vnd.dts.uhd;profile=p2";
                                    } else if (iD3 == 1935764850) {
                                        obj2 = MimeTypes.AUDIO_AMR_NB;
                                    } else if (iD3 == 1935767394) {
                                        obj2 = MimeTypes.AUDIO_AMR_WB;
                                    } else {
                                        if (iD3 == 1819304813 || iD3 == 1936684916) {
                                            obj = MimeTypes.AUDIO_RAW;
                                            i43 = 2;
                                        } else if (iD3 == 1953984371) {
                                            i43 = 268435456;
                                            obj = MimeTypes.AUDIO_RAW;
                                        } else if (iD3 == 778924082 || iD3 == 778924083) {
                                            obj2 = MimeTypes.AUDIO_MPEG;
                                        } else if (iD3 == 1835557169) {
                                            obj2 = "audio/mha1";
                                        } else if (iD3 == 1835560241) {
                                            obj2 = "audio/mhm1";
                                        } else if (iD3 == 1634492771) {
                                            obj2 = MimeTypes.AUDIO_ALAC;
                                        } else if (iD3 == 1634492791) {
                                            obj2 = MimeTypes.AUDIO_ALAW;
                                        } else if (iD3 == 1970037111) {
                                            obj2 = MimeTypes.AUDIO_MLAW;
                                        } else if (iD3 == 1332770163) {
                                            obj2 = MimeTypes.AUDIO_OPUS;
                                        } else if (iD3 == 1716281667) {
                                            obj2 = MimeTypes.AUDIO_FLAC;
                                        } else {
                                            obj2 = iD3 == 1835823201 ? MimeTypes.AUDIO_TRUEHD : arrayList6;
                                        }
                                        i42 = i4;
                                        arrayList5 = arrayList5;
                                        n10Var4 = n10Var4;
                                        pairCreate = pairCreate;
                                        i24 = i15;
                                        listOf2 = arrayList6;
                                        obj3 = listOf2;
                                        obj4 = obj3;
                                        iIntValue = i68;
                                        i44 = i67;
                                        i45 = i66;
                                        r2 = obj;
                                        while (i45 - i24 < iD2) {
                                            hl7Var2.A(i45);
                                            iD7 = hl7Var2.d();
                                            int i69 = iD2;
                                            if (iD7 > 0) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            hw6.O("childAtomSize must be positive", z8);
                                            iD8 = hl7Var2.d();
                                            list5 = listOf2;
                                            if (iD8 == 1835557187) {
                                                int i70 = iD7 - 13;
                                                byte[] bArr7 = new byte[i70];
                                                i47 = i43;
                                                hl7Var2.A(i45 + 13);
                                                hl7Var2.c(bArr7, 0, i70);
                                                listOf2 = ImmutableList.of(bArr7);
                                                str12 = str12;
                                            } else {
                                                i47 = i43;
                                                if (iD8 != 1702061171) {
                                                    if (z2 || iD8 != 2002876005) {
                                                        if (iD8 == 1684103987) {
                                                            hl7Var2.A(i45 + 8);
                                                            String string = Integer.toString(i16);
                                                            int i71 = iArr3[(hl7Var2.q() & 192) >> 6];
                                                            iQ2 = hl7Var2.q();
                                                            i52 = iArr[(iQ2 & 56) >> 3];
                                                            if ((iQ2 & 4) != 0) {
                                                                i52++;
                                                            }
                                                            obj5 = obj3;
                                                            nx3 nx3Var3 = new nx3();
                                                            nx3Var3.a = string;
                                                            nx3Var3.k = str12;
                                                            nx3Var3.x = i52;
                                                            nx3Var3.y = i71;
                                                            nx3Var3.n = r10;
                                                            nx3Var3.c = str;
                                                            ox3Var = new ox3(nx3Var3);
                                                            str12 = str12;
                                                        } else {
                                                            obj5 = obj3;
                                                            if (iD8 == 1684366131) {
                                                                hl7Var2.A(i45 + 8);
                                                                String string2 = Integer.toString(i16);
                                                                hl7Var2.B(2);
                                                                int i72 = iArr3[(hl7Var2.q() & 192) >> 6];
                                                                iQ = hl7Var2.q();
                                                                i51 = iArr[(iQ & 14) >> 1];
                                                                if ((iQ & 1) != 0) {
                                                                    i51++;
                                                                }
                                                                if (((hl7Var2.q() & 30) >> 1) > 0 && (hl7Var2.q() & 2) != 0) {
                                                                    i51 += 2;
                                                                }
                                                                if (hl7Var2.a() > 0 || (hl7Var2.q() & 1) == 0) {
                                                                    str9 = MimeTypes.AUDIO_E_AC3;
                                                                } else {
                                                                    str9 = MimeTypes.AUDIO_E_AC3_JOC;
                                                                }
                                                                str12 = str12;
                                                                nx3 nx3Var4 = new nx3();
                                                                nx3Var4.a = string2;
                                                                nx3Var4.k = str9;
                                                                nx3Var4.x = i51;
                                                                nx3Var4.y = i72;
                                                                nx3Var4.n = r10;
                                                                nx3Var4.c = str;
                                                                ox3Var2 = new ox3(nx3Var4);
                                                            } else {
                                                                str12 = str12;
                                                                if (iD8 == 1684103988) {
                                                                    hl7Var2.A(i45 + 8);
                                                                    String string3 = Integer.toString(i16);
                                                                    hl7Var2.B(1);
                                                                    if (((hl7Var2.q() & 32) >> 5) == 1) {
                                                                        i50 = 48000;
                                                                    } else {
                                                                        i50 = 44100;
                                                                    }
                                                                    nx3 nx3Var5 = new nx3();
                                                                    nx3Var5.a = string3;
                                                                    nx3Var5.k = "audio/ac4";
                                                                    nx3Var5.x = 2;
                                                                    nx3Var5.y = i50;
                                                                    nx3Var5.n = r10;
                                                                    nx3Var5.c = str;
                                                                    ox3Var2 = new ox3(nx3Var5);
                                                                } else if (iD8 == 1684892784) {
                                                                    if (iD6 > 0) {
                                                                        throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + iD6, arrayList6);
                                                                    }
                                                                    i44 = iD6;
                                                                    listOf2 = list5;
                                                                    obj3 = obj5;
                                                                    iIntValue = 2;
                                                                } else if (iD8 == 1684305011) {
                                                                    nx3 nx3Var6 = new nx3();
                                                                    nx3Var6.a = Integer.toString(i16);
                                                                    nx3Var6.k = r2;
                                                                    nx3Var6.x = iIntValue;
                                                                    nx3Var6.y = i44;
                                                                    nx3Var6.n = r10;
                                                                    nx3Var6.c = str;
                                                                    ox3Var = new ox3(nx3Var6);
                                                                } else if (iD8 == 1682927731) {
                                                                    int i73 = iD7 - 8;
                                                                    byte[] bArr8 = a;
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr8, bArr8.length + i73);
                                                                    hl7Var2.A(i45 + 8);
                                                                    hl7Var2.c(bArrCopyOf, bArr8.length, i73);
                                                                    listOf2 = iw6.l(bArrCopyOf);
                                                                    obj3 = obj5;
                                                                } else if (iD8 == 1684425825) {
                                                                    byte[] bArr9 = new byte[iD7 - 8];
                                                                    bArr9[0] = 102;
                                                                    bArr9[1] = 76;
                                                                    bArr9[2] = 97;
                                                                    bArr9[i54] = 67;
                                                                    hl7Var2.A(i45 + 12);
                                                                    hl7Var2.c(bArr9, 4, iD7 - 12);
                                                                    listOf2 = ImmutableList.of(bArr9);
                                                                    obj3 = obj5;
                                                                } else if (iD8 == 1634492771) {
                                                                    int i74 = iD7 - 12;
                                                                    byte[] bArr10 = new byte[i74];
                                                                    hl7Var2.A(i45 + 12);
                                                                    hl7Var2.c(bArr10, 0, i74);
                                                                    hl7 hl7Var7 = new hl7(bArr10);
                                                                    hl7Var7.A(9);
                                                                    int iQ5 = hl7Var7.q();
                                                                    hl7Var7.A(20);
                                                                    Pair pairCreate3 = Pair.create(Integer.valueOf(hl7Var7.t()), Integer.valueOf(iQ5));
                                                                    int iIntValue3 = ((Integer) pairCreate3.first).intValue();
                                                                    iIntValue = ((Integer) pairCreate3.second).intValue();
                                                                    listOf2 = ImmutableList.of(bArr10);
                                                                    i44 = iIntValue3;
                                                                } else {
                                                                    listOf2 = list5;
                                                                }
                                                                obj3 = obj5;
                                                            }
                                                            ox3Var = ox3Var2;
                                                        }
                                                        listOf2 = list5;
                                                        obj3 = obj5;
                                                    } else {
                                                        i48 = 1702061171;
                                                    }
                                                    i45 += iD7;
                                                    i43 = i47;
                                                    iD2 = i69;
                                                    str12 = str12;
                                                    i54 = 3;
                                                    arrayList6 = null;
                                                    r2 = r2;
                                                } else {
                                                    i48 = 1702061171;
                                                }
                                                if (iD8 == i48) {
                                                    i49 = hl7Var2.b;
                                                    if (i49 >= i45) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    hw6.O(null, z9);
                                                    while (true) {
                                                        if (i49 - i45 < iD7) {
                                                            i49 = -1;
                                                            break;
                                                        }
                                                        hl7Var2.A(i49);
                                                        iD9 = hl7Var2.d();
                                                        if (iD9 > 0) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        hw6.O("childAtomSize must be positive", z10);
                                                        if (hl7Var2.d() == 1702061171) {
                                                            break;
                                                        }
                                                        i49 += iD9;
                                                    }
                                                } else {
                                                    i49 = i45;
                                                }
                                                if (i49 != -1) {
                                                    r10VarA = a(i49, hl7Var2);
                                                    str8 = r10VarA.a;
                                                    bArr4 = r10VarA.b;
                                                    if (bArr4 != null) {
                                                        if (MimeTypes.AUDIO_AAC.equals(str8)) {
                                                            x xVarO = tv.O(new b31(bArr4, bArr4.length, i54, (byte) 0), false);
                                                            int i75 = xVarO.a;
                                                            iIntValue = xVarO.b;
                                                            obj3 = xVarO.c;
                                                            i44 = i75;
                                                        }
                                                        obj4 = r10VarA;
                                                        listOf2 = ImmutableList.of(bArr4);
                                                        r2 = str8;
                                                    } else {
                                                        obj4 = r10VarA;
                                                        r3 = str8;
                                                    }
                                                    obj3 = obj3;
                                                    i45 += iD7;
                                                    i43 = i47;
                                                    iD2 = i69;
                                                    str12 = str12;
                                                    i54 = 3;
                                                    arrayList6 = null;
                                                    r2 = r2;
                                                } else {
                                                    r3 = r2;
                                                }
                                                listOf2 = list5;
                                                r2 = r3;
                                                obj3 = obj3;
                                                i45 += iD7;
                                                i43 = i47;
                                                iD2 = i69;
                                                str12 = str12;
                                                i54 = 3;
                                                arrayList6 = null;
                                                r2 = r2;
                                            }
                                            i45 += iD7;
                                            i43 = i47;
                                            iD2 = i69;
                                            str12 = str12;
                                            i54 = 3;
                                            arrayList6 = null;
                                            r2 = r2;
                                        }
                                        list4 = listOf2;
                                        r43 = obj3;
                                        i46 = i43;
                                        i41 = iD2;
                                        if (ox3Var == null && r2 != 0) {
                                            nx3Var2 = new nx3();
                                            nx3Var2.a = Integer.toString(i16);
                                            nx3Var2.k = r2;
                                            nx3Var2.f3762h = r43;
                                            nx3Var2.x = iIntValue;
                                            nx3Var2.y = i44;
                                            nx3Var2.z = i46;
                                            nx3Var2.m = list4;
                                            nx3Var2.n = r10;
                                            nx3Var2.c = str;
                                            if (obj4 != null) {
                                                ?? r1 = obj4;
                                                nx3Var2.f = a.e(r1.c);
                                                nx3Var2.g = a.e(r1.d);
                                            }
                                            ox3Var = new ox3(nx3Var2);
                                        }
                                        str = str;
                                        i4 = i42;
                                        i31 = i41;
                                        i32 = 3;
                                    }
                                    i43 = -1;
                                    obj = obj2;
                                    i42 = i4;
                                    arrayList5 = arrayList5;
                                    n10Var4 = n10Var4;
                                    pairCreate = pairCreate;
                                    i24 = i15;
                                    listOf2 = arrayList6;
                                    obj3 = listOf2;
                                    obj4 = obj3;
                                    iIntValue = i68;
                                    i44 = i67;
                                    i45 = i66;
                                    r2 = obj;
                                    while (i45 - i24 < iD2) {
                                        hl7Var2.A(i45);
                                        iD7 = hl7Var2.d();
                                        int i610 = iD2;
                                        if (iD7 > 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        hw6.O("childAtomSize must be positive", z8);
                                        iD8 = hl7Var2.d();
                                        list5 = listOf2;
                                        if (iD8 == 1835557187) {
                                            int i76 = iD7 - 13;
                                            byte[] bArr11 = new byte[i76];
                                            i47 = i43;
                                            hl7Var2.A(i45 + 13);
                                            hl7Var2.c(bArr11, 0, i76);
                                            listOf2 = ImmutableList.of(bArr11);
                                            str12 = str12;
                                        } else {
                                            i47 = i43;
                                            if (iD8 != 1702061171) {
                                                if (z2) {
                                                }
                                                if (iD8 == 1684103987) {
                                                    hl7Var2.A(i45 + 8);
                                                    String string4 = Integer.toString(i16);
                                                    int i77 = iArr3[(hl7Var2.q() & 192) >> 6];
                                                    iQ2 = hl7Var2.q();
                                                    i52 = iArr[(iQ2 & 56) >> 3];
                                                    if ((iQ2 & 4) != 0) {
                                                        i52++;
                                                    }
                                                    obj5 = obj3;
                                                    nx3 nx3Var7 = new nx3();
                                                    nx3Var7.a = string4;
                                                    nx3Var7.k = str12;
                                                    nx3Var7.x = i52;
                                                    nx3Var7.y = i77;
                                                    nx3Var7.n = r10;
                                                    nx3Var7.c = str;
                                                    ox3Var = new ox3(nx3Var7);
                                                    str12 = str12;
                                                } else {
                                                    obj5 = obj3;
                                                    if (iD8 == 1684366131) {
                                                        hl7Var2.A(i45 + 8);
                                                        String string5 = Integer.toString(i16);
                                                        hl7Var2.B(2);
                                                        int i78 = iArr3[(hl7Var2.q() & 192) >> 6];
                                                        iQ = hl7Var2.q();
                                                        i51 = iArr[(iQ & 14) >> 1];
                                                        if ((iQ & 1) != 0) {
                                                            i51++;
                                                        }
                                                        if (((hl7Var2.q() & 30) >> 1) > 0) {
                                                            i51 += 2;
                                                        }
                                                        if (hl7Var2.a() > 0) {
                                                            str9 = MimeTypes.AUDIO_E_AC3;
                                                        } else {
                                                            str9 = MimeTypes.AUDIO_E_AC3;
                                                        }
                                                        str12 = str12;
                                                        nx3 nx3Var8 = new nx3();
                                                        nx3Var8.a = string5;
                                                        nx3Var8.k = str9;
                                                        nx3Var8.x = i51;
                                                        nx3Var8.y = i78;
                                                        nx3Var8.n = r10;
                                                        nx3Var8.c = str;
                                                        ox3Var2 = new ox3(nx3Var8);
                                                    } else {
                                                        str12 = str12;
                                                        if (iD8 == 1684103988) {
                                                            hl7Var2.A(i45 + 8);
                                                            String string6 = Integer.toString(i16);
                                                            hl7Var2.B(1);
                                                            if (((hl7Var2.q() & 32) >> 5) == 1) {
                                                                i50 = 48000;
                                                            } else {
                                                                i50 = 44100;
                                                            }
                                                            nx3 nx3Var9 = new nx3();
                                                            nx3Var9.a = string6;
                                                            nx3Var9.k = "audio/ac4";
                                                            nx3Var9.x = 2;
                                                            nx3Var9.y = i50;
                                                            nx3Var9.n = r10;
                                                            nx3Var9.c = str;
                                                            ox3Var2 = new ox3(nx3Var9);
                                                        } else {
                                                            if (iD8 == 1684892784) {
                                                                if (iD6 > 0) {
                                                                    throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + iD6, arrayList6);
                                                                }
                                                                i44 = iD6;
                                                                listOf2 = list5;
                                                                obj3 = obj5;
                                                                iIntValue = 2;
                                                            } else if (iD8 == 1684305011) {
                                                                nx3 nx3Var10 = new nx3();
                                                                nx3Var10.a = Integer.toString(i16);
                                                                nx3Var10.k = r2;
                                                                nx3Var10.x = iIntValue;
                                                                nx3Var10.y = i44;
                                                                nx3Var10.n = r10;
                                                                nx3Var10.c = str;
                                                                ox3Var = new ox3(nx3Var10);
                                                            } else if (iD8 == 1682927731) {
                                                                int i79 = iD7 - 8;
                                                                byte[] bArr12 = a;
                                                                byte[] bArrCopyOf2 = Arrays.copyOf(bArr12, bArr12.length + i79);
                                                                hl7Var2.A(i45 + 8);
                                                                hl7Var2.c(bArrCopyOf2, bArr12.length, i79);
                                                                listOf2 = iw6.l(bArrCopyOf2);
                                                                obj3 = obj5;
                                                            } else if (iD8 == 1684425825) {
                                                                byte[] bArr13 = new byte[iD7 - 8];
                                                                bArr13[0] = 102;
                                                                bArr13[1] = 76;
                                                                bArr13[2] = 97;
                                                                bArr13[i54] = 67;
                                                                hl7Var2.A(i45 + 12);
                                                                hl7Var2.c(bArr13, 4, iD7 - 12);
                                                                listOf2 = ImmutableList.of(bArr13);
                                                                obj3 = obj5;
                                                            } else if (iD8 == 1634492771) {
                                                                int i710 = iD7 - 12;
                                                                byte[] bArr14 = new byte[i710];
                                                                hl7Var2.A(i45 + 12);
                                                                hl7Var2.c(bArr14, 0, i710);
                                                                hl7 hl7Var8 = new hl7(bArr14);
                                                                hl7Var8.A(9);
                                                                int iQ6 = hl7Var8.q();
                                                                hl7Var8.A(20);
                                                                Pair pairCreate4 = Pair.create(Integer.valueOf(hl7Var8.t()), Integer.valueOf(iQ6));
                                                                int iIntValue4 = ((Integer) pairCreate4.first).intValue();
                                                                iIntValue = ((Integer) pairCreate4.second).intValue();
                                                                listOf2 = ImmutableList.of(bArr14);
                                                                i44 = iIntValue4;
                                                            } else {
                                                                listOf2 = list5;
                                                            }
                                                            i45 += iD7;
                                                            i43 = i47;
                                                            iD2 = i610;
                                                            str12 = str12;
                                                            i54 = 3;
                                                            arrayList6 = null;
                                                            r2 = r2;
                                                        }
                                                        obj3 = obj5;
                                                        i45 += iD7;
                                                        i43 = i47;
                                                        iD2 = i610;
                                                        str12 = str12;
                                                        i54 = 3;
                                                        arrayList6 = null;
                                                        r2 = r2;
                                                    }
                                                    ox3Var = ox3Var2;
                                                }
                                                listOf2 = list5;
                                                obj3 = obj5;
                                                i45 += iD7;
                                                i43 = i47;
                                                iD2 = i610;
                                                str12 = str12;
                                                i54 = 3;
                                                arrayList6 = null;
                                                r2 = r2;
                                            } else {
                                                i48 = 1702061171;
                                            }
                                            if (iD8 == i48) {
                                                i49 = hl7Var2.b;
                                                if (i49 >= i45) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                hw6.O(null, z9);
                                                while (true) {
                                                    if (i49 - i45 < iD7) {
                                                        i49 = -1;
                                                        break;
                                                    }
                                                    hl7Var2.A(i49);
                                                    iD9 = hl7Var2.d();
                                                    if (iD9 > 0) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    hw6.O("childAtomSize must be positive", z10);
                                                    if (hl7Var2.d() == 1702061171) {
                                                        break;
                                                        break;
                                                    }
                                                    i49 += iD9;
                                                }
                                            } else {
                                                i49 = i45;
                                            }
                                            if (i49 != -1) {
                                                r10VarA = a(i49, hl7Var2);
                                                str8 = r10VarA.a;
                                                bArr4 = r10VarA.b;
                                                if (bArr4 != null) {
                                                    if (MimeTypes.AUDIO_AAC.equals(str8)) {
                                                        x xVarO2 = tv.O(new b31(bArr4, bArr4.length, i54, (byte) 0), false);
                                                        int i711 = xVarO2.a;
                                                        iIntValue = xVarO2.b;
                                                        obj3 = xVarO2.c;
                                                        i44 = i711;
                                                    }
                                                    obj4 = r10VarA;
                                                    listOf2 = ImmutableList.of(bArr4);
                                                    r2 = str8;
                                                } else {
                                                    obj4 = r10VarA;
                                                    r3 = str8;
                                                }
                                                obj3 = obj3;
                                                i45 += iD7;
                                                i43 = i47;
                                                iD2 = i610;
                                                str12 = str12;
                                                i54 = 3;
                                                arrayList6 = null;
                                                r2 = r2;
                                            } else {
                                                r3 = r2;
                                            }
                                            listOf2 = list5;
                                            r2 = r3;
                                            obj3 = obj3;
                                            i45 += iD7;
                                            i43 = i47;
                                            iD2 = i610;
                                            str12 = str12;
                                            i54 = 3;
                                            arrayList6 = null;
                                            r2 = r2;
                                        }
                                        i45 += iD7;
                                        i43 = i47;
                                        iD2 = i610;
                                        str12 = str12;
                                        i54 = 3;
                                        arrayList6 = null;
                                        r2 = r2;
                                    }
                                    list4 = listOf2;
                                    r43 = obj3;
                                    i46 = i43;
                                    i41 = iD2;
                                    if (ox3Var == null) {
                                        nx3Var2 = new nx3();
                                        nx3Var2.a = Integer.toString(i16);
                                        nx3Var2.k = r2;
                                        nx3Var2.f3762h = r43;
                                        nx3Var2.x = iIntValue;
                                        nx3Var2.y = i44;
                                        nx3Var2.z = i46;
                                        nx3Var2.m = list4;
                                        nx3Var2.n = r10;
                                        nx3Var2.c = str;
                                        if (obj4 != null) {
                                            ?? r4 = obj4;
                                            nx3Var2.f = a.e(r4.c);
                                            nx3Var2.g = a.e(r4.d);
                                        }
                                        ox3Var = new ox3(nx3Var2);
                                    }
                                    str = str;
                                    i4 = i42;
                                    i31 = i41;
                                    i32 = 3;
                                } else {
                                    if (iD3 == 1414810956 || iD3 == 1954034535 || iD3 == 2004251764 || iD3 == 1937010800 || iD3 == 1664495672) {
                                        hl7Var2.A(i15 + 16);
                                        String str13 = MimeTypes.APPLICATION_TTML;
                                        if (iD3 == 1414810956) {
                                            listOf3 = arrayList6;
                                            j4 = Long.MAX_VALUE;
                                        } else if (iD3 == 1954034535) {
                                            int i80 = iD2 - 16;
                                            byte[] bArr15 = new byte[i80];
                                            hl7Var2.c(bArr15, 0, i80);
                                            listOf3 = ImmutableList.of(bArr15);
                                            str13 = MimeTypes.APPLICATION_TX3G;
                                            j4 = Long.MAX_VALUE;
                                        } else if (iD3 == 2004251764) {
                                            str13 = MimeTypes.APPLICATION_MP4VTT;
                                            listOf3 = arrayList6;
                                            j4 = Long.MAX_VALUE;
                                        } else if (iD3 == 1937010800) {
                                            iD = iD;
                                            listOf3 = arrayList6;
                                            j4 = 0;
                                        } else {
                                            if (iD3 != 1664495672) {
                                                g0.e();
                                                return arrayList6;
                                            }
                                            str13 = MimeTypes.APPLICATION_MP4CEA608;
                                            iD = iD;
                                            listOf3 = arrayList6;
                                            j4 = Long.MAX_VALUE;
                                            i9 = 1;
                                        }
                                        nx3 nx3Var11 = new nx3();
                                        nx3Var11.a = Integer.toString(i16);
                                        nx3Var11.k = str13;
                                        nx3Var11.c = str;
                                        nx3Var11.o = j4;
                                        nx3Var11.m = listOf3;
                                        ox3Var = new ox3(nx3Var11);
                                        arrayList5 = arrayList5;
                                    } else {
                                        if (iD3 == 1835365492) {
                                            hl7Var2.A(i15 + 16);
                                            if (iD3 == 1835365492) {
                                                hl7Var2.l();
                                                String strL = hl7Var2.l();
                                                if (strL != null) {
                                                    nx3 nx3Var12 = new nx3();
                                                    nx3Var12.a = Integer.toString(i16);
                                                    nx3Var12.k = strL;
                                                    ox3Var = new ox3(nx3Var12);
                                                }
                                            }
                                        } else {
                                            if (iD3 == 1667329389) {
                                                nx3 nx3Var13 = new nx3();
                                                nx3Var13.a = Integer.toString(i16);
                                                nx3Var13.k = MimeTypes.APPLICATION_CAMERA_MOTION;
                                                ox3Var = new ox3(nx3Var13);
                                            }
                                            iD = iD;
                                        }
                                        iD = iD;
                                    }
                                    i19 = i8;
                                    i24 = i15;
                                    i31 = iD2;
                                    i32 = i54;
                                }
                            }
                            hl7Var2.A(i24 + i31);
                            i8 = i19 + 1;
                            drmInitData = drmInitData;
                            i54 = i32;
                            arrayList4 = arrayList7;
                            iD11 = i16;
                            i53 = i58;
                            iD = iD;
                            str = str;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            n10Var4 = n10Var4;
                            i2 = i18;
                            rgaVarArr = rgaVarArr;
                            arrayList6 = null;
                        }
                        arrayList = arrayList4;
                        arrayList2 = arrayList5;
                        i11 = iD11;
                        i12 = i53;
                        n10Var2 = n10Var4;
                        pair = pairCreate;
                        i13 = i2;
                        rgaVarArr2 = rgaVarArr;
                        if (z) {
                            n10Var4 = n10Var2;
                        } else {
                            n10Var4 = n10Var2;
                            n10VarG = n10Var4.g(1701082227);
                            if (n10VarG != null) {
                                o10VarH = n10VarG.h(1701606260);
                                if (o10VarH == null) {
                                    pairCreate2 = null;
                                    arrayList6 = null;
                                } else {
                                    hl7Var3 = o10VarH.c;
                                    hl7Var3.A(8);
                                    iF2 = p10.f(hl7Var3.d());
                                    iT = hl7Var3.t();
                                    jArr = new long[iT];
                                    jArr2 = new long[iT];
                                    for (i14 = 0; i14 < iT; i14++) {
                                        if (iF2 == 1) {
                                            jR3 = hl7Var3.u();
                                        } else {
                                            jR3 = hl7Var3.r();
                                        }
                                        jArr[i14] = jR3;
                                        if (iF2 == 1) {
                                            jD2 = hl7Var3.k();
                                        } else {
                                            jD2 = hl7Var3.d();
                                        }
                                        jArr2[i14] = jD2;
                                        if (hl7Var3.n() == 1) {
                                            zg0.p("Unsupported media rate.");
                                            return null;
                                        }
                                        hl7Var3.B(2);
                                    }
                                    arrayList6 = null;
                                    pairCreate2 = Pair.create(jArr, jArr2);
                                }
                                if (pairCreate2 != null) {
                                    r30 = (long[]) pairCreate2.first;
                                    r31 = (long[]) pairCreate2.second;
                                }
                                if (ox3Var == null) {
                                    q44Var = q44Var;
                                    pgaVar = new pga(i11, i13, ((Long) pair.first).longValue(), jR2, j3, ox3Var, i9, rgaVarArr2, i10, r30, r31);
                                }
                                pgaVar2 = (pga) q44Var.apply(pgaVar);
                                if (pgaVar2 == null) {
                                    arrayList3 = arrayList2;
                                } else {
                                    n10 n10VarG5 = n10Var4.g(1835297121);
                                    n10VarG5.getClass();
                                    n10 n10VarG6 = n10VarG5.g(1835626086);
                                    n10VarG6.getClass();
                                    n10 n10VarG7 = n10VarG6.g(1937007212);
                                    n10VarG7.getClass();
                                    fha fhaVarD = d(pgaVar2, n10VarG7, m64Var);
                                    arrayList3 = arrayList2;
                                    arrayList3.add(fhaVarD);
                                }
                            }
                            ArrayList arrayList8 = arrayList6;
                            r31 = arrayList8;
                            r30 = arrayList8;
                            if (ox3Var == null) {
                                q44Var = q44Var;
                                pgaVar = new pga(i11, i13, ((Long) pair.first).longValue(), jR2, j3, ox3Var, i9, rgaVarArr2, i10, r30, r31);
                            }
                            pgaVar2 = (pga) q44Var.apply(pgaVar);
                            if (pgaVar2 == null) {
                                arrayList3 = arrayList2;
                            } else {
                                n10 n10VarG8 = n10Var4.g(1835297121);
                                n10VarG8.getClass();
                                n10 n10VarG9 = n10VarG8.g(1835626086);
                                n10VarG9.getClass();
                                n10 n10VarG10 = n10VarG9.g(1937007212);
                                n10VarG10.getClass();
                                fha fhaVarD2 = d(pgaVar2, n10VarG10, m64Var);
                                arrayList3 = arrayList2;
                                arrayList3.add(fhaVarD2);
                            }
                        }
                        arrayList6 = null;
                        ArrayList arrayList9 = arrayList6;
                        r31 = arrayList9;
                        r30 = arrayList9;
                        if (ox3Var == null) {
                            q44Var = q44Var;
                            pgaVar = new pga(i11, i13, ((Long) pair.first).longValue(), jR2, j3, ox3Var, i9, rgaVarArr2, i10, r30, r31);
                        }
                        pgaVar2 = (pga) q44Var.apply(pgaVar);
                        if (pgaVar2 == null) {
                            arrayList3 = arrayList2;
                        } else {
                            n10 n10VarG11 = n10Var4.g(1835297121);
                            n10VarG11.getClass();
                            n10 n10VarG12 = n10VarG11.g(1835626086);
                            n10VarG12.getClass();
                            n10 n10VarG13 = n10VarG12.g(1937007212);
                            n10VarG13.getClass();
                            fha fhaVarD3 = d(pgaVar2, n10VarG13, m64Var);
                            arrayList3 = arrayList2;
                            arrayList3.add(fhaVarD3);
                        }
                    } else {
                        i3 = -65536;
                    }
                    if (iD12 == 0 && iD13 == i3) {
                        if (iD14 == 65536 && iD15 == 0) {
                            i4 = 270;
                        } else {
                            i3 = -65536;
                            if (iD12 != i3) {
                                i4 = 0;
                            } else {
                                i4 = 0;
                            }
                        }
                    } else if (iD12 != i3 && iD13 == 0 && iD14 == 0 && iD15 == i3) {
                        i4 = 180;
                    } else {
                        i4 = 0;
                    }
                    if (j == C.TIME_UNSET) {
                        j2 = jR;
                    } else {
                        j2 = j;
                    }
                    hl7Var = o10VarH2.c;
                    hl7Var.A(8);
                    if (p10.f(hl7Var.d()) == 0) {
                        i5 = 8;
                    } else {
                        i5 = 16;
                    }
                    hl7Var.B(i5);
                    jR2 = hl7Var.r();
                    if (j2 != C.TIME_UNSET) {
                        jD = iya.D(j2, 1000000L, jR2);
                    }
                    n10 n10VarG14 = n10VarG2.g(1835626086);
                    n10VarG14.getClass();
                    n10 n10VarG15 = n10VarG14.g(1937007212);
                    n10VarG15.getClass();
                    o10 o10VarH7 = n10VarG2.h(1835296868);
                    o10VarH7.getClass();
                    hl7 hl7Var9 = o10VarH7.c;
                    hl7Var9.A(8);
                    iF = p10.f(hl7Var9.d());
                    if (iF == 0) {
                        i6 = 8;
                    } else {
                        i6 = 16;
                    }
                    hl7Var9.B(i6);
                    long jR7 = hl7Var9.r();
                    if (iF == 0) {
                        i7 = 4;
                    } else {
                        i7 = 8;
                    }
                    hl7Var9.B(i7);
                    int iV8 = hl7Var9.v();
                    pairCreate = Pair.create(Long.valueOf(jR7), "" + ((char) (((iV8 >> 10) & 31) + 96)) + ((char) (((iV8 >> 5) & 31) + 96)) + ((char) ((iV8 & 31) + 96)));
                    o10 o10VarH8 = n10VarG15.h(1937011556);
                    o10VarH8.getClass();
                    hl7Var2 = o10VarH8.c;
                    str = (String) pairCreate.second;
                    hl7Var2.A(12);
                    iD = hl7Var2.d();
                    rgaVarArr = new rga[iD];
                    j3 = jD;
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    ox3Var = null;
                    while (i8 < iD) {
                        i15 = hl7Var2.b;
                        iD2 = hl7Var2.d();
                        ArrayList arrayList10 = arrayList4;
                        if (iD2 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i16 = iD11;
                        str2 = "childAtomSize must be positive";
                        hw6.O("childAtomSize must be positive", z3);
                        iD3 = hl7Var2.d();
                        int i510 = i53;
                        if (iD3 != 1635148593) {
                            i17 = i4;
                            arrayList5 = arrayList5;
                            n10Var4 = n10Var4;
                            pairCreate = pairCreate;
                            i18 = i2;
                            iD = iD;
                            rgaVarArr = rgaVarArr;
                            i19 = i8;
                            hl7Var2.A(i15 + 16);
                            hl7Var2.B(16);
                            iV = hl7Var2.v();
                            iV2 = hl7Var2.v();
                            hl7Var2.B(50);
                            i20 = hl7Var2.b;
                            if (iD3 == 1701733238) {
                                i21 = i15;
                                i22 = iD2;
                                pairC = c(hl7Var2, i21, i22);
                                if (pairC != null) {
                                    iD3 = ((Integer) pairC.first).intValue();
                                    if (drmInitData == null) {
                                        drmInitDataCopyWithSchemeType = null;
                                    } else {
                                        drmInitDataCopyWithSchemeType = drmInitData.copyWithSchemeType(((rga) pairC.second).b);
                                    }
                                    rgaVarArr[i19] = (rga) pairC.second;
                                } else {
                                    drmInitDataCopyWithSchemeType = drmInitData;
                                }
                                hl7Var2.A(i20);
                            } else {
                                i21 = i15;
                                i22 = iD2;
                                drmInitDataCopyWithSchemeType = drmInitData;
                            }
                            if (iD3 == 1831958048) {
                                str3 = MimeTypes.VIDEO_MPEG;
                            } else if (iD3 == 1211250227) {
                                str3 = MimeTypes.VIDEO_H263;
                            } else {
                                str3 = null;
                            }
                            i23 = i20;
                            i24 = i21;
                            str = str;
                            str4 = str3;
                            fT = 1.0f;
                            z4 = false;
                            i25 = i10;
                            i26 = -1;
                            str5 = null;
                            bArr = null;
                            i27 = -1;
                            listOf = null;
                            byteBufferOrder = null;
                            r10Var = null;
                            i28 = -1;
                            i29 = -1;
                            while (true) {
                                if (i23 - i24 >= i22) {
                                    i27 = i27;
                                    break;
                                }
                                hl7Var2.A(i23);
                                i36 = hl7Var2.b;
                                int i511 = i23;
                                iD4 = hl7Var2.d();
                                i27 = i27;
                                if (iD4 != 0) {
                                }
                                if (iD4 > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                hw6.O(str2, z5);
                                iD5 = hl7Var2.d();
                                String str14 = str2;
                                if (iD5 == 1635148611) {
                                    if (str4 == null) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    hw6.O(null, z7);
                                    hl7Var2.A(i36 + 8);
                                    ka0VarA = ka0.a(hl7Var2);
                                    list3 = ka0VarA.a;
                                    i40 = ka0VarA.b;
                                    if (!z4) {
                                        fT = ka0VarA.e;
                                    }
                                    str6 = ka0VarA.f;
                                    str7 = "video/avc";
                                } else {
                                    if (iD5 == 1752589123) {
                                        if (str4 == null) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        hw6.O(null, z6);
                                        hl7Var2.A(i36 + 8);
                                        ui4VarA = ui4.a(hl7Var2);
                                        list3 = ui4VarA.a;
                                        i40 = ui4VarA.b;
                                        if (!z4) {
                                            fT = ui4VarA.c;
                                        }
                                        str6 = ui4VarA.d;
                                        str7 = "video/hevc";
                                    } else if (iD5 != 1685480259) {
                                        iD3 = iD3;
                                        i37 = i26;
                                        i38 = i22;
                                        bArr3 = bArr;
                                        drmInitData3 = drmInitDataCopyWithSchemeType;
                                        f2 = fT;
                                        list2 = listOf;
                                        q80VarB = q80.b(hl7Var2);
                                        if (q80VarB != null) {
                                            str5 = q80VarB.a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i27 = i27;
                                        listOf = list2;
                                        i26 = i37;
                                        fT = f2;
                                    } else {
                                        iD3 = iD3;
                                        i37 = i26;
                                        i38 = i22;
                                        bArr3 = bArr;
                                        drmInitData3 = drmInitDataCopyWithSchemeType;
                                        f2 = fT;
                                        list2 = listOf;
                                        q80VarB = q80.b(hl7Var2);
                                        if (q80VarB != null) {
                                            str5 = q80VarB.a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i27 = i27;
                                        listOf = list2;
                                        i26 = i37;
                                        fT = f2;
                                    }
                                    i23 = i511 + iD4;
                                    str2 = str14;
                                    iD3 = iD3;
                                    i22 = i38;
                                    drmInitDataCopyWithSchemeType = drmInitData3;
                                    bArr = bArr3;
                                }
                                iD3 = iD3;
                                listOf = list3;
                                i38 = i22;
                                bArr3 = bArr;
                                i25 = i40;
                                drmInitData3 = drmInitDataCopyWithSchemeType;
                                str4 = str7;
                                i27 = i27;
                                str5 = str6;
                                i23 = i511 + iD4;
                                str2 = str14;
                                iD3 = iD3;
                                i22 = i38;
                                drmInitDataCopyWithSchemeType = drmInitData3;
                                bArr = bArr3;
                            }
                            i30 = i26;
                            i31 = i22;
                            bArr2 = bArr;
                            drmInitData2 = drmInitDataCopyWithSchemeType;
                            f = fT;
                            list = listOf;
                            i32 = 3;
                            if (str4 == null) {
                                i4 = i17;
                            } else {
                                nx3Var = new nx3();
                                nx3Var.a = Integer.toString(i16);
                                nx3Var.k = str4;
                                nx3Var.f3762h = str5;
                                nx3Var.p = iV;
                                nx3Var.q = iV2;
                                nx3Var.t = f;
                                i4 = i17;
                                nx3Var.s = i4;
                                nx3Var.u = bArr2;
                                nx3Var.v = i30;
                                nx3Var.m = list;
                                nx3Var.n = drmInitData2;
                                i33 = i27;
                                if (i33 == -1) {
                                    i35 = i29;
                                    i34 = i28;
                                    if (i35 == -1) {
                                    }
                                    if (r10Var != null) {
                                        r10 r10Var4 = r10Var;
                                        nx3Var.f = a.e(r10Var4.c);
                                        nx3Var.g = a.e(r10Var4.d);
                                    }
                                    ox3Var = new ox3(nx3Var);
                                } else {
                                    i34 = i28;
                                    i35 = i29;
                                }
                                if (byteBufferOrder != null) {
                                    bArrArray = byteBufferOrder.array();
                                } else {
                                    bArrArray = null;
                                }
                                nx3Var.w = new qd1(i33, i35, i34, bArrArray);
                                if (r10Var != null) {
                                    r10 r10Var5 = r10Var;
                                    nx3Var.f = a.e(r10Var5.c);
                                    nx3Var.g = a.e(r10Var5.d);
                                }
                                ox3Var = new ox3(nx3Var);
                            }
                            i10 = i25;
                        } else {
                            i17 = i4;
                            arrayList5 = arrayList5;
                            n10Var4 = n10Var4;
                            pairCreate = pairCreate;
                            i18 = i2;
                            iD = iD;
                            rgaVarArr = rgaVarArr;
                            i19 = i8;
                            hl7Var2.A(i15 + 16);
                            hl7Var2.B(16);
                            iV = hl7Var2.v();
                            iV2 = hl7Var2.v();
                            hl7Var2.B(50);
                            i20 = hl7Var2.b;
                            if (iD3 == 1701733238) {
                                i21 = i15;
                                i22 = iD2;
                                pairC = c(hl7Var2, i21, i22);
                                if (pairC != null) {
                                    iD3 = ((Integer) pairC.first).intValue();
                                    if (drmInitData == null) {
                                        drmInitDataCopyWithSchemeType = null;
                                    } else {
                                        drmInitDataCopyWithSchemeType = drmInitData.copyWithSchemeType(((rga) pairC.second).b);
                                    }
                                    rgaVarArr[i19] = (rga) pairC.second;
                                } else {
                                    drmInitDataCopyWithSchemeType = drmInitData;
                                }
                                hl7Var2.A(i20);
                            } else {
                                i21 = i15;
                                i22 = iD2;
                                drmInitDataCopyWithSchemeType = drmInitData;
                            }
                            if (iD3 == 1831958048) {
                                str3 = MimeTypes.VIDEO_MPEG;
                            } else if (iD3 == 1211250227) {
                                str3 = MimeTypes.VIDEO_H263;
                            } else {
                                str3 = null;
                            }
                            i23 = i20;
                            i24 = i21;
                            str = str;
                            str4 = str3;
                            fT = 1.0f;
                            z4 = false;
                            i25 = i10;
                            i26 = -1;
                            str5 = null;
                            bArr = null;
                            i27 = -1;
                            listOf = null;
                            byteBufferOrder = null;
                            r10Var = null;
                            i28 = -1;
                            i29 = -1;
                            while (true) {
                                if (i23 - i24 >= i22) {
                                    i27 = i27;
                                    break;
                                }
                                hl7Var2.A(i23);
                                i36 = hl7Var2.b;
                                int i512 = i23;
                                iD4 = hl7Var2.d();
                                i27 = i27;
                                if (iD4 != 0) {
                                }
                                if (iD4 > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                hw6.O(str2, z5);
                                iD5 = hl7Var2.d();
                                String str15 = str2;
                                if (iD5 == 1635148611) {
                                    if (str4 == null) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    hw6.O(null, z7);
                                    hl7Var2.A(i36 + 8);
                                    ka0VarA = ka0.a(hl7Var2);
                                    list3 = ka0VarA.a;
                                    i40 = ka0VarA.b;
                                    if (!z4) {
                                        fT = ka0VarA.e;
                                    }
                                    str6 = ka0VarA.f;
                                    str7 = "video/avc";
                                } else {
                                    if (iD5 == 1752589123) {
                                        if (str4 == null) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        hw6.O(null, z6);
                                        hl7Var2.A(i36 + 8);
                                        ui4VarA = ui4.a(hl7Var2);
                                        list3 = ui4VarA.a;
                                        i40 = ui4VarA.b;
                                        if (!z4) {
                                            fT = ui4VarA.c;
                                        }
                                        str6 = ui4VarA.d;
                                        str7 = "video/hevc";
                                    } else if (iD5 != 1685480259) {
                                        iD3 = iD3;
                                        i37 = i26;
                                        i38 = i22;
                                        bArr3 = bArr;
                                        drmInitData3 = drmInitDataCopyWithSchemeType;
                                        f2 = fT;
                                        list2 = listOf;
                                        q80VarB = q80.b(hl7Var2);
                                        if (q80VarB != null) {
                                            str5 = q80VarB.a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i27 = i27;
                                        listOf = list2;
                                        i26 = i37;
                                        fT = f2;
                                    } else {
                                        iD3 = iD3;
                                        i37 = i26;
                                        i38 = i22;
                                        bArr3 = bArr;
                                        drmInitData3 = drmInitDataCopyWithSchemeType;
                                        f2 = fT;
                                        list2 = listOf;
                                        q80VarB = q80.b(hl7Var2);
                                        if (q80VarB != null) {
                                            str5 = q80VarB.a;
                                            str4 = "video/dolby-vision";
                                        }
                                        i27 = i27;
                                        listOf = list2;
                                        i26 = i37;
                                        fT = f2;
                                    }
                                    i23 = i512 + iD4;
                                    str2 = str15;
                                    iD3 = iD3;
                                    i22 = i38;
                                    drmInitDataCopyWithSchemeType = drmInitData3;
                                    bArr = bArr3;
                                }
                                iD3 = iD3;
                                listOf = list3;
                                i38 = i22;
                                bArr3 = bArr;
                                i25 = i40;
                                drmInitData3 = drmInitDataCopyWithSchemeType;
                                str4 = str7;
                                i27 = i27;
                                str5 = str6;
                                i23 = i512 + iD4;
                                str2 = str15;
                                iD3 = iD3;
                                i22 = i38;
                                drmInitDataCopyWithSchemeType = drmInitData3;
                                bArr = bArr3;
                            }
                            i30 = i26;
                            i31 = i22;
                            bArr2 = bArr;
                            drmInitData2 = drmInitDataCopyWithSchemeType;
                            f = fT;
                            list = listOf;
                            i32 = 3;
                            if (str4 == null) {
                                i4 = i17;
                            } else {
                                nx3Var = new nx3();
                                nx3Var.a = Integer.toString(i16);
                                nx3Var.k = str4;
                                nx3Var.f3762h = str5;
                                nx3Var.p = iV;
                                nx3Var.q = iV2;
                                nx3Var.t = f;
                                i4 = i17;
                                nx3Var.s = i4;
                                nx3Var.u = bArr2;
                                nx3Var.v = i30;
                                nx3Var.m = list;
                                nx3Var.n = drmInitData2;
                                i33 = i27;
                                if (i33 == -1) {
                                    i35 = i29;
                                    i34 = i28;
                                    if (i35 == -1) {
                                    }
                                    if (r10Var != null) {
                                        r10 r10Var6 = r10Var;
                                        nx3Var.f = a.e(r10Var6.c);
                                        nx3Var.g = a.e(r10Var6.d);
                                    }
                                    ox3Var = new ox3(nx3Var);
                                } else {
                                    i34 = i28;
                                    i35 = i29;
                                }
                                if (byteBufferOrder != null) {
                                    bArrArray = byteBufferOrder.array();
                                } else {
                                    bArrArray = null;
                                }
                                nx3Var.w = new qd1(i33, i35, i34, bArrArray);
                                if (r10Var != null) {
                                    r10 r10Var7 = r10Var;
                                    nx3Var.f = a.e(r10Var7.c);
                                    nx3Var.g = a.e(r10Var7.d);
                                }
                                ox3Var = new ox3(nx3Var);
                            }
                            i10 = i25;
                        }
                        hl7Var2.A(i24 + i31);
                        i8 = i19 + 1;
                        drmInitData = drmInitData;
                        i54 = i32;
                        arrayList4 = arrayList10;
                        iD11 = i16;
                        i53 = i510;
                        iD = iD;
                        str = str;
                        arrayList5 = arrayList5;
                        pairCreate = pairCreate;
                        n10Var4 = n10Var4;
                        i2 = i18;
                        rgaVarArr = rgaVarArr;
                        arrayList6 = null;
                    }
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    i11 = iD11;
                    i12 = i53;
                    n10Var2 = n10Var4;
                    pair = pairCreate;
                    i13 = i2;
                    rgaVarArr2 = rgaVarArr;
                    if (z) {
                        n10Var4 = n10Var2;
                        n10VarG = n10Var4.g(1701082227);
                        if (n10VarG != null) {
                            o10VarH = n10VarG.h(1701606260);
                            if (o10VarH == null) {
                                pairCreate2 = null;
                                arrayList6 = null;
                            } else {
                                hl7Var3 = o10VarH.c;
                                hl7Var3.A(8);
                                iF2 = p10.f(hl7Var3.d());
                                iT = hl7Var3.t();
                                jArr = new long[iT];
                                jArr2 = new long[iT];
                                while (i14 < iT) {
                                    if (iF2 == 1) {
                                        jR3 = hl7Var3.u();
                                    } else {
                                        jR3 = hl7Var3.r();
                                    }
                                    jArr[i14] = jR3;
                                    if (iF2 == 1) {
                                        jD2 = hl7Var3.k();
                                    } else {
                                        jD2 = hl7Var3.d();
                                    }
                                    jArr2[i14] = jD2;
                                    if (hl7Var3.n() == 1) {
                                        zg0.p("Unsupported media rate.");
                                        return null;
                                    }
                                    hl7Var3.B(2);
                                }
                                arrayList6 = null;
                                pairCreate2 = Pair.create(jArr, jArr2);
                            }
                            if (pairCreate2 != null) {
                                r30 = (long[]) pairCreate2.first;
                                r31 = (long[]) pairCreate2.second;
                            }
                            if (ox3Var == null) {
                                q44Var = q44Var;
                                pgaVar = new pga(i11, i13, ((Long) pair.first).longValue(), jR2, j3, ox3Var, i9, rgaVarArr2, i10, r30, r31);
                            }
                            pgaVar2 = (pga) q44Var.apply(pgaVar);
                            if (pgaVar2 == null) {
                                arrayList3 = arrayList2;
                            } else {
                                n10 n10VarG16 = n10Var4.g(1835297121);
                                n10VarG16.getClass();
                                n10 n10VarG17 = n10VarG16.g(1835626086);
                                n10VarG17.getClass();
                                n10 n10VarG18 = n10VarG17.g(1937007212);
                                n10VarG18.getClass();
                                fha fhaVarD4 = d(pgaVar2, n10VarG18, m64Var);
                                arrayList3 = arrayList2;
                                arrayList3.add(fhaVarD4);
                            }
                        }
                        ArrayList arrayList11 = arrayList6;
                        r31 = arrayList11;
                        r30 = arrayList11;
                        if (ox3Var == null) {
                            q44Var = q44Var;
                            pgaVar = new pga(i11, i13, ((Long) pair.first).longValue(), jR2, j3, ox3Var, i9, rgaVarArr2, i10, r30, r31);
                        }
                        pgaVar2 = (pga) q44Var.apply(pgaVar);
                        if (pgaVar2 == null) {
                            arrayList3 = arrayList2;
                        } else {
                            n10 n10VarG19 = n10Var4.g(1835297121);
                            n10VarG19.getClass();
                            n10 n10VarG110 = n10VarG19.g(1835626086);
                            n10VarG110.getClass();
                            n10 n10VarG111 = n10VarG110.g(1937007212);
                            n10VarG111.getClass();
                            fha fhaVarD5 = d(pgaVar2, n10VarG111, m64Var);
                            arrayList3 = arrayList2;
                            arrayList3.add(fhaVarD5);
                        }
                    } else {
                        n10Var4 = n10Var2;
                    }
                    arrayList6 = null;
                    ArrayList arrayList12 = arrayList6;
                    r31 = arrayList12;
                    r30 = arrayList12;
                    if (ox3Var == null) {
                        q44Var = q44Var;
                        pgaVar = new pga(i11, i13, ((Long) pair.first).longValue(), jR2, j3, ox3Var, i9, rgaVarArr2, i10, r30, r31);
                    }
                    pgaVar2 = (pga) q44Var.apply(pgaVar);
                    if (pgaVar2 == null) {
                        arrayList3 = arrayList2;
                    } else {
                        n10 n10VarG112 = n10Var4.g(1835297121);
                        n10VarG112.getClass();
                        n10 n10VarG113 = n10VarG112.g(1835626086);
                        n10VarG113.getClass();
                        n10 n10VarG114 = n10VarG113.g(1937007212);
                        n10VarG114.getClass();
                        fha fhaVarD6 = d(pgaVar2, n10VarG114, m64Var);
                        arrayList3 = arrayList2;
                        arrayList3.add(fhaVarD6);
                    }
                }
                pgaVar = arrayList6;
                pgaVar2 = (pga) q44Var.apply(pgaVar);
                if (pgaVar2 == null) {
                    arrayList3 = arrayList2;
                } else {
                    n10 n10VarG115 = n10Var4.g(1835297121);
                    n10VarG115.getClass();
                    n10 n10VarG116 = n10VarG115.g(1835626086);
                    n10VarG116.getClass();
                    n10 n10VarG117 = n10VarG116.g(1937007212);
                    n10VarG117.getClass();
                    fha fhaVarD7 = d(pgaVar2, n10VarG117, m64Var);
                    arrayList3 = arrayList2;
                    arrayList3.add(fhaVarD7);
                }
            }
            i53 = i12 + 1;
            n10Var3 = n10Var;
            arrayList5 = arrayList3;
            arrayList4 = arrayList;
        }
        return arrayList5;
    }
}
