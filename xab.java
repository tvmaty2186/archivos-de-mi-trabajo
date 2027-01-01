package defpackage;

import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xab {
    public final yab a = new yab();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        yab yabVar = this.a;
        if (yabVar != null) {
            if (yabVar.d) {
                yab.a(autoCloseable);
                return;
            }
            synchronized (yabVar.a) {
                autoCloseable2 = (AutoCloseable) yabVar.b.put(str, autoCloseable);
            }
            yab.a(autoCloseable2);
        }
    }

    public final void b() {
        yab yabVar = this.a;
        if (yabVar != null && !yabVar.d) {
            yabVar.d = true;
            synchronized (yabVar.a) {
                try {
                    Iterator it = yabVar.b.values().iterator();
                    while (it.hasNext()) {
                        yab.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = yabVar.c.iterator();
                    while (it2.hasNext()) {
                        yab.a((AutoCloseable) it2.next());
                    }
                    yabVar.c.clear();
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        yab yabVar = this.a;
        if (yabVar == null) {
            return null;
        }
        synchronized (yabVar.a) {
            autoCloseable = (AutoCloseable) yabVar.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
