package defpackage;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kc {
    public final String a;
    public volatile long b;
    public final /* synthetic */ lc c;

    public kc(lc lcVar, String str) {
        this.c = lcVar;
        this.a = str;
    }

    public final void a() {
        AtomicReference atomicReference = this.c.b;
        while (!atomicReference.compareAndSet(this, null)) {
            if (atomicReference.get() != this) {
                return;
            }
        }
        c();
    }

    public final void b() {
        lc lcVar = this.c;
        AtomicReference atomicReference = lcVar.b;
        while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
        }
        AtomicReference atomicReference2 = lcVar.a;
        while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
        }
    }

    public final void c() {
        if (this.c.a.get() == this) {
            return;
        }
        this.b = SystemClock.elapsedRealtime();
        this.c.a.set(this);
    }
}
