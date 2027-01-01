package defpackage;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bmb implements cmb, dmb {
    public static final int[] n = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] o = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 130, 143, 157, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 190, 209, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public static final int[] p = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] q = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 130, 143, 157, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 190, 209, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final /* synthetic */ int a = 0;
    public final int b;
    public final byte[] c;
    public final int d;
    public int e;
    public long f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f372i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;

    public bmb(gi3 gi3Var, dha dhaVar, hmb hmbVar) throws ParserException {
        this.f372i = gi3Var;
        this.j = dhaVar;
        this.k = hmbVar;
        int i2 = hmbVar.b;
        int iMax = Math.max(1, i2 / 10);
        this.d = iMax;
        byte[] bArr = hmbVar.e;
        int length = bArr.length;
        byte b = bArr[0];
        byte b2 = bArr[1];
        int i3 = ((bArr[3] & 255) << 8) | (bArr[2] & 255);
        this.b = i3;
        int i4 = hmbVar.a;
        int i5 = hmbVar.c;
        int i6 = (((i5 - (i4 * 4)) * 8) / (hmbVar.d * i4)) + 1;
        if (i3 != i6) {
            throw ParserException.createForMalformedContainer("Expected frames per block: " + i6 + "; got: " + i3, null);
        }
        int iF = iya.f(iMax, i3);
        this.c = new byte[iF * i5];
        this.l = new hl7(i3 * 2 * i4 * iF);
        int i7 = ((i5 * i2) * 8) / i3;
        nx3 nx3Var = new nx3();
        nx3Var.k = MimeTypes.AUDIO_RAW;
        nx3Var.f = i7;
        nx3Var.g = i7;
        nx3Var.l = iMax * 2 * i4;
        nx3Var.x = i4;
        nx3Var.y = i2;
        nx3Var.z = 2;
        this.m = new ox3(nx3Var);
    }

    @Override // defpackage.cmb, defpackage.dmb
    public final void a(int i2, long j) {
        int i3 = this.a;
        Object obj = this.m;
        Object obj2 = this.j;
        Object obj3 = this.k;
        Object obj4 = this.f372i;
        switch (i3) {
            case 0:
                ((fi3) obj4).f(new imb((hmb) obj3, this.b, i2, j));
                ((cha) obj2).d((b) obj);
                break;
            default:
                ((gi3) obj4).h(new jmb((hmb) obj3, this.b, i2, j));
                ((dha) obj2).b((ox3) obj);
                break;
        }
    }

    @Override // defpackage.cmb, defpackage.dmb
    public final void b(long j) {
        switch (this.a) {
            case 0:
                this.e = 0;
                this.f = j;
                this.g = 0;
                this.f371h = 0L;
                break;
            default:
                this.e = 0;
                this.f = j;
                this.g = 0;
                this.f371h = 0L;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x0150  */
    /* JADX WARN: Code duplicated, block: B:37:0x0154  */
    /* JADX WARN: Code duplicated, block: B:43:0x004b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0042 -> B:4:0x0026). Please report as a decompilation issue!!! */
    @Override // defpackage.cmb
    public boolean c(di3 di3Var, long j) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte[] bArr2;
        int i8;
        int i9;
        int i10;
        int iH;
        int iMin;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        byte b;
        int i14;
        int i15;
        int i16;
        int i17;
        int iB;
        int i18;
        int i19;
        gl7 gl7Var = (gl7) this.l;
        int i20 = this.g;
        hmb hmbVar = (hmb) this.k;
        int i21 = 2;
        int i22 = i20 / (hmbVar.a * 2);
        int i23 = this.d;
        int i24 = this.b;
        int iF = jya.f(i23 - i22, i24);
        int i25 = hmbVar.c;
        int i26 = iF * i25;
        boolean z = j == 0;
        while (true) {
            bArr = this.c;
            if (z && (i18 = this.e) < i26) {
                i19 = di3Var.read(bArr, this.e, (int) Math.min(i26 - i18, j));
                if (i19 == -1) {
                    break;
                }
                this.e += i19;
                bArr = this.c;
                if (z) {
                }
            }
            i2 = this.e / i25;
            if (i2 > 0) {
                i4 = 0;
                while (i4 < i2) {
                    i6 = 0;
                    while (true) {
                        i7 = hmbVar.a;
                        if (i6 < i7) {
                            bArr2 = gl7Var.a;
                            int i27 = (i6 * 4) + (i4 * i25);
                            i8 = (i7 * 4) + i27;
                            i9 = (i25 / i7) - 4;
                            i10 = i21;
                            iH = (short) (((bArr[i27 + 1] & 255) << 8) | (bArr[i27] & 255));
                            int i28 = i2;
                            iMin = Math.min(bArr[i27 + 2] & 255, 88);
                            iArr = o;
                            int i29 = iArr[iMin];
                            i11 = ((i4 * i24 * i7) + i6) * 2;
                            bArr2[i11] = (byte) (iH & 255);
                            bArr2[i11 + 1] = (byte) (iH >> 8);
                            int i30 = i6;
                            i12 = i29;
                            int i31 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = i16;
                                int i32 = iH;
                                iB = k5c.b(i16 & 7, i10, 1, i12) >> 3;
                                if ((i17 & 8) != 0) {
                                    iB = -iB;
                                }
                                iH = jya.h(i32 + iB, -32768, 32767);
                                i11 = (i7 * 2) + i11;
                                bArr2[i11] = (byte) (iH & 255);
                                bArr2[i11 + 1] = (byte) (iH >> 8);
                                iMin = jya.h(iMin + n[i17], 0, 88);
                                i12 = iArr[iMin];
                                i13 = i14 + 1;
                                i10 = 2;
                            }
                            i6 = i30 + 1;
                            i2 = i28;
                            i4 = i31;
                            i21 = 2;
                        }
                    }
                    i4++;
                    i21 = 2;
                    i2 = i2;
                }
                int i33 = i2;
                int i34 = i24 * i33 * 2 * hmbVar.a;
                gl7Var.F(0);
                gl7Var.E(i34);
                this.e -= i33 * i25;
                int i35 = gl7Var.c;
                ((cha) this.j).a(gl7Var, i35, 0);
                i5 = this.g + i35;
                this.g = i5;
                if (i5 / (hmbVar.a * 2) >= i23) {
                    e(i23);
                }
            }
            if (z && (i3 = this.g / (hmbVar.a * 2)) > 0) {
                e(i3);
            }
            return z;
        }
        while (true) {
            bArr = this.c;
            if (z) {
            }
            i2 = this.e / i25;
            if (i2 > 0) {
                i4 = 0;
                while (i4 < i2) {
                    i6 = 0;
                    while (true) {
                        i7 = hmbVar.a;
                        if (i6 < i7) {
                            bArr2 = gl7Var.a;
                            int i210 = (i6 * 4) + (i4 * i25);
                            i8 = (i7 * 4) + i210;
                            i9 = (i25 / i7) - 4;
                            i10 = i21;
                            iH = (short) (((bArr[i210 + 1] & 255) << 8) | (bArr[i210] & 255));
                            int i211 = i2;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = o;
                            int i212 = iArr[iMin];
                            i11 = ((i4 * i24 * i7) + i6) * 2;
                            bArr2[i11] = (byte) (iH & 255);
                            bArr2[i11 + 1] = (byte) (iH >> 8);
                            int i36 = i6;
                            i12 = i212;
                            int i37 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = i16;
                                int i38 = iH;
                                iB = k5c.b(i16 & 7, i10, 1, i12) >> 3;
                                if ((i17 & 8) != 0) {
                                    iB = -iB;
                                }
                                iH = jya.h(i38 + iB, -32768, 32767);
                                i11 = (i7 * 2) + i11;
                                bArr2[i11] = (byte) (iH & 255);
                                bArr2[i11 + 1] = (byte) (iH >> 8);
                                iMin = jya.h(iMin + n[i17], 0, 88);
                                i12 = iArr[iMin];
                                i13 = i14 + 1;
                                i10 = 2;
                            }
                            i6 = i36 + 1;
                            i2 = i211;
                            i4 = i37;
                            i21 = 2;
                        }
                    }
                    i4++;
                    i21 = 2;
                    i2 = i2;
                }
                int i39 = i2;
                int i310 = i24 * i39 * 2 * hmbVar.a;
                gl7Var.F(0);
                gl7Var.E(i310);
                this.e -= i39 * i25;
                int i311 = gl7Var.c;
                ((cha) this.j).a(gl7Var, i311, 0);
                i5 = this.g + i311;
                this.g = i5;
                if (i5 / (hmbVar.a * 2) >= i23) {
                    e(i23);
                }
            }
            if (z) {
                e(i3);
            }
            return z;
            this.e += i19;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x0150  */
    /* JADX WARN: Code duplicated, block: B:37:0x0154  */
    /* JADX WARN: Code duplicated, block: B:43:0x004b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0042 -> B:4:0x0026). Please report as a decompilation issue!!! */
    @Override // defpackage.dmb
    public boolean d(ei3 ei3Var, long j) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte[] bArr2;
        int i8;
        int i9;
        int i10;
        int iH;
        int iMin;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        byte b;
        int i14;
        int i15;
        int i16;
        int i17;
        int iB;
        int i18;
        int i19;
        hl7 hl7Var = (hl7) this.l;
        int i20 = this.g;
        hmb hmbVar = (hmb) this.k;
        int i21 = 2;
        int i22 = i20 / (hmbVar.a * 2);
        int i23 = this.d;
        int i24 = this.b;
        int iF = iya.f(i23 - i22, i24);
        int i25 = hmbVar.c;
        int i26 = iF * i25;
        boolean z = j == 0;
        while (true) {
            bArr = this.c;
            if (z && (i18 = this.e) < i26) {
                i19 = ei3Var.read(bArr, this.e, (int) Math.min(i26 - i18, j));
                if (i19 == -1) {
                    break;
                }
                this.e += i19;
                bArr = this.c;
                if (z) {
                }
            }
            i2 = this.e / i25;
            if (i2 > 0) {
                i4 = 0;
                while (i4 < i2) {
                    i6 = 0;
                    while (true) {
                        i7 = hmbVar.a;
                        if (i6 < i7) {
                            bArr2 = hl7Var.a;
                            int i27 = (i6 * 4) + (i4 * i25);
                            i8 = (i7 * 4) + i27;
                            i9 = (i25 / i7) - 4;
                            i10 = i21;
                            iH = (short) (((bArr[i27 + 1] & 255) << 8) | (bArr[i27] & 255));
                            int i28 = i2;
                            iMin = Math.min(bArr[i27 + 2] & 255, 88);
                            iArr = q;
                            int i29 = iArr[iMin];
                            i11 = ((i4 * i24 * i7) + i6) * 2;
                            bArr2[i11] = (byte) (iH & 255);
                            bArr2[i11 + 1] = (byte) (iH >> 8);
                            int i30 = i6;
                            i12 = i29;
                            int i31 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = i16;
                                int i32 = iH;
                                iB = k5c.b(i16 & 7, i10, 1, i12) >> 3;
                                if ((i17 & 8) != 0) {
                                    iB = -iB;
                                }
                                iH = iya.h(i32 + iB, -32768, 32767);
                                i11 = (i7 * 2) + i11;
                                bArr2[i11] = (byte) (iH & 255);
                                bArr2[i11 + 1] = (byte) (iH >> 8);
                                iMin = iya.h(iMin + p[i17], 0, 88);
                                i12 = iArr[iMin];
                                i13 = i14 + 1;
                                i10 = 2;
                            }
                            i6 = i30 + 1;
                            i2 = i28;
                            i4 = i31;
                            i21 = 2;
                        }
                    }
                    i4++;
                    i21 = 2;
                    i2 = i2;
                }
                int i33 = i2;
                int i34 = i24 * i33 * 2 * hmbVar.a;
                hl7Var.A(0);
                hl7Var.z(i34);
                this.e -= i33 * i25;
                int i35 = hl7Var.c;
                ((dha) this.j).d(i35, hl7Var);
                i5 = this.g + i35;
                this.g = i5;
                if (i5 / (hmbVar.a * 2) >= i23) {
                    e(i23);
                }
            }
            if (z && (i3 = this.g / (hmbVar.a * 2)) > 0) {
                e(i3);
            }
            return z;
        }
        while (true) {
            bArr = this.c;
            if (z) {
            }
            i2 = this.e / i25;
            if (i2 > 0) {
                i4 = 0;
                while (i4 < i2) {
                    i6 = 0;
                    while (true) {
                        i7 = hmbVar.a;
                        if (i6 < i7) {
                            bArr2 = hl7Var.a;
                            int i210 = (i6 * 4) + (i4 * i25);
                            i8 = (i7 * 4) + i210;
                            i9 = (i25 / i7) - 4;
                            i10 = i21;
                            iH = (short) (((bArr[i210 + 1] & 255) << 8) | (bArr[i210] & 255));
                            int i211 = i2;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = q;
                            int i212 = iArr[iMin];
                            i11 = ((i4 * i24 * i7) + i6) * 2;
                            bArr2[i11] = (byte) (iH & 255);
                            bArr2[i11 + 1] = (byte) (iH >> 8);
                            int i36 = i6;
                            i12 = i212;
                            int i37 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = i16;
                                int i38 = iH;
                                iB = k5c.b(i16 & 7, i10, 1, i12) >> 3;
                                if ((i17 & 8) != 0) {
                                    iB = -iB;
                                }
                                iH = iya.h(i38 + iB, -32768, 32767);
                                i11 = (i7 * 2) + i11;
                                bArr2[i11] = (byte) (iH & 255);
                                bArr2[i11 + 1] = (byte) (iH >> 8);
                                iMin = iya.h(iMin + p[i17], 0, 88);
                                i12 = iArr[iMin];
                                i13 = i14 + 1;
                                i10 = 2;
                            }
                            i6 = i36 + 1;
                            i2 = i211;
                            i4 = i37;
                            i21 = 2;
                        }
                    }
                    i4++;
                    i21 = 2;
                    i2 = i2;
                }
                int i39 = i2;
                int i310 = i24 * i39 * 2 * hmbVar.a;
                hl7Var.A(0);
                hl7Var.z(i310);
                this.e -= i39 * i25;
                int i311 = hl7Var.c;
                ((dha) this.j).d(i311, hl7Var);
                i5 = this.g + i311;
                this.g = i5;
                if (i5 / (hmbVar.a * 2) >= i23) {
                    e(i23);
                }
            }
            if (z) {
                e(i3);
            }
            return z;
            this.e += i19;
        }
    }

    public final void e(int i2) {
        int i3 = this.a;
        Object obj = this.j;
        Object obj2 = this.k;
        switch (i3) {
            case 0:
                long j = this.f;
                long j2 = this.f371h;
                hmb hmbVar = (hmb) obj2;
                long j3 = hmbVar.b;
                int i4 = jya.a;
                long jW = j + jya.W(j2, 1000000L, j3, RoundingMode.DOWN);
                int i5 = i2 * 2 * hmbVar.a;
                ((cha) obj).c(jW, 1, i5, this.g - i5, null);
                this.f371h += (long) i2;
                this.g -= i5;
                break;
            default:
                hmb hmbVar2 = (hmb) obj2;
                long jD = this.f + iya.D(this.f371h, 1000000L, hmbVar2.b);
                int i6 = i2 * 2 * hmbVar2.a;
                ((dha) obj).c(jD, 1, i6, this.g - i6, null);
                this.f371h += (long) i2;
                this.g -= i6;
                break;
        }
    }

    public bmb(fi3 fi3Var, cha chaVar, hmb hmbVar) throws io.bidmachine.media3.common.ParserException {
        this.f372i = fi3Var;
        this.j = chaVar;
        this.k = hmbVar;
        int i2 = hmbVar.b;
        int iMax = Math.max(1, i2 / 10);
        this.d = iMax;
        gl7 gl7Var = new gl7(hmbVar.e);
        gl7Var.m();
        int iM = gl7Var.m();
        this.b = iM;
        int i3 = hmbVar.a;
        int i4 = hmbVar.c;
        int i5 = (((i4 - (i3 * 4)) * 8) / (hmbVar.d * i3)) + 1;
        if (iM == i5) {
            int iF = jya.f(iMax, iM);
            this.c = new byte[iF * i4];
            this.l = new gl7(iM * 2 * i3 * iF);
            int i6 = ((i4 * i2) * 8) / iM;
            mx3 mx3Var = new mx3();
            mx3Var.m = rk6.p(MimeTypes.AUDIO_RAW);
            mx3Var.f3678h = i6;
            mx3Var.f3679i = i6;
            mx3Var.n = iMax * 2 * i3;
            mx3Var.C = i3;
            mx3Var.D = i2;
            mx3Var.E = 2;
            this.m = new b(mx3Var);
            return;
        }
        throw io.bidmachine.media3.common.ParserException.createForMalformedContainer("Expected frames per block: " + i5 + "; got: " + iM, null);
    }
}
