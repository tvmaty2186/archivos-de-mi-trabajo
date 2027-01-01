package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class uib {
    public static final boolean c = vib.a;
    public final ArrayList a = new ArrayList();
    public boolean b = false;

    public final synchronized void a(long j, String str) {
        if (this.b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.a.add(new tib(str, j, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j;
        this.b = true;
        ArrayList arrayList = this.a;
        int i2 = 0;
        if (arrayList.size() == 0) {
            j = 0;
        } else {
            j = ((tib) arrayList.get(arrayList.size() - 1)).c - ((tib) arrayList.get(0)).c;
        }
        if (j <= 0) {
            return;
        }
        long j2 = ((tib) this.a.get(0)).c;
        vib.a("(%-4d ms) %s", Long.valueOf(j), str);
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            tib tibVar = (tib) obj;
            long j3 = tibVar.c;
            vib.a("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(tibVar.b), tibVar.a);
            j2 = j3;
        }
    }

    public final void finalize() {
        if (this.b) {
            return;
        }
        b("Request on the loose");
        vib.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
