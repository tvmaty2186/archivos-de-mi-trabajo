package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cg1 implements LifecycleEventObserver {
    public final LinkedBlockingQueue a = new LinkedBlockingQueue();
    public final Lazy b = a.b(new ba1(10));

    public cg1() {
        ConcurrentHashMap concurrentHashMap = sg1.a;
        sg1.b.add(this);
    }

    public final ExecutorService a() {
        Object value = this.b.getValue();
        value.getClass();
        return (ExecutorService) value;
    }

    public final void b(ed0 ed0Var) {
        if (ed0Var.i()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = sg1.a;
        if (sg1.h()) {
            sg1.g(ed0Var);
        } else {
            this.a.offer(ed0Var);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.a.clear();
            a().shutdown();
            ConcurrentHashMap concurrentHashMap = sg1.a;
            sg1.b.remove(this);
        }
    }
}
