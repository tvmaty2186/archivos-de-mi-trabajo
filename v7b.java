package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v7b implements LifecycleObserver {
    public final WeakReference a;

    public v7b(w7b w7bVar) {
        this.a = new WeakReference(w7bVar);
    }

    @me7(Lifecycle$Event.ON_START)
    public void onStart() {
        w7b w7bVar = (w7b) this.a.get();
        if (w7bVar != null) {
            w7bVar.h();
        }
    }
}
