package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class er {
    public final long a;
    public final long b;
    public final LinkedHashMap c = new LinkedHashMap();

    public er(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = this.c;
        dr drVar = (dr) linkedHashMap.get(str);
        long jB = drVar != null ? drVar.b() : this.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() + jB;
        long j = this.b;
        if (jB < j / 2) {
            j = jB * 2;
        }
        linkedHashMap.put(str, new dr(jElapsedRealtime, j));
        return jB;
    }

    public final long b(long j, String str) {
        str.getClass();
        dr drVar = (dr) this.c.get(str);
        return drVar != null ? drVar.a() : j;
    }
}
