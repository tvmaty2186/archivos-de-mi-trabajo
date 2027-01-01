package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class in5 {
    public final boolean a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public in5(boolean z, long j, long j2, long j3, long j4) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
    }

    public final boolean a() {
        return this.a;
    }

    public final long b() {
        return this.d;
    }

    public final long c() {
        return this.b;
    }

    public final long d() {
        return this.c;
    }

    public final long e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof in5)) {
            return false;
        }
        in5 in5Var = (in5) obj;
        return this.a == in5Var.a && this.b == in5Var.b && this.c == in5Var.c && this.d == in5Var.d && this.e == in5Var.e;
    }

    public final in5 f() {
        long jE = jg8.e(this.b, 100L, 1000L);
        long jE2 = jg8.e(this.c, jE, 30000L);
        long jE3 = jg8.e(this.d, jE2, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        long jE4 = jg8.e(this.e, 50L, 1000L);
        return (jE == this.b && jE2 == this.c && jE3 == this.d && jE4 == this.e) ? this : new in5(this.a, jE, jE2, jE3, jE4);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + y02.c(y02.c(y02.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LagPolicy(enabled=");
        sb.append(this.a);
        sb.append(", notifyMs=");
        sb.append(this.b);
        sb.append(", reportMs=");
        sb.append(this.c);
        sb.append(", freezeMs=");
        sb.append(this.d);
        sb.append(", sampleIntervalMs=");
        return js1.j(sb, this.e, ')');
    }
}
