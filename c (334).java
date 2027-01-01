package com.mbridge.msdk.thrid.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.dv9;
import defpackage.gha;
import defpackage.gx8;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k5c;
import defpackage.l2c;
import defpackage.y02;
import defpackage.zg0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    o a;
    long b;

    public c a(String str, int i2, int i3) {
        char cCharAt;
        if (str == null) {
            zg0.p("string == null");
            return null;
        }
        if (i2 < 0) {
            zg0.p(dv9.h("beginIndex < 0: ", i2));
            return null;
        }
        if (i3 < i2) {
            zg0.p(jl5.e(i3, i2, "endIndex < beginIndex: ", " < "));
            return null;
        }
        if (i3 > str.length()) {
            j2b.f(str.length(), js1.m(i3, "endIndex > string.length: ", " > "));
            return null;
        }
        while (i2 < i3) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 128) {
                o oVarB = b(1);
                byte[] bArr = oVarB.a;
                int i4 = oVarB.c - i2;
                int iMin = Math.min(i3, 8192 - i4);
                int i5 = i2 + 1;
                bArr[i2 + i4] = (byte) cCharAt2;
                while (true) {
                    i2 = i5;
                    if (i2 >= iMin || (cCharAt = str.charAt(i2)) >= 128) {
                        break;
                    }
                    i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) cCharAt;
                }
                int i6 = oVarB.c;
                int i7 = (i4 + i2) - i6;
                oVarB.c = i6 + i7;
                this.b += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    writeByte((cCharAt2 >> 6) | 192);
                    writeByte((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    writeByte((cCharAt2 >> '\f') | 224);
                    writeByte(((cCharAt2 >> 6) & 63) | 128);
                    writeByte((cCharAt2 & '?') | 128);
                } else {
                    int i8 = i2 + 1;
                    char cCharAt3 = i8 < i3 ? str.charAt(i8) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        writeByte(63);
                        i2 = i8;
                    } else {
                        int i9 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        writeByte((i9 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        writeByte(((i9 >> 12) & 63) | 128);
                        writeByte(((i9 >> 6) & 63) | 128);
                        writeByte((i9 & 63) | 128);
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
        return this;
    }

    public o b(int i2) {
        if (i2 < 1 || i2 > 8192) {
            gx8.c();
            return null;
        }
        o oVar = this.a;
        if (oVar != null) {
            o oVar2 = oVar.g;
            return (oVar2.c + i2 > 8192 || !oVar2.e) ? oVar2.a(p.a()) : oVar2;
        }
        o oVarA = p.a();
        this.a = oVarA;
        oVarA.g = oVarA;
        oVarA.f = oVarA;
        return oVarA;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte[] c(long j) throws EOFException {
        u.a(this.b, 0L, j);
        if (j > 2147483647L) {
            zg0.p(y02.i(j, "byteCount > Integer.MAX_VALUE: "));
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String d(long j) throws EOFException {
        if (j < 0) {
            zg0.p(y02.i(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return h(jA);
        }
        if (j2 < size() && f(j2 - 1) == 13 && f(j2) == 10) {
            return h(j2);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, size()));
        zg0.m(Math.min(size(), j), cVar.o().g());
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c writeShort(int i2) {
        o oVarB = b(2);
        byte[] bArr = oVarB.a;
        int i3 = oVarB.c;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i2 & 255);
        oVarB.c = i3 + 2;
        this.b += 2;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.b;
        if (j != cVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i2 = oVar.b;
        int i3 = oVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(oVar.c - i2, oVar2.c - i3);
            int i4 = 0;
            while (i4 < jMin) {
                int i5 = i2 + 1;
                int i6 = i3 + 1;
                if (oVar.a[i2] != oVar2.a[i3]) {
                    return false;
                }
                i4++;
                i2 = i5;
                i3 = i6;
            }
            if (i2 == oVar.c) {
                oVar = oVar.f;
                i2 = oVar.b;
            }
            if (i3 == oVar2.c) {
                oVar2 = oVar2.f;
                i3 = oVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public c f(int i2) {
        if (i2 < 128) {
            writeByte(i2);
            return this;
        }
        if (i2 < 2048) {
            writeByte((i2 >> 6) | 192);
            writeByte((i2 & 63) | 128);
            return this;
        }
        if (i2 < 65536) {
            if (i2 >= 55296 && i2 <= 57343) {
                writeByte(63);
                return this;
            }
            writeByte((i2 >> 12) | 224);
            writeByte(((i2 >> 6) & 63) | 128);
            writeByte((i2 & 63) | 128);
            return this;
        }
        if (i2 > 1114111) {
            l2c.h(Integer.toHexString(i2), "Unexpected code point: ");
            return null;
        }
        writeByte((i2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
        writeByte(((i2 >> 12) & 63) | 128);
        writeByte(((i2 >> 6) & 63) | 128);
        writeByte((i2 & 63) | 128);
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short g() {
        return u.a(readShort());
    }

    public String h(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (f(j2) == 13) {
                String strG = g(j2);
                skip(2L);
                return strG;
            }
        }
        String strG2 = g(j);
        skip(1L);
        return strG2;
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = oVar.c;
            for (int i4 = oVar.b; i4 < i3; i4++) {
                i2 = (i2 * 31) + oVar.a[i4];
            }
            oVar = oVar.f;
        } while (oVar != this.a);
        return i2;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long i() {
        int i2;
        if (this.b == 0) {
            j2b.h("size == 0");
            return 0L;
        }
        int i3 = 0;
        boolean z = false;
        long j = 0;
        do {
            o oVar = this.a;
            byte[] bArr = oVar.a;
            int i4 = oVar.b;
            int i5 = oVar.c;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b >= 48 && b <= 57) {
                    i2 = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i2 = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i3 != 0) {
                            z = true;
                            break;
                        }
                        j2b.p(Integer.toHexString(b), "Expected leading [0-9a-fA-F] character but was 0x");
                        return 0L;
                    }
                    i2 = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    j2b.p(new c().a(j).writeByte((int) b).p(), "Number too large: ");
                    return 0L;
                }
                j = (j << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i3;
        return j;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public InputStream j() {
        return new a();
    }

    public final void k() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            zg0.o(e);
        }
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        o oVarC = this.a.c();
        cVar.a = oVarC;
        oVarC.g = oVarC;
        oVarC.f = oVarC;
        for (o oVar = this.a.f; oVar != this.a; oVar = oVar.f) {
            cVar.a.g.a(oVar.c());
        }
        cVar.b = this.b;
        return cVar;
    }

    public final long m() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.a.g;
        int i2 = oVar.c;
        return (i2 >= 8192 || !oVar.e) ? j : j - ((long) (i2 - oVar.b));
    }

    public byte[] n() {
        try {
            return c(this.b);
        } catch (EOFException e) {
            zg0.o(e);
            return null;
        }
    }

    public f o() {
        return new f(n());
    }

    public String p() {
        try {
            return a(this.b, u.a);
        } catch (EOFException e) {
            zg0.o(e);
            return null;
        }
    }

    public final f q() {
        long j = this.b;
        if (j <= 2147483647L) {
            return a((int) j);
        }
        gha.h(this.b, "size > Integer.MAX_VALUE: ");
        return null;
    }

    public int read(byte[] bArr, int i2, int i3) {
        u.a(bArr.length, i2, i3);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(i3, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i2, iMin);
        int i4 = oVar.b + iMin;
        oVar.b = i4;
        this.b -= (long) iMin;
        if (i4 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte readByte() {
        long j = this.b;
        if (j == 0) {
            j2b.h("size == 0");
            return (byte) 0;
        }
        o oVar = this.a;
        int i2 = oVar.b;
        int i3 = oVar.c;
        int i4 = i2 + 1;
        byte b = oVar.a[i2];
        this.b = j - 1;
        if (i4 != i3) {
            oVar.b = i4;
            return b;
        }
        this.a = oVar.b();
        p.a(oVar);
        return b;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void readFully(byte[] bArr) throws EOFException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int i3 = read(bArr, i2, bArr.length - i2);
            if (i3 == -1) {
                zg0.g();
                return;
            }
            i2 += i3;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int readInt() {
        long j = this.b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        o oVar = this.a;
        int i2 = oVar.b;
        int i3 = oVar.c;
        if (i3 - i2 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = oVar.a;
        int i4 = i2 + 3;
        int i5 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        int i6 = i2 + 4;
        int i7 = (bArr[i4] & 255) | i5;
        this.b = j - 4;
        if (i6 != i3) {
            oVar.b = i6;
            return i7;
        }
        this.a = oVar.b();
        p.a(oVar);
        return i7;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short readShort() {
        long j = this.b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        o oVar = this.a;
        int i2 = oVar.b;
        int i3 = oVar.c;
        if (i3 - i2 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = oVar.a;
        int i4 = i2 + 1;
        int i5 = (bArr[i2] & 255) << 8;
        int i6 = i2 + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.b = j - 2;
        if (i6 == i3) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i6;
        }
        return (short) i7;
    }

    public final long size() {
        return this.b;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void skip(long j) throws EOFException {
        while (j > 0) {
            o oVar = this.a;
            if (oVar == null) {
                zg0.g();
                return;
            }
            int iMin = (int) Math.min(j, oVar.c - oVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            o oVar2 = this.a;
            int i2 = oVar2.b + iMin;
            oVar2.b = i2;
            if (i2 == oVar2.c) {
                this.a = oVar2.b();
                p.a(oVar2);
            }
        }
    }

    public String toString() {
        return q().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            zg0.p("source == null");
            return 0;
        }
        int iRemaining = byteBuffer.remaining();
        int i2 = iRemaining;
        while (i2 > 0) {
            o oVarB = b(1);
            int iMin = Math.min(i2, 8192 - oVarB.c);
            byteBuffer.get(oVarB.a, oVarB.c, iMin);
            i2 -= iMin;
            oVarB.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    public String g(long j) throws EOFException {
        return a(j, u.a);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.b, 2147483647L);
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.b > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            return c.this.read(bArr, i2, i3);
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.mbridge.msdk.thrid.okio.d, com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() {
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String c() throws EOFException {
        return d(Long.MAX_VALUE);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c writeByte(int i2) {
        o oVarB = b(1);
        byte[] bArr = oVarB.a;
        int i3 = oVarB.c;
        oVarB.c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.b++;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int e() {
        return u.a(readInt());
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void e(long j) throws EOFException {
        if (this.b >= j) {
            return;
        }
        zg0.g();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a(String str) {
        return a(str, 0, str.length());
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public f b(long j) throws EOFException {
        return new f(c(j));
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j) {
        if (cVar == null) {
            zg0.p("sink == null");
            return 0L;
        }
        if (j >= 0) {
            long j2 = this.b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.a(this, j);
            return j;
        }
        zg0.p(y02.i(j, "byteCount < 0: "));
        return 0L;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, iMin);
        int i2 = oVar.b + iMin;
        oVar.b = i2;
        this.b -= (long) iMin;
        if (i2 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return t.d;
    }

    public final byte f(long j) {
        u.a(this.b, j, 1L);
        long j2 = this.b;
        long j3 = j2 - j;
        o oVar = this.a;
        if (j3 > j) {
            long j4 = j;
            while (true) {
                int i2 = oVar.c;
                int i3 = oVar.b;
                long j5 = i2 - i3;
                if (j4 < j5) {
                    return oVar.a[i3 + ((int) j4)];
                }
                j4 -= j5;
                oVar = oVar.f;
            }
        } else {
            long j6 = j - j2;
            o oVar2 = oVar.g;
            while (true) {
                int i4 = oVar2.c;
                int i5 = oVar2.b;
                j6 += (long) (i4 - i5);
                if (j6 >= 0) {
                    return oVar2.a[i5 + ((int) j6)];
                }
                oVar2 = oVar2.g;
            }
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean f() {
        return this.b == 0;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c writeInt(int i2) {
        o oVarB = b(4);
        byte[] bArr = oVarB.a;
        int i3 = oVarB.c;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        oVarB.c = i3 + 4;
        this.b += 4;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public c a(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o oVarB = b(iNumberOfTrailingZeros);
        byte[] bArr = oVarB.a;
        int i2 = oVarB.c;
        for (int i3 = (i2 + iNumberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = c[(int) (15 & j)];
            j >>>= 4;
        }
        oVarB.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    public final c a(c cVar, long j, long j2) {
        if (cVar != null) {
            long j3 = j;
            u.a(this.b, j3, j2);
            if (j2 != 0) {
                cVar.b += j2;
                o oVar = this.a;
                while (true) {
                    long j4 = oVar.c - oVar.b;
                    if (j3 < j4) {
                        break;
                    }
                    j3 -= j4;
                    oVar = oVar.f;
                }
                o oVar2 = oVar;
                long j5 = j2;
                while (j5 > 0) {
                    o oVarC = oVar2.c();
                    int i2 = (int) (((long) oVarC.b) + j3);
                    oVarC.b = i2;
                    oVarC.c = Math.min(i2 + ((int) j5), oVarC.c);
                    o oVar3 = cVar.a;
                    if (oVar3 == null) {
                        oVarC.g = oVarC;
                        oVarC.f = oVarC;
                        cVar.a = oVarC;
                    } else {
                        oVar3.g.a(oVarC);
                    }
                    j5 -= (long) (oVarC.c - oVarC.b);
                    oVar2 = oVar2.f;
                    j3 = 0;
                }
            }
            return this;
        }
        zg0.p("out == null");
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String a(Charset charset) {
        try {
            return a(this.b, charset);
        } catch (EOFException e) {
            zg0.o(e);
            return null;
        }
    }

    public String a(long j, Charset charset) throws EOFException {
        u.a(this.b, 0L, j);
        if (charset == null) {
            zg0.p("charset == null");
            return null;
        }
        if (j > 2147483647L) {
            zg0.p(y02.i(j, "byteCount > Integer.MAX_VALUE: "));
            return null;
        }
        if (j == 0) {
            return "";
        }
        o oVar = this.a;
        int i2 = oVar.b;
        if (((long) i2) + j > oVar.c) {
            return new String(c(j), charset);
        }
        String str = new String(oVar.a, i2, (int) j, charset);
        int i3 = (int) (((long) oVar.b) + j);
        oVar.b = i3;
        this.b -= j;
        if (i3 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    public c a(f fVar) {
        if (fVar != null) {
            fVar.a(this);
            return this;
        }
        zg0.p("byteString == null");
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okio.e, com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this;
    }

    public c a(String str, int i2, int i3, Charset charset) {
        if (str == null) {
            zg0.p("string == null");
            return null;
        }
        if (i2 < 0) {
            throw new IllegalAccessError(dv9.h("beginIndex < 0: ", i2));
        }
        if (i3 >= i2) {
            if (i3 > str.length()) {
                j2b.f(str.length(), js1.m(i3, "endIndex > string.length: ", " > "));
                return null;
            }
            if (charset != null) {
                if (charset.equals(u.a)) {
                    return a(str, i2, i3);
                }
                byte[] bytes = str.substring(i2, i3).getBytes(charset);
                return write(bytes, 0, bytes.length);
            }
            zg0.p("charset == null");
            return null;
        }
        zg0.p(jl5.e(i3, i2, "endIndex < beginIndex: ", " < "));
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        zg0.p("source == null");
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c write(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            long j = i3;
            u.a(bArr.length, i2, j);
            int i4 = i3 + i2;
            while (i2 < i4) {
                o oVarB = b(1);
                int iMin = Math.min(i4 - i2, 8192 - oVarB.c);
                System.arraycopy(bArr, i2, oVarB.a, oVarB.c, iMin);
                i2 += iMin;
                oVarB.c += iMin;
            }
            this.b += j;
            return this;
        }
        zg0.p("source == null");
        return null;
    }

    public long a(s sVar) throws IOException {
        long j = 0;
        if (sVar == null) {
            zg0.p("source == null");
            return 0L;
        }
        while (true) {
            long jB = sVar.b(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jB == -1) {
                return j;
            }
            j += jB;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c cVar, long j) {
        if (cVar == null) {
            zg0.p("source == null");
            return;
        }
        if (cVar != this) {
            u.a(cVar.b, 0L, j);
            while (j > 0) {
                o oVar = cVar.a;
                if (j < oVar.c - oVar.b) {
                    o oVar2 = this.a;
                    o oVar3 = oVar2 != null ? oVar2.g : null;
                    if (oVar3 != null && oVar3.e) {
                        if ((((long) oVar3.c) + j) - ((long) (oVar3.d ? 0 : oVar3.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            oVar.a(oVar3, (int) j);
                            cVar.b -= j;
                            this.b += j;
                            return;
                        }
                    }
                    cVar.a = oVar.a((int) j);
                }
                o oVar4 = cVar.a;
                long j2 = oVar4.c - oVar4.b;
                cVar.a = oVar4.b();
                o oVar5 = this.a;
                if (oVar5 == null) {
                    this.a = oVar4;
                    oVar4.g = oVar4;
                    oVar4.f = oVar4;
                } else {
                    oVar5.g.a(oVar4).a();
                }
                cVar.b -= j2;
                this.b += j2;
                j -= j2;
            }
            return;
        }
        zg0.p("source == this");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long a(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    public long a(byte b, long j, long j2) {
        o oVar;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (j3 >= 0 && j4 >= j3) {
            long j6 = this.b;
            if (j4 > j6) {
                j4 = j6;
            }
            if (j3 == j4 || (oVar = this.a) == null) {
                return -1L;
            }
            if (j6 - j3 < j3) {
                while (j6 > j3) {
                    oVar = oVar.g;
                    j6 -= (long) (oVar.c - oVar.b);
                }
            } else {
                while (true) {
                    long j7 = ((long) (oVar.c - oVar.b)) + j5;
                    if (j7 >= j3) {
                        break;
                    }
                    oVar = oVar.f;
                    j5 = j7;
                }
                j6 = j5;
            }
            while (j6 < j4) {
                byte[] bArr = oVar.a;
                int iMin = (int) Math.min(oVar.c, (((long) oVar.b) + j4) - j6);
                for (int i2 = (int) ((((long) oVar.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b) {
                        return ((long) (i2 - oVar.b)) + j6;
                    }
                }
                j6 += (long) (oVar.c - oVar.b);
                oVar = oVar.f;
                j3 = j6;
            }
            return -1L;
        }
        StringBuilder sbR = ij6.r(this.b, "size=", " fromIndex=");
        sbR.append(j3);
        zg0.p(k5c.i(j4, " toIndex=", sbR));
        return 0L;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean a(long j, f fVar) {
        return a(j, fVar, 0, fVar.j());
    }

    public boolean a(long j, f fVar, int i2, int i3) {
        if (j < 0 || i2 < 0 || i3 < 0 || this.b - j < i3 || fVar.j() - i2 < i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (f(((long) i4) + j) != fVar.a(i2 + i4)) {
                return false;
            }
        }
        return true;
    }

    public final f a(int i2) {
        if (i2 == 0) {
            return f.e;
        }
        return new q(this, i2);
    }
}
