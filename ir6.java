package defpackage;

import com.applovin.impl.sdk.utils.JsonUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ir6 {
    public long[] a = e69.a;
    public int[] b = i05.a;
    public Object[] c = abc.e;
    public int d;
    public int e;
    public int f;

    public ir6() {
        c(e69.d(6));
    }

    public final int a(int i2) {
        int i3 = this.d;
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

    public final Object b(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (((long) i4) * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                    if (this.b[iNumberOfTrailingZeros] == i2) {
                        break loop0;
                    }
                    j3 &= j3 - 1;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void c(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, e69.c(i2)) : 0;
        this.d = iMax;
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
        this.f = e69.a(this.d) - this.e;
        this.b = new int[iMax];
        this.c = new Object[iMax];
    }

    public final void d(int i2, Object obj) {
        long j;
        long j2;
        int i3;
        int i4;
        long j3;
        int iA;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        int i5 = i2;
        int i6 = -862048943;
        int iHashCode = Integer.hashCode(i5) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = this.d;
        int i11 = i8 & i10;
        int i12 = 0;
        loop0: while (true) {
            long[] jArr2 = this.a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            int i15 = 1;
            int i16 = i12;
            int i17 = 0;
            long j4 = (((-i14) >> 63) & (jArr2[i13 + 1] << (64 - i14))) | (jArr2[i13] >>> i14);
            long j5 = i9;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
            while (true) {
                if (j7 != 0) {
                    iA = ((Long.numberOfTrailingZeros(j7) >> 3) + i11) & i10;
                    int i18 = i6;
                    if (this.b[iA] == i5) {
                        break loop0;
                    }
                    j7 &= j7 - 1;
                    i6 = i18;
                }
            }
            int i19 = i6;
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                int iA2 = a(i8);
                long j8 = 255;
                if (this.f != 0 || ((this.a[iA2 >> 3] >> ((iA2 & 7) << 3)) & 255) == 254) {
                    j = j5;
                    j2 = 255;
                    i3 = 1;
                    i4 = 0;
                    j3 = 128;
                    iA = iA2;
                } else {
                    int i20 = this.d;
                    if (i20 > 8) {
                        j3 = 128;
                        long j9 = this.e;
                        ipa ipaVar = jpa.b;
                        if (Long.compare((j9 * 32) ^ Long.MIN_VALUE, (((long) i20) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.a;
                            int i21 = this.d;
                            int[] iArr2 = this.b;
                            Object[] objArr2 = this.c;
                            int i22 = (i21 + 7) >> 3;
                            int i23 = 0;
                            while (i23 < i22) {
                                long j10 = jArr3[i23] & (-9187201950435737472L);
                                jArr3[i23] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i23++;
                                j8 = j8;
                                j5 = j5;
                            }
                            j = j5;
                            j2 = j8;
                            char c = 7;
                            int iZ = oz.z(jArr3);
                            int i24 = iZ - 1;
                            jArr3[i24] = (jArr3[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iZ] = jArr3[0];
                            int i25 = 0;
                            while (i25 != i21) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j11 = (jArr3[i26] >> i27) & j2;
                                if (j11 != 128 && j11 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr2[i25]) * i19;
                                    int i28 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i29 = i28 >>> 7;
                                    int iA3 = a(i29);
                                    int i30 = i29 & i21;
                                    char c2 = c;
                                    if (((iA3 - i30) & i21) / 8 == ((i25 - i30) & i21) / 8) {
                                        int i31 = i17;
                                        jArr3[i26] = (((long) (i28 & 127)) << i27) | (jArr3[i26] & (~(j2 << i27)));
                                        jArr3[jArr3.length - 1] = (jArr3[i31] & 72057594037927935L) | Long.MIN_VALUE;
                                        i25++;
                                        i15 = i15;
                                        c = c2;
                                        i17 = i31;
                                    } else {
                                        int i32 = i15;
                                        int i33 = i17;
                                        int i34 = iA3 >> 3;
                                        long j12 = jArr3[i34];
                                        int i35 = (iA3 & 7) << 3;
                                        if (((j12 >> i35) & j2) == 128) {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr3[i34] = ((~(j2 << i35)) & j12) | (((long) (i28 & 127)) << i35);
                                            jArr3[i26] = (jArr3[i26] & (~(j2 << i27))) | (128 << i27);
                                            iArr[iA3] = iArr[i25];
                                            iArr[i25] = i33;
                                            objArr[iA3] = objArr[i25];
                                            objArr[i25] = null;
                                        } else {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr3[i34] = (((long) (i28 & 127)) << i35) | ((~(j2 << i35)) & j12);
                                            int i36 = iArr[iA3];
                                            iArr[iA3] = iArr[i25];
                                            iArr[i25] = i36;
                                            Object obj2 = objArr[iA3];
                                            objArr[iA3] = objArr[i25];
                                            objArr[i25] = obj2;
                                            i25--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i33] & 72057594037927935L) | Long.MIN_VALUE;
                                        i25++;
                                        i15 = i32;
                                        c = c2;
                                        i17 = i33;
                                        iArr2 = iArr;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i25++;
                                }
                            }
                            i3 = i15;
                            i4 = i17;
                            this.f = e69.a(this.d) - this.e;
                        }
                        iA = a(i8);
                    } else {
                        j3 = 128;
                    }
                    j = j5;
                    j2 = 255;
                    i3 = 1;
                    i4 = 0;
                    int iB = e69.b(this.d);
                    long[] jArr4 = this.a;
                    int[] iArr3 = this.b;
                    Object[] objArr3 = this.c;
                    int i37 = this.d;
                    c(iB);
                    long[] jArr5 = this.a;
                    int[] iArr4 = this.b;
                    Object[] objArr4 = this.c;
                    int i38 = this.d;
                    int i39 = 0;
                    while (i39 < i37) {
                        if (((jArr4[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < j3) {
                            int i40 = iArr3[i39];
                            int iHashCode3 = Integer.hashCode(i40) * i19;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA4 = a(i41 >>> 7);
                            jArr = jArr5;
                            long j13 = i41 & 127;
                            int i42 = iA4 >> 3;
                            int i43 = (iA4 & 7) << 3;
                            long j14 = (jArr[i42] & (~(255 << i43))) | (j13 << i43);
                            jArr[i42] = j14;
                            jArr[(((iA4 - 7) & i38) + (i38 & 7)) >> 3] = j14;
                            iArr4[iA4] = i40;
                            objArr4[iA4] = objArr3[i39];
                        } else {
                            jArr = jArr5;
                        }
                        i39++;
                        jArr5 = jArr;
                    }
                    iA = a(i8);
                }
                this.e++;
                int i44 = this.f;
                long[] jArr6 = this.a;
                int i45 = iA >> 3;
                long j15 = jArr6[i45];
                int i46 = (iA & 7) << 3;
                this.f = i44 - (((j15 >> i46) & j2) == j3 ? i3 : i4);
                int i47 = this.d;
                long j16 = (j15 & (~(j2 << i46))) | (j << i46);
                jArr6[i45] = j16;
                jArr6[(((iA - 7) & i47) + (i47 & 7)) >> 3] = j16;
                break;
            }
            i12 = i16 + 8;
            i11 = (i11 + i12) & i10;
            i5 = i2;
            i6 = i19;
        }
        this.b[iA] = i2;
        this.c[iA] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [int] */
    public final boolean equals(Object obj) {
        long[] jArr;
        boolean z;
        int[] iArr;
        boolean z2;
        long[] jArr2;
        boolean z3;
        boolean z4;
        long j;
        long j2;
        int[] iArr2;
        int i2;
        boolean z5 = true;
        if (obj == this) {
            return true;
        }
        boolean z6 = false;
        if (!(obj instanceof ir6)) {
            return false;
        }
        ir6 ir6Var = (ir6) obj;
        if (ir6Var.e != this.e) {
            return false;
        }
        int[] iArr3 = this.b;
        Object[] objArr = this.c;
        long[] jArr3 = this.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return true;
        }
        int i3 = 0;
        loop0: while (true) {
            long j3 = jArr3[i3];
            char c = 7;
            long j4 = -9187201950435737472L;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                for (?? r15 = z6; r15 < i5; r15++) {
                    if ((j3 & 255) < 128) {
                        ?? r16 = (i3 << 3) + r15;
                        z3 = z5;
                        int i6 = iArr3[r16];
                        z4 = z6;
                        Object obj2 = objArr[r16];
                        if (obj2 == null) {
                            if (ir6Var.b(i6) != null) {
                                break loop0;
                            }
                            int iHashCode = Integer.hashCode(i6) * (-862048943);
                            int i7 = iHashCode ^ (iHashCode << 16);
                            int i8 = i7 & 127;
                            j2 = j4;
                            int i9 = ir6Var.d;
                            int i10 = (i7 >>> 7) & i9;
                            ?? r14 = z4;
                            while (true) {
                                long[] jArr4 = ir6Var.a;
                                int i11 = i10 >> 3;
                                jArr2 = jArr3;
                                int i12 = (i10 & 7) << 3;
                                long j5 = jArr4[i11] >>> i12;
                                long j6 = jArr4[i11 + 1] << (64 - i12);
                                iArr2 = iArr3;
                                int i13 = i10;
                                long j7 = j5 | (j6 & ((-i12) >> 63));
                                j = j3;
                                long j8 = (((long) i8) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j2;
                                while (true) {
                                    if (j9 != 0) {
                                        int iNumberOfTrailingZeros = (i13 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                                        if (ir6Var.b[iNumberOfTrailingZeros] == i6) {
                                            i2 = iNumberOfTrailingZeros;
                                            break;
                                        }
                                        j9 &= j9 - 1;
                                    }
                                }
                                if ((j7 & ((~j7) << 6) & j2) != 0) {
                                    i2 = -1;
                                    break;
                                }
                                int i14 = r14 + 8;
                                i10 = (i13 + i14) & i9;
                                iArr3 = iArr2;
                                jArr3 = jArr2;
                                j3 = j;
                                r14 = i14;
                            }
                            if (i2 < 0) {
                                break loop0;
                            }
                        } else {
                            jArr2 = jArr3;
                            j = j3;
                            j2 = j4;
                            iArr2 = iArr3;
                            if (!obj2.equals(ir6Var.b(i6))) {
                                return z4;
                            }
                        }
                    } else {
                        jArr2 = jArr3;
                        z3 = z5;
                        z4 = z6;
                        j = j3;
                        j2 = j4;
                        iArr2 = iArr3;
                    }
                    j3 = j >> i4;
                    c = c;
                    iArr3 = iArr2;
                    z5 = z3;
                    z6 = z4;
                    j4 = j2;
                    jArr3 = jArr2;
                    i4 = i4;
                }
                jArr = jArr3;
                z = z5;
                z2 = z6;
                int i15 = i4;
                iArr = iArr3;
                if (i5 != i15) {
                    return z;
                }
            } else {
                jArr = jArr3;
                z = z5;
                iArr = iArr3;
                z2 = z6;
            }
            if (i3 == length) {
                return z;
            }
            i3++;
            iArr3 = iArr;
            z5 = z;
            z6 = z2;
            jArr3 = jArr;
        }
        return z4;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i2 = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = (i2 << 3) + i4;
                        int i6 = iArr[i5];
                        Object obj = objArr[i5];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i6);
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return iHashCode;
                }
            }
            if (i2 == length) {
                return iHashCode;
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr[i6];
                            Object obj = objArr[i6];
                            sb.append(i7);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i3++;
                            if (i3 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
