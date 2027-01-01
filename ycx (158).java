package com.bytedance.sdk.component.zb.ycx.zb;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.gha;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.l2c;
import defpackage.zg0;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ycx implements sya, zb, Cloneable, ByteChannel {
    private static final byte[] sya = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    lud ycx;
    long zb;

    /* JADX INFO: renamed from: dj, reason: merged with bridge method [inline-methods] */
    public ycx clone() {
        ycx ycxVar = new ycx();
        if (this.zb == 0) {
            return ycxVar;
        }
        lud ludVarYcx = this.ycx.ycx();
        ycxVar.ycx = ludVarYcx;
        ludVarYcx.ul = ludVarYcx;
        ludVarYcx.lt = ludVarYcx;
        lud ludVar = this.ycx;
        while (true) {
            ludVar = ludVar.lt;
            if (ludVar == this.ycx) {
                ycxVar.zb = this.zb;
                return ycxVar;
            }
            ycxVar.ycx.ul.ycx(ludVar.ycx());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ycx)) {
            return false;
        }
        ycx ycxVar = (ycx) obj;
        long j = this.zb;
        if (j != ycxVar.zb) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        lud ludVar = this.ycx;
        lud ludVar2 = ycxVar.ycx;
        int i2 = ludVar.zb;
        int i3 = ludVar2.zb;
        while (j2 < this.zb) {
            long jMin = Math.min(ludVar.sya - i2, ludVar2.sya - i3);
            int i4 = 0;
            while (i4 < jMin) {
                int i5 = i2 + 1;
                int i6 = i3 + 1;
                if (ludVar.ycx[i2] != ludVar2.ycx[i3]) {
                    return false;
                }
                i4++;
                i2 = i5;
                i3 = i6;
            }
            if (i2 == ludVar.sya) {
                ludVar = ludVar.lt;
                i2 = ludVar.zb;
            }
            if (i3 == ludVar2.sya) {
                ludVar2 = ludVar2.lt;
                i3 = ludVar2.zb;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        lud ludVar = this.ycx;
        if (ludVar == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = ludVar.sya;
            for (int i4 = ludVar.zb; i4 < i3; i4++) {
                i2 = (i2 * 31) + ludVar.ycx[i4];
            }
            ludVar = ludVar.lt;
        } while (ludVar != this.ycx);
        return i2;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final dj lud() {
        long j = this.zb;
        if (j <= 2147483647L) {
            return dj((int) j);
        }
        gha.h(this.zb, "size > Integer.MAX_VALUE: ");
        return null;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        lud ludVar = this.ycx;
        if (ludVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), ludVar.sya - ludVar.zb);
        byteBuffer.put(ludVar.ycx, ludVar.zb, iMin);
        int i2 = ludVar.zb + iMin;
        ludVar.zb = i2;
        this.zb -= (long) iMin;
        if (i2 == ludVar.sya) {
            this.ycx = ludVar.zb();
            lt.ycx(ludVar);
        }
        return iMin;
    }

    public lud sya(int i2) {
        if (i2 <= 0 || i2 > 8192) {
            gx8.c();
            return null;
        }
        lud ludVar = this.ycx;
        if (ludVar != null) {
            lud ludVar2 = ludVar.ul;
            return (ludVar2.sya + i2 > 8192 || !ludVar2.lud) ? ludVar2.ycx(lt.ycx()) : ludVar2;
        }
        lud ludVarYcx = lt.ycx();
        this.ycx = ludVarYcx;
        ludVarYcx.ul = ludVarYcx;
        ludVarYcx.lt = ludVarYcx;
        return ludVarYcx;
    }

    public String toString() {
        return lud().toString();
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
            lud ludVarSya = sya(1);
            int iMin = Math.min(i2, 8192 - ludVarSya.sya);
            byteBuffer.get(ludVarSya.ycx, ludVarSya.sya, iMin);
            i2 -= iMin;
            ludVarSya.sya += iMin;
        }
        this.zb += (long) iRemaining;
        return iRemaining;
    }

    public ycx ycx(String str, int i2, int i3) {
        char cCharAt;
        if (str == null) {
            zg0.p("string == null");
            return null;
        }
        if (i2 < 0) {
            zg0.p("beginIndex < 0: ".concat(String.valueOf(i2)));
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
                lud ludVarSya = sya(1);
                byte[] bArr = ludVarSya.ycx;
                int i4 = ludVarSya.sya - i2;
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
                int i6 = ludVarSya.sya;
                int i7 = (i4 + i2) - i6;
                ludVarSya.sya = i6 + i7;
                this.zb += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    zb((cCharAt2 >> 6) | 192);
                    zb((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    zb((cCharAt2 >> '\f') | 224);
                    zb(((cCharAt2 >> 6) & 63) | 128);
                    zb((cCharAt2 & '?') | 128);
                } else {
                    int i8 = i2 + 1;
                    char cCharAt3 = i8 < i3 ? str.charAt(i8) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        zb(63);
                        i2 = i8;
                    } else {
                        int i9 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        zb((i9 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        zb(((i9 >> 12) & 63) | 128);
                        zb(((i9 >> 6) & 63) | 128);
                        zb((i9 & 63) | 128);
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
        return this;
    }

    public ycx zb(long j) {
        if (j == 0) {
            return zb(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        lud ludVarSya = sya(iNumberOfTrailingZeros);
        byte[] bArr = ludVarSya.ycx;
        int i2 = ludVarSya.sya;
        for (int i3 = (i2 + iNumberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = sya[(int) (15 & j)];
            j >>>= 4;
        }
        ludVarSya.sya += iNumberOfTrailingZeros;
        this.zb += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public String sya() {
        try {
            return ycx(this.zb, jw.ycx);
        } catch (EOFException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bCrM=", "efsrkwau", "SesskTaob58=", 54);
            zg0.o(e);
            return null;
        }
    }

    public final dj dj(int i2) {
        if (i2 == 0) {
            return dj.sya;
        }
        return new ul(this, i2);
    }

    public ycx zb(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            long j = i3;
            jw.ycx(bArr.length, i2, j);
            int i4 = i3 + i2;
            while (i2 < i4) {
                lud ludVarSya = sya(1);
                int iMin = Math.min(i4 - i2, 8192 - ludVarSya.sya);
                System.arraycopy(bArr, i2, ludVarSya.ycx, ludVarSya.sya, iMin);
                i2 += iMin;
                ludVarSya.sya += iMin;
            }
            this.zb += j;
            return this;
        }
        zg0.p("source == null");
        return null;
    }

    public ycx zb(int i2) {
        lud ludVarSya = sya(1);
        byte[] bArr = ludVarSya.ycx;
        int i3 = ludVarSya.sya;
        ludVarSya.sya = i3 + 1;
        bArr[i3] = (byte) i2;
        this.zb++;
        return this;
    }

    public byte zb() {
        long j = this.zb;
        if (j != 0) {
            lud ludVar = this.ycx;
            int i2 = ludVar.zb;
            int i3 = ludVar.sya;
            int i4 = i2 + 1;
            byte b = ludVar.ycx[i2];
            this.zb = j - 1;
            if (i4 == i3) {
                this.ycx = ludVar.zb();
                lt.ycx(ludVar);
                return b;
            }
            ludVar.zb = i4;
            return b;
        }
        j2b.h("size == 0");
        return (byte) 0;
    }

    public String ycx(long j, Charset charset) throws EOFException {
        jw.ycx(this.zb, 0L, j);
        if (charset == null) {
            zg0.p("charset == null");
            return null;
        }
        if (j > 2147483647L) {
            zg0.p("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
            return null;
        }
        if (j == 0) {
            return "";
        }
        lud ludVar = this.ycx;
        int i2 = ludVar.zb;
        if (((long) i2) + j > ludVar.sya) {
            return new String(ycx(j), charset);
        }
        String str = new String(ludVar.ycx, i2, (int) j, charset);
        int i3 = (int) (((long) ludVar.zb) + j);
        ludVar.zb = i3;
        this.zb -= j;
        if (i3 == ludVar.sya) {
            this.ycx = ludVar.zb();
            lt.ycx(ludVar);
        }
        return str;
    }

    public byte[] ycx(long j) throws EOFException {
        jw.ycx(this.zb, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            ycx(bArr);
            return bArr;
        }
        zg0.p("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        return null;
    }

    public void ycx(byte[] bArr) throws EOFException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int iYcx = ycx(bArr, i2, bArr.length - i2);
            if (iYcx == -1) {
                zg0.g();
                return;
            }
            i2 += iYcx;
        }
    }

    public int ycx(byte[] bArr, int i2, int i3) {
        jw.ycx(bArr.length, i2, i3);
        lud ludVar = this.ycx;
        if (ludVar == null) {
            return -1;
        }
        int iMin = Math.min(i3, ludVar.sya - ludVar.zb);
        System.arraycopy(ludVar.ycx, ludVar.zb, bArr, i2, iMin);
        int i4 = ludVar.zb + iMin;
        ludVar.zb = i4;
        this.zb -= (long) iMin;
        if (i4 == ludVar.sya) {
            this.ycx = ludVar.zb();
            lt.ycx(ludVar);
        }
        return iMin;
    }

    public ycx ycx(String str) {
        return ycx(str, 0, str.length());
    }

    public boolean ycx() {
        return this.zb == 0;
    }

    public ycx ycx(int i2) {
        if (i2 < 128) {
            zb(i2);
            return this;
        }
        if (i2 < 2048) {
            zb((i2 >> 6) | 192);
            zb((i2 & 63) | 128);
            return this;
        }
        if (i2 < 65536) {
            if (i2 >= 55296 && i2 <= 57343) {
                zb(63);
                return this;
            }
            zb((i2 >> 12) | 224);
            zb(((i2 >> 6) & 63) | 128);
            zb((i2 & 63) | 128);
            return this;
        }
        if (i2 <= 1114111) {
            zb((i2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            zb(((i2 >> 12) & 63) | 128);
            zb(((i2 >> 6) & 63) | 128);
            zb((i2 & 63) | 128);
            return this;
        }
        l2c.h(Integer.toHexString(i2), "Unexpected code point: ");
        return null;
    }

    public ycx ycx(String str, int i2, int i3, Charset charset) {
        if (str == null) {
            zg0.p("string == null");
            return null;
        }
        if (i2 < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i2)));
        }
        if (i3 >= i2) {
            if (i3 > str.length()) {
                j2b.f(str.length(), js1.m(i3, "endIndex > string.length: ", " > "));
                return null;
            }
            if (charset != null) {
                if (charset.equals(jw.ycx)) {
                    return ycx(str, i2, i3);
                }
                byte[] bytes = str.substring(i2, i3).getBytes(charset);
                return zb(bytes, 0, bytes.length);
            }
            zg0.p("charset == null");
            return null;
        }
        zg0.p(jl5.e(i3, i2, "endIndex < beginIndex: ", " < "));
        return null;
    }
}
