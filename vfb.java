package defpackage;

import io.bidmachine.util.viewabilitytracker.a;
import io.bidmachine.util.visibilitytracking.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class vfb {
    public final wfb a;
    public final a b;
    public final c c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;

    public vfb(fq fqVar, io.bidmachine.util.visibilitytracking.a aVar, wfb wfbVar) {
        aVar.getClass();
        this.a = wfbVar;
        this.b = fqVar != null ? new a(fqVar, new si5(this, 28)) : null;
        this.c = new c(aVar, new du4(this));
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
    }

    public final void a() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.b();
            WeakReference weakReference = aVar.f3277i;
            if (weakReference != null) {
                weakReference.clear();
            }
            aVar.f3277i = null;
            ArrayList arrayList = aVar.d;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                io.bidmachine.util.viewabilitytracker.checker.a aVar2 = (io.bidmachine.util.viewabilitytracker.checker.a) obj;
                aVar2.e();
                WeakReference weakReference2 = aVar2.f3278h;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                aVar2.f3278h = null;
            }
        }
        c cVar = this.c;
        cVar.b();
        WeakReference weakReference3 = cVar.j;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        cVar.j = null;
    }

    public final void b(boolean z) {
        if (this.d.get()) {
            if (this.e.compareAndSet(!z, z)) {
                this.a.a(z);
            }
        }
    }
}
