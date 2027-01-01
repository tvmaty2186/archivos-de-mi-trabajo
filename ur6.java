package defpackage;

import androidx.collection.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ur6 extends b {
    public int e;

    public ur6(int i2) {
        this.a = e69.a;
        this.b = abc.e;
        if (i2 >= 0) {
            h(e69.d(i2));
        } else {
            zg0.p("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean d(Object obj) {
        int i2 = this.d;
        this.b[f(obj)] = obj;
        return this.d != i2;
    }

    public final void e() {
        this.d = 0;
        long[] jArr = this.a;
        if (jArr != e69.a) {
            lz.p(jArr);
            long[] jArr2 = this.a;
            int i2 = this.c;
            int i3 = i2 >> 3;
            long j = 255 << ((i2 & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j)) | j;
        }
        lz.m(0, this.c, null, this.b);
        this.e = e69.a(this.c) - this.d;
    }

    public final int f(Object obj) {
        long j;
        long j2;
        long j3;
        long[] jArr;
        Object[] objArr;
        int i2 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.c;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr2 = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
            long j5 = i5;
            int i11 = i5;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j7 != 0) {
                    int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                    int i12 = i2;
                    if (Intrinsics.b(this.b[iNumberOfTrailingZeros], obj)) {
                        return iNumberOfTrailingZeros;
                    }
                    j7 &= j7 - 1;
                    i2 = i12;
                }
            }
            int i13 = i2;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iG = g(i4);
                long j8 = 255;
                if (this.e != 0 || ((this.a[iG >> 3] >> ((iG & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                } else {
                    int i14 = this.c;
                    if (i14 > 8) {
                        int i15 = 8;
                        long j9 = this.d;
                        ipa ipaVar = jpa.b;
                        if (Long.compare((j9 * 32) ^ Long.MIN_VALUE, (((long) i14) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.a;
                            int i16 = this.c;
                            Object[] objArr2 = this.b;
                            int i17 = (i16 + 7) >> 3;
                            int i18 = 0;
                            j3 = 128;
                            while (i18 < i17) {
                                long j10 = j8;
                                long j11 = jArr3[i18] & (-9187201950435737472L);
                                jArr3[i18] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
                                i18++;
                                i15 = i15;
                                j5 = j5;
                                j8 = j10;
                            }
                            j = j8;
                            j2 = j5;
                            int i19 = i15;
                            int iZ = oz.z(jArr3);
                            int i20 = iZ - 1;
                            long j12 = 72057594037927935L;
                            jArr3[i20] = (jArr3[i20] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iZ] = jArr3[0];
                            int i21 = 0;
                            while (i21 != i16) {
                                int i22 = i21 >> 3;
                                int i23 = (i21 & 7) << 3;
                                long j13 = (jArr3[i22] >> i23) & j;
                                if (j13 != 128 && j13 == 254) {
                                    Object obj2 = objArr2[i21];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i13;
                                    int i24 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i25 = i24 >>> 7;
                                    int iG2 = g(i25);
                                    int i26 = i25 & i16;
                                    if (((iG2 - i26) & i16) / i19 == ((i21 - i26) & i16) / i19) {
                                        long j14 = j12;
                                        jArr3[i22] = (((long) (i24 & 127)) << i23) | ((~(j << i23)) & jArr3[i22]);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j14) | Long.MIN_VALUE;
                                        i21++;
                                        j12 = j14;
                                    } else {
                                        long j15 = j12;
                                        int i27 = iG2 >> 3;
                                        long j16 = jArr3[i27];
                                        int i28 = (iG2 & 7) << 3;
                                        if (((j16 >> i28) & j) == 128) {
                                            objArr = objArr2;
                                            jArr3[i27] = ((~(j << i28)) & j16) | (((long) (i24 & 127)) << i28);
                                            jArr3[i22] = (jArr3[i22] & (~(j << i23))) | (128 << i23);
                                            objArr[iG2] = objArr[i21];
                                            objArr[i21] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i27] = (((long) (i24 & 127)) << i28) | ((~(j << i28)) & j16);
                                            Object obj3 = objArr[iG2];
                                            objArr[iG2] = objArr[i21];
                                            objArr[i21] = obj3;
                                            i21--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j15) | Long.MIN_VALUE;
                                        i21++;
                                        j12 = j15;
                                        i19 = i19;
                                        i16 = i16;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i21++;
                                }
                            }
                            this.e = e69.a(this.c) - this.d;
                        }
                        iG = g(i4);
                    }
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                    int iB = e69.b(this.c);
                    long[] jArr4 = this.a;
                    Object[] objArr3 = this.b;
                    int i29 = this.c;
                    h(iB);
                    long[] jArr5 = this.a;
                    Object[] objArr4 = this.b;
                    int i30 = this.c;
                    int i31 = 0;
                    while (i31 < i29) {
                        if (((jArr4[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i31];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i13;
                            int i32 = iHashCode3 ^ (iHashCode3 << 16);
                            int iG3 = g(i32 >>> 7);
                            long j17 = i32 & 127;
                            int i33 = iG3 >> 3;
                            int i34 = (iG3 & 7) << 3;
                            jArr = jArr5;
                            long j18 = (jArr5[i33] & (~(255 << i34))) | (j17 << i34);
                            jArr[i33] = j18;
                            jArr[(((iG3 - 7) & i30) + (i30 & 7)) >> 3] = j18;
                            objArr4[iG3] = obj4;
                        } else {
                            jArr = jArr5;
                        }
                        i31++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iG = g(i4);
                }
                this.d++;
                int i35 = this.e;
                long[] jArr6 = this.a;
                int i36 = iG >> 3;
                long j19 = jArr6[i36];
                int i37 = (iG & 7) << 3;
                this.e = i35 - (((j19 >> i37) & j) == j3 ? 1 : 0);
                int i38 = this.c;
                long j20 = (j19 & (~(j << i37))) | (j2 << i37);
                jArr6[i36] = j20;
                jArr6[(((iG - 7) & i38) + (i38 & 7)) >> 3] = j20;
                return iG;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = i13;
        }
    }

    public final int g(int i2) {
        int i3 = this.c;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i4 + (Long.numberOfTrailingZeros(j2) >> 3)) & i3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final void h(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, e69.c(i2)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = e69.a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            lz.p(jArr);
        }
        this.a = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.e = e69.a(this.c) - this.d;
        this.b = iMax == 0 ? abc.e : new Object[iMax];
    }

    public final void i(b bVar) {
        bVar.getClass();
        Object[] objArr = bVar.b;
        long[] jArr = bVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i2 << 3) + i4];
                        this.b[f(obj)] = obj;
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final boolean j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.c;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                    if (Intrinsics.b(this.b[iNumberOfTrailingZeros], obj)) {
                        break loop0;
                    }
                    j3 &= j3 - 1;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            k(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final void k(int i2) {
        this.d--;
        long[] jArr = this.a;
        int i3 = this.c;
        int i4 = i2 >> 3;
        int i5 = (i2 & 7) << 3;
        long j = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j;
        jArr[(((i2 - 7) & i3) + (i3 & 7)) >> 3] = j;
        this.b[i2] = null;
    }

    public /* synthetic */ ur6() {
        this(6);
    }
}
