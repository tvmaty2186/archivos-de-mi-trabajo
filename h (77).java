package com.pgl.ssdk;

import defpackage.jl5;
import defpackage.js1;
import defpackage.zg0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
public class h {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static ByteBuffer a(ByteBuffer byteBuffer, int i2) throws j {
        a(byteBuffer);
        ByteBuffer byteBufferA = a(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i3 = 0;
        while (byteBufferA.hasRemaining()) {
            i3++;
            if (byteBufferA.remaining() < 8) {
                throw new j("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i3)));
            }
            long j = byteBufferA.getLong();
            if (j < 4 || j > 2147483647L) {
                throw new j("APK Signing Block entry #" + i3 + " size out of range: " + j);
            }
            int i4 = (int) j;
            int iPosition = byteBufferA.position() + i4;
            if (i4 > byteBufferA.remaining()) {
                StringBuilder sbM = jl5.m(i3, i4, "APK Signing Block entry #", " size out of range: ", ", available: ");
                sbM.append(byteBufferA.remaining());
                throw new j(sbM.toString());
            }
            if (byteBufferA.getInt() == i2) {
                return b(byteBufferA, i4 - 4);
            }
            byteBufferA.position(iPosition);
        }
        throw new j("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(i2)));
    }

    public static ByteBuffer b(ByteBuffer byteBuffer) throws a {
        if (byteBuffer.remaining() < 4) {
            throw new a("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            zg0.p("Negative length");
            return null;
        }
        if (i2 <= byteBuffer.remaining()) {
            return b(byteBuffer, i2);
        }
        StringBuilder sbM = js1.m(i2, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
        sbM.append(byteBuffer.remaining());
        throw new a(sbM.toString());
    }

    public static byte[] c(ByteBuffer byteBuffer) throws a {
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            throw new a("Negative length");
        }
        if (i2 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i2];
            byteBuffer.get(bArr);
            return bArr;
        }
        StringBuilder sbM = js1.m(i2, "Underflow while reading length-prefixed value. Length: ", ", available: ");
        sbM.append(byteBuffer.remaining());
        throw new a(sbM.toString());
    }

    private static ByteBuffer b(ByteBuffer byteBuffer, int i2) {
        if (i2 < 0) {
            zg0.p("size: ".concat(String.valueOf(i2)));
            return null;
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (i3 < iPosition || i3 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i3);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i3);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static i a(q qVar, t tVar, int i2) throws j {
        try {
            d.a aVarA = d.a(qVar, tVar);
            long jB = aVarA.b();
            q qVarA = aVarA.a();
            ByteBuffer byteBufferA = qVarA.a(0L, (int) qVarA.a());
            byteBufferA.order(ByteOrder.LITTLE_ENDIAN);
            return new i(a(byteBufferA, i2), jB, tVar.a(), tVar.e(), tVar.d());
        } catch (b e) {
            throw new j(e.getMessage(), e);
        }
    }

    private static ByteBuffer a(ByteBuffer byteBuffer, int i2, int i3) {
        String strConcat;
        if (i2 < 0) {
            strConcat = "start: ".concat(String.valueOf(i2));
        } else if (i3 >= i2) {
            int iCapacity = byteBuffer.capacity();
            if (i3 <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i3);
                    byteBuffer.position(i2);
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(iLimit);
                    byteBuffer.position(iPosition);
                }
            }
            strConcat = jl5.e(i3, iCapacity, "end > capacity: ", " > ");
        } else {
            strConcat = jl5.e(i3, i2, "end < start: ", " < ");
        }
        zg0.p(strConcat);
        return null;
    }

    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        zg0.p("ByteBuffer byte order must be little endian");
    }
}
