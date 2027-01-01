package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yib extends gy9 {
    public rha o;
    public int p;
    public boolean q;
    public zib r;
    public si5 s;

    @Override // defpackage.gy9
    public final void a(long j) {
        this.d = j;
        this.q = j != 0;
        zib zibVar = this.r;
        this.p = zibVar != null ? zibVar.e : 0;
    }

    @Override // defpackage.gy9
    public final long c(hl7 hl7Var) {
        byte b = hl7Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        rha rhaVar = this.o;
        jna.i(rhaVar);
        boolean z = ((pm1[]) rhaVar.c)[(b >> 1) & (255 >>> (8 - rhaVar.b))].b;
        zib zibVar = (zib) rhaVar.d;
        int i2 = !z ? zibVar.e : zibVar.f;
        long j = this.q ? (this.p + i2) / 4 : 0;
        byte[] bArr = hl7Var.a;
        int length = bArr.length;
        int i3 = hl7Var.c + 4;
        if (length < i3) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
            hl7Var.y(bArrCopyOf, bArrCopyOf.length);
        } else {
            hl7Var.z(i3);
        }
        byte[] bArr2 = hl7Var.a;
        int i4 = hl7Var.c;
        bArr2[i4 - 4] = (byte) (j & 255);
        bArr2[i4 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i4 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i4 - 1] = (byte) ((j >>> 24) & 255);
        this.q = true;
        this.p = i2;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x03eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x03ee  */
    @Override // defpackage.gy9
    public final boolean e(hl7 hl7Var, long j, ee6 ee6Var) throws ParserException {
        rha rhaVar;
        int i2;
        int i3;
        if (this.o != null) {
            ((ox3) ee6Var.b).getClass();
            return false;
        }
        zib zibVar = this.r;
        int i4 = 1;
        if (zibVar != null) {
            si5 si5Var = this.s;
            if (si5Var == null) {
                this.s = ajb.b(hl7Var, true, true);
            } else {
                int i5 = hl7Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(hl7Var.a, 0, bArr, 0, i5);
                int i6 = zibVar.a;
                int i7 = 5;
                ajb.c(5, hl7Var, false);
                int iQ = hl7Var.q() + 1;
                b31 b31Var = new b31(hl7Var.a, 7);
                int i8 = 8;
                b31Var.t(hl7Var.b * 8);
                int i9 = 0;
                while (true) {
                    int i10 = i8;
                    int i11 = 16;
                    if (i9 < iQ) {
                        int i12 = i4;
                        if (b31Var.i(24) != 5653314) {
                            throw ParserException.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + ((b31Var.c * 8) + b31Var.e), null);
                        }
                        int i13 = b31Var.i(16);
                        int i14 = b31Var.i(24);
                        long[] jArr = new long[i14];
                        long jFloor = 0;
                        if (b31Var.h()) {
                            i2 = iQ;
                            int i15 = b31Var.i(i7) + 1;
                            int i16 = 0;
                            while (i16 < i14) {
                                int i17 = 0;
                                for (int i18 = i14 - i16; i18 > 0; i18 >>>= 1) {
                                    i17++;
                                }
                                int i19 = b31Var.i(i17);
                                int i20 = 0;
                                while (i20 < i19 && i16 < i14) {
                                    int i21 = i16;
                                    jArr[i21] = i15;
                                    i16 = i21 + 1;
                                    i20++;
                                    zibVar = zibVar;
                                }
                                i15++;
                                i16 = i16;
                                zibVar = zibVar;
                            }
                        } else {
                            boolean zH = b31Var.h();
                            int i22 = 0;
                            while (i22 < i14) {
                                if (zH) {
                                    if (b31Var.h()) {
                                        jArr[i22] = b31Var.i(i7) + 1;
                                    } else {
                                        jArr[i22] = 0;
                                    }
                                    i3 = 5;
                                } else {
                                    i3 = i7;
                                    iQ = iQ;
                                    jArr[i22] = b31Var.i(i3) + 1;
                                }
                                i22++;
                                i7 = i3;
                                iQ = iQ;
                            }
                            i2 = iQ;
                        }
                        zib zibVar2 = zibVar;
                        int i23 = b31Var.i(4);
                        if (i23 > 2) {
                            throw ParserException.createForMalformedContainer("lookup type greater than 2 not decodable: " + i23, null);
                        }
                        if (i23 == i12 || i23 == 2) {
                            b31Var.t(32);
                            b31Var.t(32);
                            int i24 = b31Var.i(4) + i12;
                            b31Var.t(i12);
                            if (i23 != i12) {
                                jFloor = ((long) i14) * ((long) i13);
                            } else if (i13 != 0) {
                                jFloor = (long) Math.floor(Math.pow(i14, 1.0d / ((double) i13)));
                            }
                            b31Var.t((int) (((long) i24) * jFloor));
                        }
                        i9++;
                        i8 = i10;
                        iQ = i2;
                        zibVar = zibVar2;
                        i4 = 1;
                        i7 = 5;
                    } else {
                        zib zibVar3 = zibVar;
                        int i25 = 6;
                        int i26 = b31Var.i(6) + 1;
                        for (int i27 = 0; i27 < i26; i27++) {
                            if (b31Var.i(16) != 0) {
                                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i28 = 1;
                        int i29 = b31Var.i(6) + 1;
                        int i30 = 0;
                        while (true) {
                            int i31 = 3;
                            if (i30 >= i29) {
                                int i32 = b31Var.i(i25) + 1;
                                int i33 = 0;
                                while (i33 < i32) {
                                    if (b31Var.i(16) > 2) {
                                        throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
                                    }
                                    b31Var.t(24);
                                    b31Var.t(24);
                                    b31Var.t(24);
                                    int i34 = b31Var.i(i25) + 1;
                                    int i35 = 8;
                                    b31Var.t(8);
                                    int[] iArr = new int[i34];
                                    for (int i36 = 0; i36 < i34; i36++) {
                                        iArr[i36] = ((b31Var.h() ? b31Var.i(5) : 0) * 8) + b31Var.i(3);
                                    }
                                    int i37 = 0;
                                    while (i37 < i34) {
                                        int i38 = 0;
                                        while (i38 < i35) {
                                            if ((iArr[i37] & (1 << i38)) != 0) {
                                                b31Var.t(i35);
                                            }
                                            i38++;
                                            i35 = 8;
                                        }
                                        i37++;
                                        i35 = 8;
                                    }
                                    i33++;
                                    i25 = 6;
                                }
                                int i39 = b31Var.i(i25) + 1;
                                for (int i40 = 0; i40 < i39; i40++) {
                                    int i41 = b31Var.i(16);
                                    if (i41 != 0) {
                                        hw6.W("VorbisUtil", "mapping type other than 0 not supported: " + i41);
                                    } else {
                                        int i42 = b31Var.h() ? b31Var.i(4) + 1 : 1;
                                        if (b31Var.h()) {
                                            int i43 = b31Var.i(8) + 1;
                                            for (int i44 = 0; i44 < i43; i44++) {
                                                int i45 = i6 - 1;
                                                int i46 = 0;
                                                for (int i47 = i45; i47 > 0; i47 >>>= 1) {
                                                    i46++;
                                                }
                                                b31Var.t(i46);
                                                int i48 = 0;
                                                while (i45 > 0) {
                                                    i48++;
                                                    i45 >>>= 1;
                                                }
                                                b31Var.t(i48);
                                            }
                                        }
                                        if (b31Var.i(2) != 0) {
                                            throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (i42 > 1) {
                                            for (int i49 = 0; i49 < i6; i49++) {
                                                b31Var.t(4);
                                            }
                                        }
                                        for (int i50 = 0; i50 < i42; i50++) {
                                            b31Var.t(8);
                                            b31Var.t(8);
                                            b31Var.t(8);
                                        }
                                    }
                                }
                                int i51 = b31Var.i(6);
                                int i52 = i51 + 1;
                                pm1[] pm1VarArr = new pm1[i52];
                                for (int i53 = 0; i53 < i52; i53++) {
                                    boolean zH2 = b31Var.h();
                                    b31Var.i(16);
                                    b31Var.i(16);
                                    b31Var.i(8);
                                    pm1VarArr[i53] = new pm1(zH2, 6);
                                }
                                if (!b31Var.h()) {
                                    throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
                                }
                                int i54 = 0;
                                while (i51 > 0) {
                                    i54++;
                                    i51 >>>= 1;
                                }
                                rhaVar = new rha(zibVar3, si5Var, bArr, pm1VarArr, i54, 9);
                                break;
                            }
                            int i55 = b31Var.i(i11);
                            if (i55 == 0) {
                                int i56 = i10;
                                b31Var.t(i56);
                                b31Var.t(16);
                                b31Var.t(16);
                                b31Var.t(6);
                                b31Var.t(i56);
                                int i57 = b31Var.i(4) + 1;
                                int i58 = 0;
                                while (i58 < i57) {
                                    b31Var.t(i56);
                                    i58++;
                                    i56 = 8;
                                }
                            } else {
                                if (i55 != i28) {
                                    throw ParserException.createForMalformedContainer("floor type greater than 1 not decodable: " + i55, null);
                                }
                                int i59 = b31Var.i(5);
                                int[] iArr2 = new int[i59];
                                int i60 = -1;
                                for (int i61 = 0; i61 < i59; i61++) {
                                    int i62 = b31Var.i(4);
                                    iArr2[i61] = i62;
                                    if (i62 > i60) {
                                        i60 = i62;
                                    }
                                }
                                int i63 = i60 + 1;
                                int[] iArr3 = new int[i63];
                                int i64 = 0;
                                while (i64 < i63) {
                                    iArr3[i64] = b31Var.i(i31) + 1;
                                    int i65 = b31Var.i(2);
                                    int i66 = i10;
                                    if (i65 > 0) {
                                        b31Var.t(i66);
                                    }
                                    int i67 = 0;
                                    for (int i68 = 1; i67 < (i68 << i65); i68 = 1) {
                                        b31Var.t(i66);
                                        i67++;
                                        i66 = 8;
                                    }
                                    i64++;
                                    i10 = 8;
                                    i31 = 3;
                                }
                                b31Var.t(2);
                                int i69 = b31Var.i(4);
                                int i70 = 0;
                                int i71 = 0;
                                for (int i72 = 0; i72 < i59; i72++) {
                                    i70 += iArr3[iArr2[i72]];
                                    while (i71 < i70) {
                                        b31Var.t(i69);
                                        i71++;
                                    }
                                }
                            }
                            i30++;
                            i10 = 8;
                            i25 = 6;
                            i11 = 16;
                            i28 = 1;
                        }
                    }
                }
            }
            this.o = rhaVar;
            if (rhaVar == null) {
                return true;
            }
            zib zibVar4 = (zib) rhaVar.d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(zibVar4.g);
            arrayList.add((byte[]) rhaVar.f);
            Metadata metadataA = ajb.a(ImmutableList.copyOf((String[]) ((si5) rhaVar.e).b));
            nx3 nx3Var = new nx3();
            nx3Var.k = MimeTypes.AUDIO_VORBIS;
            nx3Var.f = zibVar4.d;
            nx3Var.g = zibVar4.c;
            nx3Var.x = zibVar4.a;
            nx3Var.y = zibVar4.b;
            nx3Var.m = arrayList;
            nx3Var.f3763i = metadataA;
            ee6Var.b = new ox3(nx3Var);
            return true;
        }
        ajb.c(1, hl7Var, false);
        hl7Var.i();
        int iQ2 = hl7Var.q();
        int i73 = hl7Var.i();
        int iF = hl7Var.f();
        int i74 = iF <= 0 ? -1 : iF;
        int iF2 = hl7Var.f();
        int i75 = iF2 <= 0 ? -1 : iF2;
        hl7Var.f();
        int iQ3 = hl7Var.q();
        int iPow = (int) Math.pow(2.0d, iQ3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iQ3 & PsExtractor.VIDEO_STREAM_MASK) >> 4);
        hl7Var.q();
        this.r = new zib(iQ2, i73, i74, i75, iPow, iPow2, Arrays.copyOf(hl7Var.a, hl7Var.c));
        rhaVar = null;
        this.o = rhaVar;
        if (rhaVar == null) {
            return true;
        }
        zib zibVar5 = (zib) rhaVar.d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zibVar5.g);
        arrayList2.add((byte[]) rhaVar.f);
        Metadata metadataA2 = ajb.a(ImmutableList.copyOf((String[]) ((si5) rhaVar.e).b));
        nx3 nx3Var2 = new nx3();
        nx3Var2.k = MimeTypes.AUDIO_VORBIS;
        nx3Var2.f = zibVar5.d;
        nx3Var2.g = zibVar5.c;
        nx3Var2.x = zibVar5.a;
        nx3Var2.y = zibVar5.b;
        nx3Var2.m = arrayList2;
        nx3Var2.f3763i = metadataA2;
        ee6Var.b = new ox3(nx3Var2);
        return true;
    }

    @Override // defpackage.gy9
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = null;
            this.r = null;
            this.s = null;
        }
        this.p = 0;
        this.q = false;
    }
}
