package defpackage;

import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y45 implements UIManagerListener {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
        didMountItems(uIManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        if (uIManager instanceof xna) {
            synchronized (this) {
                if (this.b.isEmpty()) {
                    return;
                }
                List listQ0 = CollectionsKt.q0(this.b);
                this.b.clear();
                Iterator it = listQ0.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        j2b.c();
                    } else {
                        throw null;
                    }
                }
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
        willMountItems(uIManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
        if (uIManager instanceof xna) {
            synchronized (this) {
                if (this.a.isEmpty()) {
                    return;
                }
                List listQ0 = CollectionsKt.q0(this.a);
                this.a.clear();
                Iterator it = listQ0.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        j2b.c();
                    } else {
                        throw null;
                    }
                }
            }
        }
    }
}
