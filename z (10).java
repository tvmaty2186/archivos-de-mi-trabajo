package androidx.datastore.preferences.protobuf;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.bwa;
import defpackage.gha;
import defpackage.h45;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.rv;
import defpackage.yva;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends rv {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f224i;

    public /* synthetic */ z(int i2) {
        this.f224i = i2;
    }

    public static int w0(int i2, int i3, long j) {
        if (i3 == 0) {
            rv rvVar = a0.a;
            if (i2 > -12) {
                return -1;
            }
            return i2;
        }
        if (i3 == 1) {
            return a0.e(i2, bwa.c.e(j));
        }
        if (i3 == 2) {
            yva yvaVar = bwa.c;
            return a0.f(i2, yvaVar.e(j), yvaVar.e(j + 1));
        }
        l2c.o();
        return 0;
    }

    public static int x0(long j, int i2, int i3, byte[] bArr) {
        if (i3 == 0) {
            rv rvVar = a0.a;
            if (i2 > -12) {
                return -1;
            }
            return i2;
        }
        if (i3 == 1) {
            return a0.e(i2, bwa.g(j, bArr));
        }
        if (i3 == 2) {
            return a0.f(i2, bwa.g(j, bArr), bwa.g(j + 1, bArr));
        }
        l2c.o();
        return 0;
    }

    @Override // defpackage.rv
    public final int E(int i2, int i3, String str, byte[] bArr) {
        int i4;
        char cCharAt;
        long j;
        long j2;
        int i5;
        char cCharAt2;
        char c = 2048;
        char c2 = 57343;
        int i6 = 0;
        switch (this.f224i) {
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
                    bwa.k(bArr, j3, (byte) cCharAt2);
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
                            bwa.k(bArr, j3, (byte) cCharAt5);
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
                                        bwa.k(bArr, j3, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        bwa.k(bArr, j3 + j2, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j5 = j3 + 3;
                                        bwa.k(bArr, j3 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j3 += 4;
                                        bwa.k(bArr, j5, (byte) ((codePoint2 & 63) | 128));
                                    }
                                } else {
                                    i6 = i15;
                                }
                                throw new Utf8$UnpairedSurrogateException(i6 - 1, length2);
                            }
                            bwa.k(bArr, j3, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j6 = j3 + 2;
                            bwa.k(bArr, j3 + j2, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j3 += 3;
                            bwa.k(bArr, j6, (byte) ((cCharAt5 & '?') | 128));
                            i6 = i6;
                        } else {
                            j2 = j;
                            long j7 = j3 + j2;
                            bwa.k(bArr, j3, (byte) ((cCharAt5 >>> 6) | 960));
                            j3 += 2;
                            bwa.k(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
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

    /* JADX WARN: Code duplicated, block: B:172:0x0242  */
    /* JADX WARN: Code duplicated, block: B:177:0x024c A[DONT_INVERT, LOOP:6: B:177:0x024c->B:270:0x024c, LOOP_START, PHI: r1
      0x024c: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:175:0x0249, B:270:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x0251  */
    /* JADX WARN: Code duplicated, block: B:184:0x025d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x025f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0266  */
    /* JADX WARN: Code duplicated, block: B:193:0x0274  */
    /* JADX WARN: Code duplicated, block: B:195:0x027a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0296  */
    /* JADX WARN: Code duplicated, block: B:208:0x029c  */
    /* JADX WARN: Code duplicated, block: B:210:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:249:? A[PHI: r1
      PHI (r1v1 int) = (r1v0 int), (r1v13 int), (r1v19 int), (r1v22 int) binds: [B:125:0x01b9, B:169:0x023d, B:150:0x01fa, B:134:0x01cb] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x01ce A[EDGE_INSN: B:254:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01ce A[EDGE_INSN: B:255:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x01ce A[ADDED_TO_REGION, EDGE_INSN: B:256:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x01ce A[EDGE_INSN: B:264:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x01ce A[EDGE_INSN: B:265:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x01ce A[EDGE_INSN: B:266:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x01ce A[EDGE_INSN: B:267:0x01ce->B:135:0x01ce BREAK  A[LOOP:6: B:177:0x024c->B:270:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (defpackage.bwa.g(r13, r26) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r13 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        if (defpackage.bwa.g(r13, r26) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b4, code lost:
    
        if (defpackage.bwa.g(r13, r26) > (-65)) goto L18;
     */
    @Override // defpackage.rv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b0(int r23, int r24, int r25, byte[] r26) {
        /*
            Method dump skipped, instruction units count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.z.b0(int, int, int, byte[]):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r2.e(r4) > (-65)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r2.e(r4) > (-65)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
    
        if (r2.e(r4) > (-65)) goto L112;
     */
    @Override // defpackage.rv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d0(int r21, int r22, int r23, java.nio.ByteBuffer r24) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.z.d0(int, int, int, java.nio.ByteBuffer):int");
    }

    @Override // defpackage.rv
    public final String t(int i2, int i3, byte[] bArr) throws InvalidProtocolBufferException {
        switch (this.f224i) {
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
                        int i9 = i7;
                        while (i9 < i4) {
                            byte b3 = bArr[i9];
                            if (b3 < 0) {
                                break;
                            }
                            i9++;
                            cArr[i8] = (char) b3;
                            i8++;
                        }
                        i6 = i8;
                        i2 = i9;
                    } else if (b2 < -32) {
                        if (i7 >= i4) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        i2 += 2;
                        ki1.b(b2, bArr[i7], cArr, i6);
                        i6++;
                    } else if (b2 < -16) {
                        if (i7 >= i4 - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        int i10 = i2 + 2;
                        i2 += 3;
                        ki1.c(b2, bArr[i7], bArr[i10], cArr, i6);
                        i6++;
                    } else {
                        if (i7 >= i4 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte b4 = bArr[i7];
                        int i11 = i2 + 3;
                        byte b5 = bArr[i2 + 2];
                        i2 += 4;
                        ki1.a(b2, b4, b5, bArr[i11], cArr, i6);
                        i6 += 2;
                    }
                }
                break;
            default:
                Charset charset = h45.a;
                String str = new String(bArr, i2, i3, charset);
                if (str.indexOf(Utf8.REPLACEMENT_CODE_POINT) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i2, i3 + i2))) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                return str;
        }
    }

    @Override // defpackage.rv
    public final String v(ByteBuffer byteBuffer, int i2, int i3) throws InvalidProtocolBufferException {
        long j;
        byte bE;
        byte bE2;
        switch (this.f224i) {
            case 0:
                return rv.u(byteBuffer, i2, i3);
            default:
                if ((i2 | i3 | ((byteBuffer.limit() - i2) - i3)) < 0) {
                    gha.o("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
                    return null;
                }
                long jK = bwa.c.k(bwa.g, byteBuffer) + ((long) i2);
                long j2 = ((long) i3) + jK;
                char[] cArr = new char[i3];
                int i4 = 0;
                while (true) {
                    j = 1;
                    if (jK >= j2 || (bE2 = bwa.c.e(jK)) < 0) {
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
                    yva yvaVar = bwa.c;
                    byte bE3 = yvaVar.e(jK);
                    if (bE3 >= 0) {
                        int i6 = i5 + 1;
                        cArr[i5] = (char) bE3;
                        while (j3 < j2 && (bE = bwa.c.e(j3)) >= 0) {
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
                        ki1.b(bE3, yvaVar.e(j3), cArr, i5);
                        i5++;
                    } else if (bE3 < -16) {
                        if (j3 >= j2 - j) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        long j4 = 2 + jK;
                        jK += 3;
                        ki1.c(bE3, yvaVar.e(j3), yvaVar.e(j4), cArr, i5);
                        i5++;
                    } else {
                        if (j3 >= j2 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte bE4 = yvaVar.e(j3);
                        long j5 = jK + 3;
                        byte bE5 = yvaVar.e(2 + jK);
                        jK += 4;
                        ki1.a(bE3, bE4, bE5, yvaVar.e(j5), cArr, i5);
                        i5 += 2;
                    }
                    j = 1;
                }
                break;
        }
    }
}
