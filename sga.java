package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sga {
    public final long a;
    public long b;
    public HashMap c;

    public sga(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final void a(Object obj, String str) {
        obj.getClass();
        if (this.c == null) {
            this.c = new HashMap();
        }
        HashMap map = this.c;
        if (map != null) {
            map.put(str, obj);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public sga() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this(jCurrentTimeMillis, jCurrentTimeMillis);
    }
}
