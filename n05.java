package defpackage;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.intent.IntentModule;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n05 implements LifecycleEventListener {
    public final /* synthetic */ IntentModule a;

    public n05(IntentModule intentModule) {
        this.a = intentModule;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.a.getReactApplicationContext().removeLifecycleEventListener(this);
        IntentModule intentModule = this.a;
        synchronized (intentModule) {
            try {
                Iterator it = intentModule.pendingOpenURLPromises.iterator();
                while (it.hasNext()) {
                    intentModule.getInitialURL((Promise) it.next());
                }
                intentModule.initialURLListener = null;
                intentModule.pendingOpenURLPromises.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }
}
