package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xib extends gy9 {
    public rha o;
    public int p;
    public boolean q;
    public zib r;
    public qza s;

    @Override // defpackage.gy9
    public final void a(long j) {
        this.d = j;
        this.q = j != 0;
        zib zibVar = this.r;
        this.p = zibVar != null ? zibVar.e : 0;
    }

    @Override // defpackage.gy9
    public final long b(gl7 gl7Var) {
        byte b = gl7Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        rha rhaVar = this.o;
        bxb.n(rhaVar);
        boolean z = ((pm1[]) rhaVar.c)[(b >> 1) & (255 >>> (8 - rhaVar.b))].b;
        zib zibVar = (zib) rhaVar.d;
        int i2 = !z ? zibVar.e : zibVar.f;
        long j = this.q ? (this.p + i2) / 4 : 0;
        byte[] bArr = gl7Var.a;
        int length = bArr.length;
        int i3 = gl7Var.c + 4;
        if (length < i3) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
            gl7Var.D(bArrCopyOf, bArrCopyOf.length);
        } else {
            gl7Var.E(i3);
        }
        byte[] bArr2 = gl7Var.a;
        int i4 = gl7Var.c;
        bArr2[i4 - 4] = (byte) (j & 255);
        bArr2[i4 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i4 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i4 - 1] = (byte) ((j >>> 24) & 255);
        this.q = true;
        this.p = i2;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x03a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x03a5  */
    @Override // defpackage.gy9
    public final boolean d(gl7 gl7Var, long j, ah6 ah6Var) throws ParserException {
        rha rhaVar;
        if (this.o != null) {
            ((b) ah6Var.b).getClass();
            return false;
        }
        zib zibVar = this.r;
        int i2 = 4;
        if (zibVar != null) {
            qza qzaVar = this.s;
            if (qzaVar == null) {
                this.s = jx6.D(gl7Var, true, true);
            } else {
                int i3 = gl7Var.c;
                byte[] bArr = new byte[i3];
                System.arraycopy(gl7Var.a, 0, bArr, 0, i3);
                int i4 = zibVar.a;
                int i5 = 5;
                jx6.M(5, gl7Var, false);
                int iT = gl7Var.t() + 1;
                b31 b31Var = new b31(gl7Var.a, 6);
                int i6 = 8;
                b31Var.t(gl7Var.b * 8);
                int i7 = 0;
                while (true) {
                    int i8 = i6;
                    int i9 = 16;
                    if (i7 >= iT) {
                        int i10 = b31Var.i(6) + 1;
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (b31Var.i(16) != 0) {
                                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i12 = 1;
                        int i13 = b31Var.i(6) + 1;
                        int i14 = 0;
                        while (true) {
                            int i15 = 3;
                            if (i14 >= i13) {
                                int i16 = 6;
                                int i17 = b31Var.i(6) + 1;
                                int i18 = 0;
                                while (i18 < i17) {
                                    if (b31Var.i(16) > 2) {
                                        throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
                                    }
                                    b31Var.t(24);
                                    b31Var.t(24);
                                    b31Var.t(24);
                                    int i19 = b31Var.i(i16) + 1;
                                    int i20 = 8;
                                    b31Var.t(8);
                                    int[] iArr = new int[i19];
                                    for (int i21 = 0; i21 < i19; i21++) {
                                        iArr[i21] = ((b31Var.h() ? b31Var.i(5) : 0) * 8) + b31Var.i(3);
                                    }
                                    int i22 = 0;
                                    while (i22 < i19) {
                                        int i23 = 0;
                                        while (i23 < i20) {
                                            if ((iArr[i22] & (1 << i23)) != 0) {
                                                b31Var.t(i20);
                                            }
                                            i23++;
                                            i20 = 8;
                                        }
                                        i22++;
                                        i20 = 8;
                                    }
                                    i18++;
                                    i16 = 6;
                                }
                                int i24 = b31Var.i(i16) + 1;
                                for (int i25 = 0; i25 < i24; i25++) {
                                    int i26 = b31Var.i(16);
                                    if (i26 != 0) {
                                        te6.b0("VorbisUtil", "mapping type other than 0 not supported: " + i26);
                                    } else {
                                        int i27 = b31Var.h() ? b31Var.i(4) + 1 : 1;
                                        if (b31Var.h()) {
                                            int i28 = b31Var.i(8) + 1;
                                            for (int i29 = 0; i29 < i28; i29++) {
                                                int i30 = i4 - 1;
                                                int i31 = 0;
                                                for (int i32 = i30; i32 > 0; i32 >>>= 1) {
                                                    i31++;
                                                }
                                                b31Var.t(i31);
                                                int i33 = 0;
                                                while (i30 > 0) {
                                                    i33++;
                                                    i30 >>>= 1;
                                                }
                                                b31Var.t(i33);
                                            }
                                        }
                                        if (b31Var.i(2) != 0) {
                                            throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (i27 > 1) {
                                            for (int i34 = 0; i34 < i4; i34++) {
                                                b31Var.t(4);
                                            }
                                        }
                                        for (int i35 = 0; i35 < i27; i35++) {
                                            b31Var.t(8);
                                            b31Var.t(8);
                                            b31Var.t(8);
                                        }
                                    }
                                }
                                int i36 = b31Var.i(6);
                                int i37 = i36 + 1;
                                pm1[] pm1VarArr = new pm1[i37];
                                for (int i38 = 0; i38 < i37; i38++) {
                                    boolean zH = b31Var.h();
                                    b31Var.i(16);
                                    b31Var.i(16);
                                    b31Var.i(8);
                                    pm1VarArr[i38] = new pm1(zH, 5);
                                }
                                if (!b31Var.h()) {
                                    throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
                                }
                                int i39 = 0;
                                while (i36 > 0) {
                                    i39++;
                                    i36 >>>= 1;
                                }
                                rhaVar = new rha(zibVar, qzaVar, bArr, pm1VarArr, i39, 8);
                                break;
                            }
                            int i40 = b31Var.i(i9);
                            if (i40 == 0) {
                                int i41 = i8;
                                b31Var.t(i41);
                                b31Var.t(16);
                                b31Var.t(16);
                                b31Var.t(6);
                                b31Var.t(i41);
                                int i42 = b31Var.i(4) + 1;
                                int i43 = 0;
                                while (i43 < i42) {
                                    b31Var.t(i41);
                                    i43++;
                                    i41 = 8;
                                }
                            } else {
                                if (i40 != i12) {
                                    throw ParserException.createForMalformedContainer("floor type greater than 1 not decodable: " + i40, null);
                                }
                                int i44 = b31Var.i(5);
                                int[] iArr2 = new int[i44];
                                int i45 = -1;
                                for (int i46 = 0; i46 < i44; i46++) {
                                    int i47 = b31Var.i(i2);
                                    iArr2[i46] = i47;
                                    if (i47 > i45) {
                                        i45 = i47;
                                    }
                                }
                                int i48 = i45 + 1;
                                int[] iArr3 = new int[i48];
                                int i49 = 0;
                                while (i49 < i48) {
                                    iArr3[i49] = b31Var.i(i15) + 1;
                                    int i50 = b31Var.i(2);
                                    int i51 = i8;
                                    if (i50 > 0) {
                                        b31Var.t(i51);
                                    }
                                    int[] iArr4 = iArr2;
                                    int i52 = 0;
                                    for (int i53 = 1; i52 < (i53 << i50); i53 = 1) {
                                        b31Var.t(i51);
                                        i52++;
                                        i51 = 8;
                                    }
                                    i49++;
                                    iArr2 = iArr4;
                                    i8 = 8;
                                    i15 = 3;
                                }
                                int[] iArr5 = iArr2;
                                b31Var.t(2);
                                int i54 = b31Var.i(4);
                                int i55 = 0;
                                int i56 = 0;
                                for (int i57 = 0; i57 < i44; i57++) {
                                    i55 += iArr3[iArr5[i57]];
                                    while (i56 < i55) {
                                        b31Var.t(i54);
                                        i56++;
                                    }
                                }
                            }
                            i14++;
                            i8 = 8;
                            i12 = 1;
                            i9 = 16;
                            i2 = 4;
                        }
                    } else {
                        if (b31Var.i(24) != 5653314) {
                            throw ParserException.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + ((b31Var.c * 8) + b31Var.e), null);
                        }
                        int i58 = b31Var.i(16);
                        int i59 = b31Var.i(24);
                        if (b31Var.h()) {
                            b31Var.t(i5);
                            int i60 = 0;
                            while (i60 < i59) {
                                int i61 = 0;
                                for (int i62 = i59 - i60; i62 > 0; i62 >>>= 1) {
                                    i61++;
                                }
                                i60 += b31Var.i(i61);
                            }
                        } else {
                            boolean zH2 = b31Var.h();
                            for (int i63 = 0; i63 < i59; i63++) {
                                if (!zH2) {
                                    b31Var.t(i5);
                                } else if (b31Var.h()) {
                                    b31Var.t(i5);
                                }
                            }
                        }
                        int i64 = b31Var.i(4);
                        if (i64 > 2) {
                            throw ParserException.createForMalformedContainer("lookup type greater than 2 not decodable: " + i64, null);
                        }
                        if (i64 == 1 || i64 == 2) {
                            b31Var.t(32);
                            b31Var.t(32);
                            int i65 = b31Var.i(4) + 1;
                            b31Var.t(1);
                            b31Var.t((int) ((i64 == 1 ? i58 != 0 ? (long) Math.floor(Math.pow(i59, 1.0d / ((double) i58))) : 0L : ((long) i58) * ((long) i59)) * ((long) i65)));
                        }
                        i7++;
                        i6 = i8;
                        i5 = 5;
                    }
                }
            }
            this.o = rhaVar;
            if (rhaVar == null) {
                return true;
            }
            zib zibVar2 = (zib) rhaVar.d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(zibVar2.g);
            arrayList.add((byte[]) rhaVar.f);
            uj6 uj6VarC = jx6.C(ImmutableList.copyOf((String[]) ((qza) rhaVar.e).a));
            mx3 mx3Var = new mx3();
            mx3Var.l = rk6.p("audio/ogg");
            mx3Var.m = rk6.p(MimeTypes.AUDIO_VORBIS);
            mx3Var.f3678h = zibVar2.d;
            mx3Var.f3679i = zibVar2.c;
            mx3Var.C = zibVar2.a;
            mx3Var.D = zibVar2.b;
            mx3Var.p = arrayList;
            mx3Var.k = uj6VarC;
            ah6Var.b = new b(mx3Var);
            return true;
        }
        jx6.M(1, gl7Var, false);
        gl7Var.l();
        int iT2 = gl7Var.t();
        int iL = gl7Var.l();
        int i66 = gl7Var.i();
        int i67 = i66 <= 0 ? -1 : i66;
        int i68 = gl7Var.i();
        int i69 = i68 <= 0 ? -1 : i68;
        gl7Var.i();
        int iT3 = gl7Var.t();
        int iPow = (int) Math.pow(2.0d, iT3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iT3 & PsExtractor.VIDEO_STREAM_MASK) >> 4);
        gl7Var.t();
        this.r = new zib(iT2, iL, i67, i69, iPow, iPow2, Arrays.copyOf(gl7Var.a, gl7Var.c));
        rhaVar = null;
        this.o = rhaVar;
        if (rhaVar == null) {
            return true;
        }
        zib zibVar3 = (zib) rhaVar.d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zibVar3.g);
        arrayList2.add((byte[]) rhaVar.f);
        uj6 uj6VarC2 = jx6.C(ImmutableList.copyOf((String[]) ((qza) rhaVar.e).a));
        mx3 mx3Var2 = new mx3();
        mx3Var2.l = rk6.p("audio/ogg");
        mx3Var2.m = rk6.p(MimeTypes.AUDIO_VORBIS);
        mx3Var2.f3678h = zibVar3.d;
        mx3Var2.f3679i = zibVar3.c;
        mx3Var2.C = zibVar3.a;
        mx3Var2.D = zibVar3.b;
        mx3Var2.p = arrayList2;
        mx3Var2.k = uj6VarC2;
        ah6Var.b = new b(mx3Var2);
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
