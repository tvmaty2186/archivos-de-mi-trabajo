package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class co0 {
    public final long a;
    public final long b;
    public final AtomicLong c;

    public co0(long j, long j2, long j3) {
        if (j < 0 || ((j2 < 0 && j2 != -1) || j3 < 0)) {
            gx8.c();
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = new AtomicLong(j3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long j = this.a;
        sb.append(j);
        sb.append(", ");
        sb.append((j + this.b) - 1);
        sb.append(")-current:");
        sb.append(this.c);
        return sb.toString();
    }

    public co0(long j, long j2) {
        this(j, j2, 0L);
    }
}
