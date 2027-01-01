package com.explorestack.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.x7c;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w3 {
    public static final Charset a = Charset.forName(C.UTF8_NAME);
    public static final Charset b = Charset.forName("ISO-8859-1");
    public static final byte[] c;
    public static final ByteBuffer d;

    static {
        byte[] bArr = new byte[0];
        c = bArr;
        d = ByteBuffer.wrap(bArr);
        j.g(bArr, 0, 0, false);
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static MessageLite b(Class cls) {
        try {
            java.lang.reflect.Method method = cls.getMethod("getDefaultInstance", null);
            return (MessageLite) method.invoke(method, null);
        } catch (Exception e) {
            x7c.o(ij6.m(cls, "Failed to get default instance for "), e);
            return null;
        }
    }

    public static int c(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int d(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
