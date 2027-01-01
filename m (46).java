package com.pgl.ssdk;

import defpackage.do3;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.l2c;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes5.dex */
public class m implements q {
    private final FileChannel a;
    private final long b;
    private final long c;

    public m(FileChannel fileChannel, long j, long j2) {
        if (j < 0) {
            l2c.i("offset: ".concat(String.valueOf(j2)));
            throw null;
        }
        if (j2 < 0) {
            l2c.i("size: ".concat(String.valueOf(j2)));
            throw null;
        }
        this.a = fileChannel;
        this.b = j;
        this.c = j2;
    }

    private static void a(long j, long j2, long j3) {
        String strConcat;
        if (j < 0) {
            strConcat = "offset: ".concat(String.valueOf(j));
        } else if (j2 < 0) {
            strConcat = "size: ".concat(String.valueOf(j2));
        } else if (j <= j3) {
            long j4 = j + j2;
            if (j4 < j) {
                strConcat = jl5.g(j2, ") overflow", ij6.r(j, "offset (", ") + size ("));
            } else {
                if (j4 <= j3) {
                    return;
                }
                StringBuilder sbR = ij6.r(j, "offset (", ") + size (");
                sbR.append(j2);
                strConcat = do3.l(sbR, j3, ") > source size (", ")");
            }
        } else {
            strConcat = jl5.g(j3, ")", ij6.r(j, "offset (", ") > source size ("));
        }
        l2c.i(strConcat);
    }

    @Override // com.pgl.ssdk.q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m a(long j, long j2) {
        long jA = a();
        a(j, j2, jA);
        return (j == 0 && j2 == jA) ? this : new m(this.a, this.b + j, j2);
    }

    @Override // com.pgl.ssdk.q
    public ByteBuffer a(long j, int i2) {
        if (i2 < 0) {
            l2c.i("size: ".concat(String.valueOf(i2)));
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
        a(j, i2, byteBufferAllocate);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public void a(long j, int i2, ByteBuffer byteBuffer) {
        int i3;
        a(j, i2, a());
        if (i2 == 0) {
            return;
        }
        if (i2 > byteBuffer.remaining()) {
            throw new BufferOverflowException();
        }
        long j2 = this.b + j;
        int iLimit = byteBuffer.limit();
        try {
            byteBuffer.limit(byteBuffer.position() + i2);
            while (i2 > 0) {
                synchronized (this.a) {
                    this.a.position(j2);
                    i3 = this.a.read(byteBuffer);
                }
                j2 += (long) i3;
                i2 -= i3;
            }
            byteBuffer.limit(iLimit);
        } catch (Throwable th) {
            byteBuffer.limit(iLimit);
            throw th;
        }
    }

    @Override // com.pgl.ssdk.q
    public long a() {
        long j = this.c;
        if (j != -1) {
            return j;
        }
        try {
            return this.a.size();
        } catch (IOException unused) {
            return 0L;
        }
    }
}
