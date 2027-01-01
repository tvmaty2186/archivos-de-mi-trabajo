package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.zg0;
import defpackage.zva;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public int a;
    public k b;

    public static int b(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static f g(byte[] bArr, int i2, int i3, boolean z) {
        f fVar = new f(bArr, i2, i3, z);
        try {
            fVar.k(i3);
            return fVar;
        } catch (InvalidProtocolBufferException e) {
            zg0.t(e);
            return null;
        }
    }

    public static j h(InputStream inputStream) {
        if (inputStream != null) {
            return new h(inputStream);
        }
        byte[] bArr = w3.c;
        return g(bArr, 0, bArr.length, false);
    }

    public static j i(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return g(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), z);
        }
        if (byteBuffer.isDirect() && zva.d) {
            return new i(byteBuffer, z);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return g(bArr, 0, iRemaining, true);
    }

    public static int y(int i2, InputStream inputStream) throws IOException {
        if ((i2 & 128) == 0) {
            return i2;
        }
        int i3 = i2 & 127;
        int i4 = 7;
        while (i4 < 32) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i3 |= (i5 & 127) << i4;
            if ((i5 & 128) == 0) {
                return i3;
            }
            i4 += 7;
        }
        while (i4 < 64) {
            int i6 = inputStream.read();
            if (i6 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i6 & 128) == 0) {
                return i3;
            }
            i4 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public abstract long A();

    public abstract int B();

    public abstract long C();

    public abstract String D();

    public abstract String E();

    public abstract int F();

    public abstract int G();

    public abstract long H();

    public abstract boolean I(int i2);

    public abstract void a(int i2);

    public abstract int d();

    public abstract int e();

    public abstract boolean f();

    public abstract void j(int i2);

    public abstract int k(int i2);

    public abstract boolean l();

    public abstract ByteString m();

    public abstract double n();

    public abstract int o();

    public abstract int p();

    public abstract long q();

    public abstract float r();

    public abstract void s(int i2, MessageLite.Builder builder, a2 a2Var);

    public abstract int t();

    public abstract long u();

    public abstract MessageLite v(il7 il7Var, a2 a2Var);

    public abstract void w(MessageLite.Builder builder, a2 a2Var);

    public abstract int x();

    public abstract int z();
}
