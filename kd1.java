package defpackage;

import androidx.compose.ui.graphics.colorspace.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kd1 {
    public static final long b = in7.c(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f3478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f3479i;
    public static final /* synthetic */ int j = 0;
    public final long a;

    static {
        in7.c(4282664004L);
        c = in7.c(4287137928L);
        in7.c(4291611852L);
        d = in7.c(4294967295L);
        e = in7.c(4294901760L);
        in7.c(4278255360L);
        f = in7.c(4278190335L);
        g = in7.c(4294967040L);
        in7.c(4278255615L);
        in7.c(4294902015L);
        f3478h = in7.b(0);
        f3479i = in7.a(0.0f, 0.0f, 0.0f, 0.0f, a.s);
    }

    public /* synthetic */ kd1(long j2) {
        this.a = j2;
    }

    public static long a(long j2, float f2) {
        return in7.a(g(j2), f(j2), d(j2), f2, e(j2));
    }

    public static final boolean b(long j2, long j3) {
        return j2 == j3;
    }

    public static final float c(long j2) {
        float fB0;
        float f2;
        long j3 = 63 & j2;
        ipa ipaVar = jpa.b;
        if (j3 == 0) {
            fB0 = (float) w34.b0((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fB0 = (float) w34.b0((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fB0 / f2;
    }

    public static final float d(long j2) {
        long j3 = 63 & j2;
        ipa ipaVar = jpa.b;
        return j3 == 0 ? ((float) w34.b0((j2 >>> 32) & 255)) / 255.0f : hq3.b((short) ((j2 >>> 16) & 65535));
    }

    public static final xd1 e(long j2) {
        float[] fArr = a.a;
        ipa ipaVar = jpa.b;
        return a.t[(int) (j2 & 63)];
    }

    public static final float f(long j2) {
        long j3 = 63 & j2;
        ipa ipaVar = jpa.b;
        return j3 == 0 ? ((float) w34.b0((j2 >>> 40) & 255)) / 255.0f : hq3.b((short) ((j2 >>> 32) & 65535));
    }

    public static final float g(long j2) {
        long j3 = 63 & j2;
        ipa ipaVar = jpa.b;
        return j3 == 0 ? ((float) w34.b0((j2 >>> 48) & 255)) / 255.0f : hq3.b((short) ((j2 >>> 48) & 65535));
    }

    public static String h(long j2) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(g(j2));
        sb.append(", ");
        sb.append(f(j2));
        sb.append(", ");
        sb.append(d(j2));
        sb.append(", ");
        sb.append(c(j2));
        sb.append(", ");
        return ij6.i(')', e(j2).a, sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kd1) {
            return this.a == ((kd1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return h(this.a);
    }
}
