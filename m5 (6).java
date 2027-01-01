package com.explorestack.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.gha;
import defpackage.l2c;
import defpackage.l55;
import defpackage.te6;
import defpackage.wva;
import defpackage.zva;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m5 extends te6 {
    public final /* synthetic */ int e;

    public /* synthetic */ m5(int i2) {
        this.e = i2;
    }

    public static int N0(int i2, int i3, long j) {
        if (i3 == 0) {
            te6 te6Var = n5.a;
            if (i2 > -12) {
                return -1;
            }
            return i2;
        }
        if (i3 == 1) {
            return n5.e(i2, zva.c.e(j));
        }
        if (i3 == 2) {
            wva wvaVar = zva.c;
            return n5.f(i2, wvaVar.e(j), wvaVar.e(j + 1));
        }
        l2c.o();
        return 0;
    }

    public static int O0(long j, int i2, int i3, byte[] bArr) {
        if (i3 == 0) {
            te6 te6Var = n5.a;
            if (i2 > -12) {
                return -1;
            }
            return i2;
        }
        if (i3 == 1) {
            return n5.e(i2, zva.g(j, bArr));
        }
        if (i3 == 2) {
            return n5.f(i2, zva.g(j, bArr), zva.g(j + 1, bArr));
        }
        l2c.o();
        return 0;
    }

    @Override // defpackage.te6
    public final String X(int i2, int i3, byte[] bArr) throws InvalidProtocolBufferException {
        switch (this.e) {
            case 0:
                if ((i2 | i3 | ((bArr.length - i2) - i3)) < 0) {
                    gha.o("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)});
                    return null;
                }
                int i4 = i2 + i3;
                char[] cArr = new char[i3];
                int i5 = 0;
                while (i2 < i4) {
                    byte b = bArr[i2];
                    if (b < 0) {
                        break;
                    }
                    i2++;
                    cArr[i5] = (char) b;
                    i5++;
                }
                int i6 = i5;
                while (true) {
                    if (i2 >= i4) {
                        return new String(cArr, 0, i6);
                    }
                    int i7 = i2 + 1;
                    byte b2 = bArr[i2];
                    if (b2 >= 0) {
                        int i8 = i6 + 1;
                        cArr[i6] = (char) b2;
                        while (i7 < i4) {
                            byte b3 = bArr[i7];
                            if (b3 < 0) {
                                break;
                            }
                            i7++;
                            cArr[i8] = (char) b3;
                            i8++;
                        }
                        i6 = i8;
                        i2 = i7;
                    } else if (b2 < -32) {
                        if (i7 >= i4) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        i2 += 2;
                        l55.m(b2, bArr[i7], cArr, i6);
                        i6++;
                    } else if (b2 < -16) {
                        if (i7 >= i4 - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        int i9 = i2 + 2;
                        i2 += 3;
                        l55.n(b2, bArr[i7], bArr[i9], cArr, i6);
                        i6++;
                    } else {
                        if (i7 >= i4 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte b4 = bArr[i7];
                        int i10 = i2 + 3;
                        byte b5 = bArr[i2 + 2];
                        i2 += 4;
                        l55.l(b2, b4, b5, bArr[i10], cArr, i6);
                        i6 += 2;
                    }
                }
                break;
            default:
                if ((i2 | i3 | ((bArr.length - i2) - i3)) < 0) {
                    gha.o("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)});
                    return null;
                }
                int i11 = i2 + i3;
                char[] cArr2 = new char[i3];
                int i12 = 0;
                while (i2 < i11) {
                    byte bG = zva.g(i2, bArr);
                    if (bG < 0) {
                        break;
                    }
                    i2++;
                    cArr2[i12] = (char) bG;
                    i12++;
                }
                int i13 = i12;
                while (true) {
                    if (i2 >= i11) {
                        return new String(cArr2, 0, i13);
                    }
                    int i14 = i2 + 1;
                    byte bG2 = zva.g(i2, bArr);
                    if (bG2 >= 0) {
                        int i15 = i13 + 1;
                        cArr2[i13] = (char) bG2;
                        while (i14 < i11) {
                            byte bG3 = zva.g(i14, bArr);
                            if (bG3 < 0) {
                                break;
                            }
                            i14++;
                            cArr2[i15] = (char) bG3;
                            i15++;
                        }
                        i13 = i15;
                        i2 = i14;
                    } else if (bG2 < -32) {
                        if (i14 >= i11) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        i2 += 2;
                        l55.m(bG2, zva.g(i14, bArr), cArr2, i13);
                        i13++;
                    } else if (bG2 < -16) {
                        if (i14 >= i11 - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        int i16 = i2 + 2;
                        i2 += 3;
                        l55.n(bG2, zva.g(i14, bArr), zva.g(i16, bArr), cArr2, i13);
                        i13++;
                    } else {
                        if (i14 >= i11 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte bG4 = zva.g(i14, bArr);
                        int i17 = i2 + 3;
                        byte bG5 = zva.g(i2 + 2, bArr);
                        i2 += 4;
                        l55.l(bG2, bG4, bG5, zva.g(i17, bArr), cArr2, i13);
                        i13 += 2;
                    }
                }
                break;
        }
    }

    @Override // defpackage.te6
    public final String Z(ByteBuffer byteBuffer, int i2, int i3) throws InvalidProtocolBufferException {
        long j;
        byte bE;
        byte bE2;
        switch (this.e) {
            case 0:
                return te6.Y(byteBuffer, i2, i3);
            default:
                if ((i2 | i3 | ((byteBuffer.limit() - i2) - i3)) < 0) {
                    gha.o("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
                    return null;
                }
                long jK = zva.c.k(zva.g, byteBuffer) + ((long) i2);
                long j2 = ((long) i3) + jK;
                char[] cArr = new char[i3];
                int i4 = 0;
                while (true) {
                    j = 1;
                    if (jK >= j2 || (bE2 = zva.c.e(jK)) < 0) {
                        break;
                    }
                    jK++;
                    cArr[i4] = (char) bE2;
                    i4++;
                }
                int i5 = i4;
                while (true) {
                    if (jK >= j2) {
                        return new String(cArr, 0, i5);
                    }
                    long j3 = jK + j;
                    wva wvaVar = zva.c;
                    byte bE3 = wvaVar.e(jK);
                    if (bE3 >= 0) {
                        int i6 = i5 + 1;
                        cArr[i5] = (char) bE3;
                        while (j3 < j2 && (bE = zva.c.e(j3)) >= 0) {
                            j3 += j;
                            cArr[i6] = (char) bE;
                            i6++;
                        }
                        i5 = i6;
                        jK = j3;
                    } else if (bE3 < -32) {
                        if (j3 >= j2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        jK += 2;
                        l55.m(bE3, wvaVar.e(j3), cArr, i5);
                        i5++;
                    } else if (bE3 < -16) {
                        if (j3 >= j2 - j) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        long j4 = 2 + jK;
                        jK += 3;
                        l55.n(bE3, wvaVar.e(j3), wvaVar.e(j4), cArr, i5);
                        i5++;
                    } else {
                        if (j3 >= j2 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte bE4 = wvaVar.e(j3);
                        long j5 = jK + 3;
                        byte bE5 = wvaVar.e(2 + jK);
                        jK += 4;
                        l55.l(bE3, bE4, bE5, wvaVar.e(j5), cArr, i5);
                        i5 += 2;
                    }
                    j = 1;
                }
                break;
        }
    }

    @Override // defpackage.te6
    public final int e0(int i2, int i3, String str, byte[] bArr) {
        int i4;
        char cCharAt;
        long j;
        long j2;
        int i5;
        char cCharAt2;
        char c = 2048;
        char c2 = 57343;
        int i6 = 0;
        switch (this.e) {
            case 0:
                int length = str.length();
                int i7 = i3 + i2;
                int i8 = 0;
                while (i8 < length) {
                    int i9 = i8 + i2;
                    if (i9 >= i7 || (cCharAt = str.charAt(i8)) >= 128) {
                        break;
                    }
                    bArr[i9] = (byte) cCharAt;
                    i8++;
                }
                if (i8 == length) {
                    return i2 + length;
                }
                int i10 = i2 + i8;
                while (true) {
                    if (i8 >= length) {
                        return i10;
                    }
                    char cCharAt3 = str.charAt(i8);
                    if (cCharAt3 < 128 && i10 < i7) {
                        bArr[i10] = (byte) cCharAt3;
                        i10++;
                    } else if (cCharAt3 < 2048 && i10 <= i7 - 2) {
                        int i11 = i10 + 1;
                        bArr[i10] = (byte) ((cCharAt3 >>> 6) | 960);
                        i10 += 2;
                        bArr[i11] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i10 > i7 - 3) {
                            if (i10 > i7 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i4 = i8 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i4)))) {
                                    throw new Utf8$UnpairedSurrogateException(i8, length);
                                }
                                gha.f(cCharAt3, i10);
                                return 0;
                            }
                            int i12 = i8 + 1;
                            if (i12 != str.length()) {
                                char cCharAt4 = str.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i10] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                    bArr[i10 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i13 = i10 + 3;
                                    bArr[i10 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i10 += 4;
                                    bArr[i13] = (byte) ((codePoint & 63) | 128);
                                    i8 = i12;
                                } else {
                                    i8 = i12;
                                }
                            }
                            throw new Utf8$UnpairedSurrogateException(i8 - 1, length);
                        }
                        bArr[i10] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i14 = i10 + 2;
                        bArr[i10 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i10 += 3;
                        bArr[i14] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i8++;
                }
                break;
            default:
                long j3 = i2;
                long j4 = ((long) i3) + j3;
                int length2 = str.length();
                if (length2 > i3 || bArr.length - i3 < i2) {
                    gha.r(str.charAt(length2 - 1), i2 + i3);
                    return 0;
                }
                while (true) {
                    j = 1;
                    if (i6 >= length2 || (cCharAt2 = str.charAt(i6)) >= 128) {
                        break;
                    }
                    zva.l(bArr, j3, (byte) cCharAt2);
                    i6++;
                    j3 = 1 + j3;
                }
                if (i6 != length2) {
                    while (true) {
                        if (i6 >= length2) {
                            break;
                        }
                        char cCharAt5 = str.charAt(i6);
                        if (cCharAt5 < 128 && j3 < j4) {
                            zva.l(bArr, j3, (byte) cCharAt5);
                            j2 = j;
                            j3 += j;
                        } else if (cCharAt5 >= c || j3 > j4 - 2) {
                            j2 = j;
                            if ((cCharAt5 >= 55296 && c2 >= cCharAt5) || j3 > j4 - 3) {
                                int i15 = i6;
                                if (j3 > j4 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i15 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i5)))) {
                                        throw new Utf8$UnpairedSurrogateException(i15, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j3);
                                }
                                i6 = i15 + 1;
                                if (i6 != length2) {
                                    char cCharAt6 = str.charAt(i6);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        zva.l(bArr, j3, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        zva.l(bArr, j3 + j2, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j5 = j3 + 3;
                                        zva.l(bArr, j3 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j3 += 4;
                                        zva.l(bArr, j5, (byte) ((codePoint2 & 63) | 128));
                                    }
                                } else {
                                    i6 = i15;
                                }
                                throw new Utf8$UnpairedSurrogateException(i6 - 1, length2);
                            }
                            zva.l(bArr, j3, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j6 = j3 + 2;
                            zva.l(bArr, j3 + j2, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j3 += 3;
                            zva.l(bArr, j6, (byte) ((cCharAt5 & '?') | 128));
                            i6 = i6;
                        } else {
                            j2 = j;
                            long j7 = j3 + j2;
                            zva.l(bArr, j3, (byte) ((cCharAt5 >>> 6) | 960));
                            j3 += 2;
                            zva.l(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i6++;
                        c = 2048;
                        j = j2;
                        c2 = 57343;
                    }
                }
                return (int) j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:161:0x0208 A[DONT_INVERT, LOOP:4: B:161:0x0208->B:246:0x0208, LOOP_START, PHI: r1
      0x0208: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:159:0x0205, B:246:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:163:0x020c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x021a  */
    /* JADX WARN: Code duplicated, block: B:176:0x022c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x024a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0250  */
    /* JADX WARN: Code duplicated, block: B:192:0x0259  */
    /* JADX WARN: Code duplicated, block: B:194:0x025f  */
    /* JADX WARN: Code duplicated, block: B:225:? A[PHI: r1
      PHI (r1v1 int) = (r1v0 int), (r1v13 int), (r1v19 int), (r1v22 int) binds: [B:110:0x0177, B:153:0x01f9, B:134:0x01b6, B:119:0x0189] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x018c A[EDGE_INSN: B:230:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x018c A[EDGE_INSN: B:231:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x018c A[ADDED_TO_REGION, EDGE_INSN: B:235:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x018c A[EDGE_INSN: B:239:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x018c A[EDGE_INSN: B:240:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x018c A[EDGE_INSN: B:243:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x018c A[EDGE_INSN: B:244:0x018c->B:120:0x018c BREAK  A[LOOP:4: B:161:0x0208->B:246:0x0208], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (defpackage.zva.g(r13, r24) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r13 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        if (defpackage.zva.g(r13, r24) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b4, code lost:
    
        if (defpackage.zva.g(r13, r24) > (-65)) goto L18;
     */
    @Override // defpackage.te6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int r0(int r21, int r22, int r23, byte[] r24) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.m5.r0(int, int, int, byte[]):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r2.e(r4) > (-65)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r2.e(r4) > (-65)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
    
        if (r2.e(r4) > (-65)) goto L111;
     */
    @Override // defpackage.te6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int t0(int r21, int r22, int r23, java.nio.ByteBuffer r24) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.m5.t0(int, int, int, java.nio.ByteBuffer):int");
    }
}
